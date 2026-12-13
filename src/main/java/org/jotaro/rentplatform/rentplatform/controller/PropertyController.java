
package org.jotaro.rentplatform.rentplatform.controller;

import org.jotaro.rentplatform.rentplatform.entity.Property;
import org.jotaro.rentplatform.rentplatform.service.PropertyService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    public List<Property> getAllProperties() {
        return propertyService.getAllProperties();
    }

    @PostMapping
    public Property createProperty(
            @RequestBody Property property,
            @AuthenticationPrincipal UserDetails userDetails) {

        return propertyService.createProperty(
                property,
                userDetails.getUsername()
        );
    }

    @DeleteMapping("/{id}")
    public void deleteProperty(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        propertyService.deleteProperty(id, userDetails.getUsername());
    }

    @GetMapping("/{id}")
    public Optional<Property> getProperty(@PathVariable Long id) {
        return propertyService.getProperty(id);
    }

    @PutMapping("/{id}")
    public void putProperty(
            @PathVariable Long id,
            @RequestBody Property updatedProperty,
            @AuthenticationPrincipal UserDetails userDetails) {

        propertyService.putProperty(
                id,
                updatedProperty,
                userDetails.getUsername()
        );
    }
}
