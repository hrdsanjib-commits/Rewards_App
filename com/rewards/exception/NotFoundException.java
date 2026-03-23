package com.rewards.exception;

/**
 * Simple not-found exception for resources.
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
