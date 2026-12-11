package com.demo.sse.delegate;

import com.demo.sse.gen.api.AuthApiDelegate;
import com.demo.sse.gen.model.UserDto;
import com.demo.sse.security.CurrentUser;
import com.demo.sse.web.ApiMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthApiDelegateImpl implements AuthApiDelegate {

    @Override
    public ResponseEntity<UserDto> getCurrentUser() {
        return ResponseEntity.ok(ApiMapper.toDto(CurrentUser.require()));
    }
}
