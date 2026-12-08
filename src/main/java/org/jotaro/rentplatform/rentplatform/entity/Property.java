package org.jotaro.rentplatform.rentplatform.entity;

import jakarta.persistence.*;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;

@Entity
public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String address;
    private Double area;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;


    public Property() {
    }

    public Property(String title, String address, Double area) {
        this.title = title;
        this.address = address;
        this.area = area;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAddress() {
        return address;
    }

    public Double getArea() {
        return area;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setArea(Double area) {
        this.area = area;
    }


}
