package com.exam.csv;

import com.exam.model.Pledge;
import java.util.*;
import java.time.LocalDateTime;

public class PledgeRepo {
    private final FileDb db;
    private final String file = "pledges.csv";

    public PledgeRepo(FileDb db){ this.db=db; }

    public List<Pledge> findAll(){
        List<Pledge> out = new ArrayList<>();
        for (String[] r : db.readAll(file)){
            if (r.length < 7) continue;
            Pledge p = new Pledge();
            p.id = Integer.parseInt(r[0]);
            p.userId = Integer.parseInt(r[1]);
            p.projectId = Integer.parseInt(r[2]);
            p.createdAt = LocalDateTime.parse(r[3]);
            p.amount = Integer.parseInt(r[4]);
            p.rewardId = r[5].isEmpty()? null : Integer.valueOf(r[5]);
            p.accepted = "1".equals(r[6]);
            out.add(p);
        }
        return out;
    }

    public void saveAll(List<Pledge> list){
        List<String[]> rows = new ArrayList<>();
        for (Pledge p : list){
            rows.add(new String[]{
                String.valueOf(p.id),
                String.valueOf(p.userId),
                String.valueOf(p.projectId),
                p.createdAt.toString(),
                String.valueOf(p.amount),
                p.rewardId==null? "" : String.valueOf(p.rewardId),
                p.accepted? "1":"0"
            });
        }
        db.writeAll(file, rows);
    }
}
