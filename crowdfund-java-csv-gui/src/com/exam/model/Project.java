package com.exam.model;

import java.time.LocalDate;

public class Project {
    public int id;                
    public String name;
    public String category;
    public int goalAmount;       
    public LocalDate deadline;     
    public int currentAmount;     

    public int progressPercent(){
        if (goalAmount <= 0) return 0;
        int p = (int)Math.floor((currentAmount * 100.0)/goalAmount);
        return Math.max(0, Math.min(100, p));
    }
}
