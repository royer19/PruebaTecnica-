package com.example.demo.pet.model;


import java.util.List;

public class ResponsePet {

    private String id;
    private String name;
    private String status;
    private Category category;
    private List<String> photoUrls;
    private List<Tag> tag;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public Category getCategory() {
        return category;
    }

    public List<String> getPhotoUrls() {
        return photoUrls;
    }

    public List<Tag> getTag() {
        return tag;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setPhotoUrls(List<String> photoUrls) {
        this.photoUrls = photoUrls;
    }

    public void setTag(List<Tag> tag) {
        this.tag = tag;
    }
}
