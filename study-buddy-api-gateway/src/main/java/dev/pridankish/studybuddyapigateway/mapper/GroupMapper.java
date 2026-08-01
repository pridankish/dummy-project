package dev.pridankish.studybuddyapigateway.mapper;

import dev.pridankish.studybuddyapigateway.controller.dto.CreateGroupDto;
import dev.pridankish.studybuddyapigateway.controller.dto.ResponseGroupDto;
import org.mapstruct.Mapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    @BeanMapping(ignoreByDefault = true)
    @Mapping(source = "name", target = "groupName")
    @Mapping(source = "universityId", target = "universityId")
    dev.pridankish.grpc.interfaces.CreateGroupDto toGrpcProto(CreateGroupDto request);

    @Mapping(source = "groupId", target = "id")
    @Mapping(source = "groupName", target = "name")
    ResponseGroupDto toSwag(dev.pridankish.grpc.interfaces.ResponseGroupDto groupGrpcProto);
}
