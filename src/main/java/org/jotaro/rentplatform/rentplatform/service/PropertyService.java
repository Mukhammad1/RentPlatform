package org.jotaro.rentplatform.rentplatform.service;

import org.jotaro.rentplatform.rentplatform.entity.Property;
import org.jotaro.rentplatform.rentplatform.entity.User;
import org.jotaro.rentplatform.rentplatform.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.jotaro.rentplatform.rentplatform.repository.UserRepository;

import java.util.List;
import java.util.Optional;

import static java.nio.file.Files.setOwner;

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

    public Property createProperty(Property property, Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        property.setOwner(user);
        return propertyRepository.save(property);

    }

    public void deleteProperty(Long id) {
        propertyRepository.deleteById(id);
    }

    public void deleteAllProperty() {
        propertyRepository.deleteAll();
    }

    public Optional<Property> getProperty(Long id) {
        return propertyRepository.findById(id);
    }

    public void putProperty(Long id, Property updatedProperty) {
        Property property = propertyRepository.findById(id).orElse(null);
        property.setTitle(updatedProperty.getTitle());
        property.setAddress(updatedProperty.getAddress());
        property.setArea(updatedProperty.getArea());
        propertyRepository.save(property);
    }
}
