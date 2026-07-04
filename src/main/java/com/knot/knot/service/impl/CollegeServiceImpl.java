package com.knot.knot.service.impl;
import com.knot.knot.entity.College;
import com.knot.knot.exception.ResourceNotFoundException;
import com.knot.knot.dto.CollegeDto;
import com.knot.knot.mapper.CollegeMapper;
import com.knot.knot.repository.CollegeRepository;
import com.knot.knot.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CollegeServiceImpl implements CollegeService {

    @Autowired
    private CollegeRepository collegeRepository;

    @Override
    public CollegeDto saveCollege(CollegeDto collegeDto) {

        College college = CollegeMapper.toEntity(collegeDto);

        College savedCollege = collegeRepository.save(college);

        return CollegeMapper.toDto(savedCollege);
    }

    @Override
    public List<CollegeDto> getAllColleges() {

        List<College> colleges = collegeRepository.findAll();

        return colleges.stream()
                .map(CollegeMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CollegeDto getCollegeById(Long id) {

        College college = collegeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "College not found with id : " + id));
        return CollegeMapper.toDto(college);
    }

    @Override
    public CollegeDto updateCollege(Long id, CollegeDto collegeDto) {

        College existing = collegeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "College not found with id : " + id));

        existing.setName(collegeDto.getName());
        existing.setCity(collegeDto.getCity());
        existing.setEmail(collegeDto.getEmail());
        existing.setDescription(collegeDto.getDescription());
        existing.setState(collegeDto.getState());
        existing.setPhone(collegeDto.getPhone());
        existing.setWebsite(collegeDto.getWebsite());
        existing.setLogo(collegeDto.getLogo());

        College updatedCollege = collegeRepository.save(existing);

        return CollegeMapper.toDto(updatedCollege);
    }

    @Override
    public void deleteCollege(Long id) {

        College college = collegeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "College not found with id : " + id));

        collegeRepository.delete(college);
    }
}