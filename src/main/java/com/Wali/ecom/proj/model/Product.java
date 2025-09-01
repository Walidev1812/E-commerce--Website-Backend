package com.Wali.ecom.proj.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id  //for PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) //id auto generator
    private int id;
    private String name;
    private String description;
    private String brand;
    private int price;
    private String category;
    //@JsonFormat(shape = JsonFormat.Shape.STRING, pattern ="dd-Mm-yyyy")
    private Date releaseDate;
    private boolean productAvailable;
    private int stockQuantity;


    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public void setImageType(String imageType) {
        this.imageType = imageType;
    }



    public String getImageType() {
        return imageType;
    }

    public String getImageName() {
        return imageName;
    }

    public byte[] getImageData() {
        return imageData;
    }

    private String imageType;

   public void setImageData(byte[] imageData) {
        this.imageData = imageData;
    }
 private String imageName;
    @Lob
    private byte[] imageData;




}
