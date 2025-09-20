package com.exam.model;

public class RewardTier {
    public int id;
    public int projectId;
    public String name;
    public int minAmount;
    public int quota;

    @Override public String toString(){
        return name + " (>= " + minAmount + ", quota " + quota + ")";
    }
}
