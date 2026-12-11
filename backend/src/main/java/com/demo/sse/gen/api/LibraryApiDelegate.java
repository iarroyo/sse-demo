package com.demo.sse.gen.api;

import com.demo.sse.gen.model.CreateDocumentRequestDto;
import com.demo.sse.gen.model.CreateFolderRequestDto;
import com.demo.sse.gen.model.DocumentDto;
import com.demo.sse.gen.model.ErrorDto;
import com.demo.sse.gen.model.FolderDto;
import com.demo.sse.gen.model.ShareFolderRequestDto;
import com.demo.sse.gen.model.UserDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link LibraryApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
public interface LibraryApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /api/library/folders/{folderId}/documents : Create a document in a folder (members only)
     *
     * @param folderId  (required)
     * @param createDocumentRequestDto  (required)
     * @return The created document (status code 200)
     *         or Invalid request (status code 400)
     *         or The user may not access this resource (status code 403)
     *         or Resource not found (status code 404)
     * @see LibraryApi#createDocument
     */
    default @Valid ResponseEntity<DocumentDto> createDocument(String folderId,
        CreateDocumentRequestDto createDocumentRequestDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"id\" : \"id\", \"name\" : \"name\", \"folderId\" : \"folderId\", \"createdByUserId\" : \"createdByUserId\", \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /api/library/folders : Create a folder owned by the signed-in user
     *
     * @param createFolderRequestDto  (required)
     * @return The created folder (status code 200)
     *         or Invalid request (status code 400)
     * @see LibraryApi#createFolder
     */
    default @Valid ResponseEntity<FolderDto> createFolder(CreateFolderRequestDto createFolderRequestDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"id\" : \"id\", \"name\" : \"name\", \"ownerId\" : \"ownerId\", \"sharedWithUserIds\" : [ \"sharedWithUserIds\", \"sharedWithUserIds\" ] }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * DELETE /api/library/documents/{documentId} : Delete a document (folder members only)
     *
     * @param documentId  (required)
     * @return Deleted (status code 204)
     *         or The user may not access this resource (status code 403)
     *         or Resource not found (status code 404)
     * @see LibraryApi#deleteDocument
     */
    default ResponseEntity<Void> deleteDocument(String documentId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /api/library/folders/{folderId}/documents : List documents in a folder, newest first (members only)
     *
     * @param folderId  (required)
     * @return Documents in the folder (status code 200)
     *         or The user may not access this resource (status code 403)
     *         or Resource not found (status code 404)
     * @see LibraryApi#listDocuments
     */
    default @Valid ResponseEntity<List<@Valid DocumentDto>> listDocuments(String folderId) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ { \"id\" : \"id\", \"name\" : \"name\", \"folderId\" : \"folderId\", \"createdByUserId\" : \"createdByUserId\", \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\" }, { \"id\" : \"id\", \"name\" : \"name\", \"folderId\" : \"folderId\", \"createdByUserId\" : \"createdByUserId\", \"createdAt\" : \"2000-01-23T04:56:07.000+00:00\" } ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /api/library/folders : List folders the signed-in user owns or has been shared
     *
     * @return Folders visible to the user (status code 200)
     * @see LibraryApi#listFolders
     */
    default @Valid ResponseEntity<List<@Valid FolderDto>> listFolders() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ { \"id\" : \"id\", \"name\" : \"name\", \"ownerId\" : \"ownerId\", \"sharedWithUserIds\" : [ \"sharedWithUserIds\", \"sharedWithUserIds\" ] }, { \"id\" : \"id\", \"name\" : \"name\", \"ownerId\" : \"ownerId\", \"sharedWithUserIds\" : [ \"sharedWithUserIds\", \"sharedWithUserIds\" ] } ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /api/library/users : List every user except the signed-in one (for the share dialog)
     *
     * @return Other users (status code 200)
     * @see LibraryApi#listUsers
     */
    default @Valid ResponseEntity<List<@Valid UserDto>> listUsers() {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ { \"id\" : \"id\", \"username\" : \"username\", \"displayName\" : \"displayName\" }, { \"id\" : \"id\", \"username\" : \"username\", \"displayName\" : \"displayName\" } ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /api/library/folders/{folderId}/share : Share a folder with another user (owner only)
     *
     * @param folderId  (required)
     * @param shareFolderRequestDto  (required)
     * @return The updated folder (status code 200)
     *         or Invalid request (status code 400)
     *         or The user may not access this resource (status code 403)
     *         or Resource not found (status code 404)
     * @see LibraryApi#shareFolder
     */
    default @Valid ResponseEntity<FolderDto> shareFolder(String folderId,
        ShareFolderRequestDto shareFolderRequestDto) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"id\" : \"id\", \"name\" : \"name\", \"ownerId\" : \"ownerId\", \"sharedWithUserIds\" : [ \"sharedWithUserIds\", \"sharedWithUserIds\" ] }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"error\" : \"error\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
