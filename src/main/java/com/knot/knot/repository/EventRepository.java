package com.knot.knot.repository;

import com.knot.knot.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByCategory(String category);

    List<Event> findByStatus(String status);

    List<Event> findByCollegeId(Long collegeId);

    long countByStatus(String status);

    List<Event> findByTitleContainingIgnoreCase(String title);

    List<Event> findByCategoryIgnoreCase(String category);

    List<Event> findByStatusIgnoreCase(String status);

    List<Event> findByRegistrationFee(Double registrationFee);

    List<Event> findByRegistrationFeeGreaterThan(Double registrationFee);

}