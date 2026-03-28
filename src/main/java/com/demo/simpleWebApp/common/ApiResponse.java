package com.demo.simpleWebApp.common;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

	private Instant timestamp;
	private T data;
	private String status;

	public static <T> ApiResponse<T> success(T data) {
		return ApiResponse.<T>builder()
				.timestamp(Instant.now())
				.status("SUCCESS")
				.data(data)
				.build();
	}

	public static <T> ApiResponse<T> notFound() {
		return ApiResponse.<T>builder()
				.timestamp(Instant.now())
				.status("NOT_FOUND")
				.data(null)
				.build();
	}

	public static <T> ApiResponse<T> error() {
		return ApiResponse.<T>builder()
				.timestamp(Instant.now())
				.status("ERROR")
				.data(null)
				.build();
	}
}
