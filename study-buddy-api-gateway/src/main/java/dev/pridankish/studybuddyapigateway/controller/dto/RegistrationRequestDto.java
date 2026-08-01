package dev.pridankish.studybuddyapigateway.controller.dto;

public record RegistrationRequestDto(String username,
                                     String password,
                                     String group) {
}
