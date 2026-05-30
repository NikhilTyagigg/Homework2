package Homework2.demo.dto;

import jakarta.persistence.Entity;

import java.sql.Timestamp;

public class DepartmentDto {
   private Long id;
   private String title;
   private Boolean isActive;
   private Timestamp created;
   public DepartmentDto() {}

    public DepartmentDto(String title, Long id, Boolean isActive, Timestamp created) {
        this.title = title;
        this.id = id;
        this.isActive = isActive;
        this.created = created;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Timestamp getCreated() {
        return created;
    }

    public void setCreated(Timestamp created) {
        this.created = created;
    }
}
