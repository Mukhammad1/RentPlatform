package org.jotaro.rentplatform.rentplatform.entity;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.util.function.Predicate;


@Entity
public class RentalRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private User tenant;

    @ManyToOne
    @JoinColumn(name = "property_id")
    private Property property;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    public enum RequestStatus {
        PENDING,
        ACCEPTED,
        REJECTED
    }

    public RentalRequest() {

    }

    public void setTenant(User tenant) {
        this.tenant = tenant;
    }

    public void setProperty(Property property) {
        this.property = property;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public User getTenant() {
        return tenant;
    }

    public Long getId() {
        return id;
    }

    public Property getProperty() {
        return property;
    }

    public RequestStatus getStatus() {
        return status;
    }

}
