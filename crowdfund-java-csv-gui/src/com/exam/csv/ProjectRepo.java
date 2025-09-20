package com.exam.csv;

import com.exam.model.Project;
import java.util.*;
import java.time.LocalDate;

public class ProjectRepo {
    private final FileDb db;
    private final String file = "projects.csv";

    public ProjectRepo(FileDb db){ this.db = db; }

    public List<Project> findAll(){
        List<Project> out = new ArrayList<>();
        for (String[] r : db.readAll(file)){
            if (r.length < 6) continue;
            Project p = new Project();
            p.id = Integer.parseInt(r[0]);
            p.name = r[1];
            p.category = r[2];
            p.goalAmount = Integer.parseInt(r[3]);
            p.deadline = LocalDate.parse(r[4]);
            p.currentAmount = Integer.parseInt(r[5]);
            out.add(p);
        }
        return out;
    }

    public Project find(int id){
        for (Project p : findAll()) if (p.id==id) return p;
        return null;
    }

    public void saveAll(List<Project> list){
        List<String[]> rows = new ArrayList<>();
        for (Project p : list){
            rows.add(new String[]{
                String.valueOf(p.id), p.name, p.category,
                String.valueOf(p.goalAmount), p.deadline.toString(),
                String.valueOf(p.currentAmount)
            });
        }
        db.writeAll(file, rows);
    }
}
