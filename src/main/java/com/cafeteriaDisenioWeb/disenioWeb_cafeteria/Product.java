package com.cafeteriaDisenioWeb.disenioWeb_cafeteria;


import jakarta.persistence.*;

@Entity
@Table(name= "productos")
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private String image_url;
  private int id;
  private String name;
  private  double  price;
  private String description;
  private String category;

  public  Product(int id,String name,double price,String description,String category,String image_url){
    this.id = id;
    this.name=name;
    this.price = price;
    this.description = description;
    this.category = category;
    this.image_url = image_url;
  }

  public Product(){}

  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public String getImage_url() { return image_url; }

  public void setImage_url(String image_url) { this.image_url = image_url; }

  @Override
  public String toString() {
    return "Product{" +
        "category='" + category + '\'' +
        ", id=" + id +
        ", name='" + name + '\'' +
        ", price=" + price +
        ", description='" + description + '\'' +
        '}';
  }
}
