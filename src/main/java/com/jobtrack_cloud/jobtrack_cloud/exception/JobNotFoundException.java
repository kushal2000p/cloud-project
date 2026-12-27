package com.jobtrack_cloud.jobtrack_cloud.exception;

public class JobNotFoundException extends RuntimeException {

    public JobNotFoundException(String message) {
        super(message);
    }
}