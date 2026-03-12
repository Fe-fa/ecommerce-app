package com.festus.ecommerceapp.models;

public class CategoryModel {

    private int id;
    private String name;
    private String image;
    private String type;
    public CategoryModel(int id, String name, String image, String type) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.type = type;
    }
    public CategoryModel() {}

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }

    public String getType() {   // ✅ Needed for intent.putExtra("type", ...)
        return type;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setType(String type) {   // ✅ Added setter
        this.type = type;
    }
}
