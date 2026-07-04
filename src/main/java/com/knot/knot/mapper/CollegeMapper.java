package com.knot.knot.mapper;

import com.knot.knot.dto.CollegeDto;
import com.knot.knot.entity.College;

public class CollegeMapper {

    public static College toEntity(CollegeDto dto) {

        College college = new College();

        college.setId(dto.getId());
        college.setName(dto.getName());
        college.setCity(dto.getCity());
        college.setEmail(dto.getEmail());
        college.setDescription(dto.getDescription());
        college.setState(dto.getState());
        college.setPhone(dto.getPhone());
        college.setWebsite(dto.getWebsite());
        college.setLogo(dto.getLogo());

        return college;
    }

    public static CollegeDto toDto(College college) {


            CollegeDto dto = new CollegeDto();

            dto.setId(college.getId());
            dto.setName(college.getName());
            dto.setCity(college.getCity());
            dto.setState(college.getState());
            dto.setEmail(college.getEmail());
            dto.setPhone(college.getPhone());
            dto.setWebsite(college.getWebsite());
            dto.setLogo(college.getLogo());
            dto.setDescription(college.getDescription());



        return dto;
    }
}