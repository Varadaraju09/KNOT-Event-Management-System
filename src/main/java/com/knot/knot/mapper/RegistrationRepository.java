package com.knot.knot.repository;

import com.knot.knot.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByStudentId(Long studentId);

    List<Registration> findByEventId(Long eventId);

    Optional<Registration> findByStudentIdAndEventId(Long studentId, Long eventId);
}