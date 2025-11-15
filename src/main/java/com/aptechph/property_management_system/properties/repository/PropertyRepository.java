package com.aptechph.property_management_system.properties.repository;

import com.aptechph.property_management_system.properties.model.Properties;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Properties, Long> {
}
