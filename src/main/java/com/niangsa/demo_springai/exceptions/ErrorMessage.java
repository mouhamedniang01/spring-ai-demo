package com.niangsa.demo_springai.exceptions;

import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record ErrorMessage(String message, Integer code, LocalDateTime timeStamp) {
}
