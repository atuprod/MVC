package com.exam.model;

import java.time.LocalDateTime;

public class Pledge {
    public int id;
    public int userId;
    public int projectId;
    public LocalDateTime createdAt;
    public int amount;
    public Integer rewardId; // nullable
    public boolean accepted;
}
