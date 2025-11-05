package com.nentor2.appointmentapp.Domain;

import java.io.Serializable;

public class DoctorsModel implements Serializable {
    private String Address;
    private String BioGraphy;
    private int Id;
    private String Name;
    private String Picture;

    private String Special;
    private int Experience;
    private String Cost;
    private String Date;
    private String Time;
    private String Location;
    private String Mobile;
    private String Patines;
    private double Rating;
    private  String Site;

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getBioGraphy() {
        return BioGraphy;
    }

    public void setBioGraphy(String bioGraphy) {
        BioGraphy = bioGraphy;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPicture() {
        return Picture;
    }

    public void setPicture(String picture) {
        Picture = picture;
    }

    public String getSpecial() {
        return Special;
    }

    public void setSpecial(String special) {
        Special = special;
    }

    public int getExperience() {
        return Experience;
    }

    public void setExperience(int experience) {
        Experience = experience;
    }

    public String getCost() {
        return Cost;
    }

    public void setCost(String cost) {
        Cost = cost;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getTime() {
        return Time;
    }

    public void setTime(String time) {
        Time = time;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String location) {
        Location = location;
    }

    public String getMobile() {
        return Mobile;
    }

    public void setMobile(String mobile) {
        Mobile = mobile;
    }

    public String getPatines() {
        return Patines;
    }

    public void setPatines(String patines) {
        Patines = patines;
    }

    public double getRating() {
        return Rating;
    }

    public void setRating(double rating) {
        Rating = rating;
    }

    public String getSite() {
        return Site;
    }

    public void setSite(String site) {
        Site = site;
    }

    public DoctorsModel() {
    }
}
