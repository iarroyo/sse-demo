package com.demo.sse.web;

import com.demo.sse.gen.model.DocumentDto;
import com.demo.sse.gen.model.FolderDto;
import com.demo.sse.gen.model.TopicDto;
import com.demo.sse.gen.model.UserDto;
import com.demo.sse.model.Document;
import com.demo.sse.model.Folder;
import com.demo.sse.model.Topic;
import com.demo.sse.model.User;
import com.demo.sse.security.AuthenticatedUser;

import java.time.ZoneOffset;
import java.util.LinkedHashSet;

/** Converts between domain models and the DTOs generated from the OpenAPI spec. */
public final class ApiMapper {

    private ApiMapper() {
    }

    public static UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getDisplayName());
    }

    public static UserDto toDto(AuthenticatedUser user) {
        return new UserDto(user.getId(), user.getUsername(), user.getDisplayName());
    }

    public static FolderDto toDto(Folder folder) {
        return new FolderDto(
                folder.getId(),
                folder.getName(),
                folder.getOwnerId(),
                new LinkedHashSet<>(folder.getSharedWithUserIds()));
    }

    public static DocumentDto toDto(Document document) {
        return new DocumentDto(
                document.getId(),
                document.getName(),
                document.getFolderId(),
                document.getCreatedByUserId(),
                document.getCreatedAt().atOffset(ZoneOffset.UTC));
    }

    public static Topic toTopic(TopicDto dto) {
        return new Topic(dto.getEventName(), dto.getResourceId());
    }
}
