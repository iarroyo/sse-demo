package com.demo.sse.delegate;

import com.demo.sse.gen.api.LibraryApiDelegate;
import com.demo.sse.gen.model.CreateDocumentRequestDto;
import com.demo.sse.gen.model.CreateFolderRequestDto;
import com.demo.sse.gen.model.DocumentDto;
import com.demo.sse.gen.model.FolderDto;
import com.demo.sse.gen.model.ShareFolderRequestDto;
import com.demo.sse.gen.model.UserDto;
import com.demo.sse.security.CurrentUser;
import com.demo.sse.service.LibraryService;
import com.demo.sse.web.ApiMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.demo.sse.web.BadRequestException.requireText;

/**
 * Not-found and access errors from LibraryService (NoSuchElementException,
 * SecurityException) are turned into 404 and 403 by ApiExceptionHandler.
 */
@Service
@RequiredArgsConstructor
public class LibraryApiDelegateImpl implements LibraryApiDelegate {

    private final LibraryService libraryService;

    @Override
    public ResponseEntity<List<UserDto>> listUsers() {
        // Every user except the caller, for the share dialog
        String currentUserId = CurrentUser.require().getId();
        List<UserDto> others = libraryService.getAllUsers().stream()
                .filter(u -> !u.getId().equals(currentUserId))
                .map(ApiMapper::toDto)
                .toList();
        return ResponseEntity.ok(others);
    }

    @Override
    public ResponseEntity<List<FolderDto>> listFolders() {
        String userId = CurrentUser.require().getId();
        return ResponseEntity.ok(libraryService.getFoldersForUser(userId).stream()
                .map(ApiMapper::toDto)
                .toList());
    }

    @Override
    public ResponseEntity<FolderDto> createFolder(CreateFolderRequestDto request) {
        String name = requireText(request.getName(), "name");
        String userId = CurrentUser.require().getId();
        return ResponseEntity.ok(ApiMapper.toDto(libraryService.createFolder(name, userId)));
    }

    @Override
    public ResponseEntity<FolderDto> shareFolder(String folderId, ShareFolderRequestDto request) {
        String userId = CurrentUser.require().getId();
        return ResponseEntity.ok(ApiMapper.toDto(
                libraryService.shareFolder(folderId, userId, request.getUserId())));
    }

    @Override
    public ResponseEntity<List<DocumentDto>> listDocuments(String folderId) {
        String userId = CurrentUser.require().getId();
        return ResponseEntity.ok(libraryService.getDocumentsInFolder(folderId, userId).stream()
                .map(ApiMapper::toDto)
                .toList());
    }

    @Override
    public ResponseEntity<DocumentDto> createDocument(String folderId, CreateDocumentRequestDto request) {
        String name = requireText(request.getName(), "name");
        String userId = CurrentUser.require().getId();
        return ResponseEntity.ok(ApiMapper.toDto(libraryService.createDocument(name, folderId, userId)));
    }

    @Override
    public ResponseEntity<Void> deleteDocument(String documentId) {
        libraryService.deleteDocument(documentId, CurrentUser.require().getId());
        return ResponseEntity.noContent().build();
    }
}
