package com.medcine.madicinemanagementsystem.model;

import java.io.Serializable;

public class Medicine implements Serializable {
    private long id;
    private String name;
    private String dosage;
    private int quantity;
    private String expiryDate;
    private String category;
    private String remoteId;
    private int syncStatus; // 0 = pending/unsynced, 1 = synced

    public Medicine(long id, String name, String dosage, int quantity, String expiryDate, String category, String remoteId, int syncStatus) {
        this.id = id;
        this.name = name;
        this.dosage = dosage;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.category = category;
        this.remoteId = remoteId;
        this.syncStatus = syncStatus;
    }

    public Medicine(String name, String dosage, int quantity, String expiryDate, String category) {
        this.name = name;
        this.dosage = dosage;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.category = category;
        this.remoteId = null;
        this.syncStatus = 0;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getRemoteId() { return remoteId; }
    public void setRemoteId(String remoteId) { this.remoteId = remoteId; }

    public int getSyncStatus() { return syncStatus; }
    public void setSyncStatus(int syncStatus) { this.syncStatus = syncStatus; }
}
