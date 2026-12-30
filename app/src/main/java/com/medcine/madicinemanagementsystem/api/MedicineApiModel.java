package com.medcine.madicinemanagementsystem.api;

import com.google.gson.annotations.SerializedName;

public class MedicineApiModel {
    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("dosage")
    private String dosage;

    @SerializedName("quantity")
    private int quantity;

    @SerializedName("expiry_date")
    private String expiryDate;

    @SerializedName("category")
    private String category;

    public MedicineApiModel(String name, String dosage, int quantity, String expiryDate, String category) {
        this.name = name;
        this.dosage = dosage;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.category = category;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDosage() { return dosage; }
    public int getQuantity() { return quantity; }
    public String getExpiryDate() { return expiryDate; }
    public String getCategory() { return category; }
}
