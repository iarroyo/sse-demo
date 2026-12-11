package com.demo.sse.gen.api;

import com.demo.sse.gen.model.CreateDocumentRequestDto;
import com.demo.sse.gen.model.CreateFolderRequestDto;
import com.demo.sse.gen.model.DocumentDto;
import com.demo.sse.gen.model.ErrorDto;
import com.demo.sse.gen.model.FolderDto;
import com.demo.sse.gen.model.ShareFolderRequestDto;
import com.demo.sse.gen.model.UserDto;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.28.0")
@Controller
@RequestMapping("${openapi.sSEDemo.base-path:}")
public class LibraryApiController implements LibraryApi {

    private final LibraryApiDelegate delegate;

    public LibraryApiController(@Autowired(required = false) LibraryApiDelegate delegate) {
        this.delegate = Optional.ofNullable(delegate).orElse(new LibraryApiDelegate() {});
    }

    @Override
    public LibraryApiDelegate getDelegate() {
        return delegate;
    }

}
