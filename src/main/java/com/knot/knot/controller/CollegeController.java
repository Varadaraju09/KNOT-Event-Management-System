package com.knot.knot.controller;

import com.knot.knot.dto.CollegeDto;
import com.knot.knot.service.CollegeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colleges")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public CollegeDto saveCollege(@Valid @RequestBody CollegeDto collegeDto) {
        return collegeService.saveCollege(collegeDto);
    }

    @GetMapping
    public List<CollegeDto> getAllColleges() {
        return collegeService.getAllColleges();
    }

    @GetMapping("/{id}")
    public CollegeDto getCollegeById(@PathVariable Long id) {
        return collegeService.getCollegeById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public CollegeDto updateCollege(@PathVariable Long id,
                                    @Valid @RequestBody CollegeDto collegeDto) {
        return collegeService.updateCollege(id, collegeDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteCollege(@PathVariable Long id) {

        collegeService.deleteCollege(id);

        return "College Deleted Successfully";
    }
}