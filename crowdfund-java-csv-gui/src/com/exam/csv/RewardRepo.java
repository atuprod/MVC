package com.exam.csv;

import com.exam.model.RewardTier;
import java.util.*;

public class RewardRepo {
    private final FileDb db;
    private final String file = "reward_tiers.csv";

    public RewardRepo(FileDb db){ this.db=db; }

    public List<RewardTier> byProject(int projectId){
        List<RewardTier> out = new ArrayList<>();
        for (String[] r : db.readAll(file)){
            if (r.length < 5) continue;
            RewardTier t = new RewardTier();
            t.id = Integer.parseInt(r[0]);
            t.projectId = Integer.parseInt(r[1]);
            t.name = r[2];
            t.minAmount = Integer.parseInt(r[3]);
            t.quota = Integer.parseInt(r[4]);
            if (t.projectId == projectId) out.add(t);
        }
        out.sort(Comparator.comparingInt(a -> a.minAmount));
        return out;
    }

    public RewardTier find(int id){
        for (String[] r : db.readAll(file)){
            if (r.length < 5) continue;
            int rid = Integer.parseInt(r[0]);
            if (rid == id){
                RewardTier t = new RewardTier();
                t.id = rid;
                t.projectId = Integer.parseInt(r[1]);
                t.name = r[2];
                t.minAmount = Integer.parseInt(r[3]);
                t.quota = Integer.parseInt(r[4]);
                return t;
            }
        }
        return null;
    }

    public List<RewardTier> findAll(){
        List<RewardTier> out = new ArrayList<>();
        for (String[] r : db.readAll(file)){
            if (r.length < 5) continue;
            RewardTier t = new RewardTier();
            t.id = Integer.parseInt(r[0]);
            t.projectId = Integer.parseInt(r[1]);
            t.name = r[2];
            t.minAmount = Integer.parseInt(r[3]);
            t.quota = Integer.parseInt(r[4]);
            out.add(t);
        }
        return out;
    }

    public void saveAll(List<RewardTier> list){
        List<String[]> rows = new ArrayList<>();
        for (RewardTier t : list){
            rows.add(new String[]{
                String.valueOf(t.id),
                String.valueOf(t.projectId),
                t.name,
                String.valueOf(t.minAmount),
                String.valueOf(t.quota)
            });
        }
        db.writeAll(file, rows);
    }
}
