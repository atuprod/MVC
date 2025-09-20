package com.exam.controller;

import com.exam.csv.PledgeRepo;
import com.exam.csv.ProjectRepo;
import com.exam.csv.RewardRepo;
import com.exam.model.Pledge;
import com.exam.model.Project;
import com.exam.model.RewardTier;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class PledgeController {
    private final PledgeRepo pledges;
    private final ProjectRepo projects;
    private final RewardRepo rewards;

    public PledgeController(PledgeRepo pl, ProjectRepo pr, RewardRepo rr){
        this.pledges=pl; this.projects=pr; this.rewards=rr;
    }

    public String createPledge(int userId, int projectId, int amount, Integer rewardId){
        Project project = projects.find(projectId);
        if (project == null) return "Project not found";
        // rule: deadline in the future
        if (!project.deadline.isAfter(LocalDate.now())){
            record(userId, projectId, amount, rewardId, false);
            return "Project closed";
        }
        RewardTier rt = null;
        if (rewardId != null){
            rt = rewards.find(rewardId);
            if (rt == null || rt.projectId != projectId){
                record(userId, projectId, amount, rewardId, false);
                return "Invalid reward";
            }
            if (amount < rt.minAmount){
                record(userId, projectId, amount, rewardId, false);
                return "Amount below reward minimum";
            }
            if (rt.quota <= 0){
                record(userId, projectId, amount, rewardId, false);
                return "Reward quota exhausted";
            }
        }
        // OK → accept
        record(userId, projectId, amount, rewardId, true);
        // update project amount
        List<Project> allP = projects.findAll();
        for (Project p : allP){
            if (p.id==projectId){ p.currentAmount += amount; break; }
        }
        projects.saveAll(allP);
        // decrement quota
        if (rt != null){
            var list = rewards.findAll();
            for (var r : list){
                if (r.id == rt.id && r.quota>0){ r.quota -= 1; break; }
            }
            rewards.saveAll(list);
        }
        return "OK";
    }

    private void record(int userId, int projectId, int amount, Integer rewardId, boolean accepted){
        List<Pledge> list = pledges.findAll();
        int nextId = list.stream().mapToInt(p -> p.id).max().orElse(0) + 1;
        Pledge p = new Pledge();
        p.id = nextId;
        p.userId = userId;
        p.projectId = projectId;
        p.createdAt = LocalDateTime.now();
        p.amount = amount;
        p.rewardId = rewardId;
        p.accepted = accepted;
        list.add(p);
        pledges.saveAll(list);
    }

    public int acceptedCount(){
        int c=0;
        for (Pledge p : pledges.findAll()) if (p.accepted) c++;
        return c;
    }
    public int rejectedCount(){
        int c=0;
        for (Pledge p : pledges.findAll()) if (!p.accepted) c++;
        return c;
    }
}
