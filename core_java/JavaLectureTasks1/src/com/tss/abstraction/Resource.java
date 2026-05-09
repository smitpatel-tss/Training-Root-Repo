package com.tss.abstraction;

public abstract class Resource {
    private long resourceId;
    private String departmentName;
    private double baseRate;
    private double usage;

    public Resource(long resourceId, String departmentName, double baseRate, double usage) {
        this.resourceId = resourceId;
        this.departmentName = departmentName;
        this.baseRate = baseRate;
        this.usage = usage;
    }

    public long getResourceId() {
        return resourceId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public double getUsage() {
        return usage;
    }

    public void setUsage(long usage) {
        this.usage = usage;
    }

    abstract void resourceRegistration();
    abstract void usageEntry();
    abstract void billGeneration();
    abstract double costCalculation();

}
