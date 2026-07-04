package com.knot.knot.service;

import com.knot.knot.dto.CollegeDto;

import java.util.List;

public interface CollegeService {

    CollegeDto saveCollege(CollegeDto collegeDto);

    List<CollegeDto> getAllColleges();

    CollegeDto getCollegeById(Long id);

    CollegeDto updateCollege(Long id, CollegeDto collegeDto);

    void deleteCollege(Long id);
}