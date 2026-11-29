package com.domain.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;
import org.hibernate.annotations.SQLDelete;

@Entity 
@Table(name="tbl_books")
@SQLDelete(sql = "UPDATE tbl_books SET is_deleted = true WHERE id=?")
//@SQLRestriction("is_deleted=false")
@FilterDef(name="deletedBookFilter", parameters= @ParamDef(name="isDeleted", type= Boolean.class))
@Filter(name="deletedBookFilter", condition="is_deleted = :isDeleted")
public class Book {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column 
    private String title;

    @Column(length=255, nullable=false)
    private String description;

    @Column(length=12)
    private double price;

    @Column 
    private boolean is_deleted = Boolean.FALSE; //FALSE = not deleted, TRUE = DELETED

    public Book(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isDeleted() {
        return is_deleted;
    }

    public void setDeleted(boolean deleted) {
        this.is_deleted = deleted;
    }
    
}
