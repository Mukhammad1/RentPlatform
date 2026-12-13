
package org.jotaro.rentplatform.rentplatform.service;

import org.jotaro.rentplatform.rentplatform.entity.Property;
import org.jotaro.rentplatform.rentplatform.entity.User;
import org.jotaro.rentplatform.rentplatform.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.jotaro.rentplatform.rentplatform.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;

import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {
    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    PropertyService(PropertyRepository propertyRepository, UserRepository userRepository) {
        this.propertyRepository = propertyRepository;
        this.userRepository = userRepository;
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property createProperty(Property property, String email) {
        User user = userRepository.findByEmail(email).orElseThrow();
        property.setOwner(user);
        if (!user.getRoles().contains(User.Role.OWNER)) {
            user.getRoles().add(User.Role.OWNER);
            userRepository.save(user);
        }
        return propertyRepository.save(property);
    }

    public void deleteProperty(Long id, String email) {
        Property property = propertyRepository.findById(id).orElseThrow();

        if (!property.getOwner().getEmail().equals(email)) {
            throw new AccessDeniedException("You are not the owner");
        }

        propertyRepository.delete(property);
    }

    public Optional<Property> getProperty(Long id) {
        return propertyRepository.findById(id);
    }

    public void putProperty(Long id, Property updatedProperty, String email) {
        Property property = propertyRepository.findById(id).orElseThrow();

        if (!property.getOwner().getEmail().equals(email)) {
            throw new AccessDeniedException("You are not the owner");
        }

        property.setTitle(updatedProperty.getTitle());
        property.setAddress(updatedProperty.getAddress());
        property.setArea(updatedProperty.getArea());
        propertyRepository.save(property);
    }
}
