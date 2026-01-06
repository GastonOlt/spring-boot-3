package com.gaston.springboot.jpa.springboot_jpa.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

@Embeddable
public class Audit {
      
    @Column(name = "create_at")
    private LocalDate creatAt;
    
    @Column(name = "update_at")
    private LocalDate updateAt;
    
    @PrePersist
    public void prePersist(){
        System.out.println("prePersist() method called");
        this.creatAt = LocalDate.now();
    }

    @PreUpdate
    public void preUpdate(){
        System.out.println("preUpdate() method called");
        this.updateAt = LocalDate.now();
    }

    public LocalDate getCreatAt() {
        return creatAt;
    }
    public void setCreatAt(LocalDate creatAt) {
        this.creatAt = creatAt;
    }
    public LocalDate getUpdateAt() {
        return updateAt;
    }
    public void setUpdateAt(LocalDate updateAt) {
        this.updateAt = updateAt;
    }

}
