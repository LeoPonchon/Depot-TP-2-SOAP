package org.test.soap.client.service;

public class ClientPortalException extends RuntimeException {
    public ClientPortalException(String message) {
        super(message);
    }

    public ClientPortalException(String message, Throwable cause) {
        super(message, cause);
    }
}

