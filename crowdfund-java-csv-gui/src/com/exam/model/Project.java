package com.exam.model;

import java.time.LocalDate;

public class Project {
    public int id;                 // 8 digits, first not zero
    public String name;
    public String category;
    public int goalAmount;         // > 0
    public LocalDate deadline;     // must be in future
    public int currentAmount;      // starts from 0

    public int progressPercent(){
        if (goalAmount <= 0) return 0;
        int p = (int)Math.floor((currentAmount * 100.0)/goalAmount);
        return Math.max(0, Math.min(100, p));
    }
}
