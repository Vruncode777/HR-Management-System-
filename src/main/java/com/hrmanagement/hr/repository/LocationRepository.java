
package com.hrmanagement.hr.repository;

import com.hrmanagement.hr.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface LocationRepository
        extends JpaRepository<Location, BigDecimal> {

    // Find locations by country
    List<Location> findByCountryId(String countryId);

    // Search locations by city
    List<Location> findByCityContainingIgnoreCase(
            String city
    );

    // Search locations by state
    List<Location> findByStateProvinceContainingIgnoreCase(
            String stateProvince
    );
}
