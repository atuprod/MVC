package com.exam.controller;

import com.exam.csv.ProjectRepo;
import com.exam.csv.RewardRepo;
import com.exam.model.Project;
import com.exam.model.RewardTier;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ProjectController {
    private final ProjectRepo projects;
    private final RewardRepo rewards;

    public ProjectController(ProjectRepo p, RewardRepo r){ this.projects=p; this.rewards=r; }

    public List<Project> list(String q, String category, String sortKey){
        List<Project> list = projects.findAll();
        if (q!=null && !q.isBlank()){
            String s = q.toLowerCase();
            list = list.stream().filter(p -> p.name.toLowerCase().contains(s)).collect(Collectors.toList());
        }
        if (category!=null && !category.isBlank() && !"All".equalsIgnoreCase(category)){
            String c = category.trim();
            list = list.stream().filter(p -> c.equals(p.category)).collect(Collectors.toList());
        }
        Comparator<Project> cmp = Comparator.comparing(p -> p.id);
        if ("deadline".equalsIgnoreCase(sortKey)){
            cmp = Comparator.comparing(p -> p.deadline);
        } else if ("top".equalsIgnoreCase(sortKey)){
            cmp = Comparator.comparingInt((Project p) -> p.currentAmount).reversed();
        } else {
            // new (by id desc as simple proxy)
            cmp = Comparator.comparingInt((Project p)->p.id).reversed();
        }
        list.sort(cmp);
        return list;
    }

    public Set<String> categories(){
        return projects.findAll().stream().map(p -> p.category).collect(Collectors.toCollection(TreeSet::new));
    }

    public Project find(int id){ return projects.find(id); }
    public List<RewardTier> rewardTiers(int projectId){ return rewards.byProject(projectId); }

    public void updateProjects(List<Project> list){ projects.saveAll(list); }
    public void updateRewards(List<RewardTier> list){ rewards.saveAll(list); }
    public List<Project> all(){ return projects.findAll(); }
    public List<RewardTier> allRewards(){ return rewards.findAll(); }
}
