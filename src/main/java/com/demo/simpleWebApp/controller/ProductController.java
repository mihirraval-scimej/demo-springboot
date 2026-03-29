package com.demo.simpleWebApp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.simpleWebApp.common.ApiResponse;
import com.demo.simpleWebApp.dto.ProductCreateRequest;
import com.demo.simpleWebApp.dto.ProductResponse;
import com.demo.simpleWebApp.dto.ProductUpdateRequest;
import com.demo.simpleWebApp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<ProductResponse>>> list() {
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.success(productService.findAll()));
	}

	@PostMapping("/create")
	public ResponseEntity<ApiResponse<ProductResponse>> create(@RequestBody ProductCreateRequest request) {
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.success(productService.create(request)));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ProductResponse>> update(
			@PathVariable Long id,
			@RequestBody ProductUpdateRequest request) {
		return productService.update(id, request)
				.map(p -> ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(p)))
				.orElseGet(() -> ResponseEntity.status(HttpStatus.OK).body(ApiResponse.notFound()));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
		if (productService.delete(id)) {
			return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(null));
		}
		return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.notFound());
	}
}
