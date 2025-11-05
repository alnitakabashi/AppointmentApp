package com.nentor2.appointmentapp.Domain;

public class CategoryModel {
    private int id;
    private String Name;
    private String Picture;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String tPicture() {
        return Picture;
    }

    public void setPicture(String picture) {
        Picture = picture;
    }

    public CategoryModel() {
    }

    public String getPicture() {
        return Picture;

    }
}
