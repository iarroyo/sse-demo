package com.demo.sse.security;

/** No signed-in user on the request. Mapped to 401 by the API exception handler. */
public class UnauthenticatedException extends RuntimeException {

    public UnauthenticatedException() {
        super("Not authenticated");
    }
}
