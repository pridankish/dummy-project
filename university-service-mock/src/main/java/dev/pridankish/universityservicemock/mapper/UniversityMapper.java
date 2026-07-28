package dev.pridankish.universityservicemock.mapper;

import dev.pridankish.universityservicemock.dto.CreateUniversityDto;
import dev.pridankish.universityservicemock.dto.ResponseUniversityDto;
import dev.pridankish.universityservicemock.entity.University;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UniversityMapper {
    ResponseUniversityDto toDto(University university);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "groups", ignore = true)
    University toEntity(CreateUniversityDto createUniversityDto);
}
