package com.ss.event.repository;

import com.ss.event.enums.LocationType;
import com.ss.event.model.LocationDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
import java.util.List;
import java.util.Optional;

@Repository
public interface LocationRepository extends JpaRepository<LocationDetails , String> {
    List<LocationDetails> findByType(LocationType type);
    List<LocationDetails> findByAddressContaining(String address);
    Optional<LocationDetails> findByAddressAndType(String address, LocationType type);

}
