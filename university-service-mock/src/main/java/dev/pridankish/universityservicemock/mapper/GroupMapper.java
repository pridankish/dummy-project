package dev.pridankish.universityservicemock.mapper;

import dev.pridankish.universityservicemock.dto.CreateGroupDto;
import dev.pridankish.universityservicemock.dto.ResponseGroupDto;
import dev.pridankish.universityservicemock.entity.Group;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "university", ignore = true)
    @Mapping(target = "lessons", ignore = true)
    Group toEntity(CreateGroupDto createGroupDto);

    @Mapping(source = "groupName", target = "name")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "university", ignore = true)
    @Mapping(target = "lessons", ignore = true)
    Group fromGrpcProtoToEntity(dev.pridankish.grpc.interfaces.CreateGroupDto createGroupDto);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "id", target = "groupId")
    @Mapping(source = "name", target = "groupName")
    @Mapping(source = "university.id", target = "universityId")
    dev.pridankish.grpc.interfaces.ResponseGroupDto fromEntityToGrpcProto(Group group);

    @Mapping(source = "university.id", target = "universityId")
    ResponseGroupDto toDto(Group group);
}
