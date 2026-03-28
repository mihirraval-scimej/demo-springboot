package com.demo.simpleWebApp.service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.demo.simpleWebApp.dto.ProductCreateRequest;
import com.demo.simpleWebApp.dto.ProductResponse;
import com.demo.simpleWebApp.dto.ProductUpdateRequest;
import com.demo.simpleWebApp.model.Product;

@Service
public class ProductService {

	private final Map<Long, Product> products = new ConcurrentHashMap<>();
	private final AtomicLong idSequence = new AtomicLong(3);

	public ProductService() {
		products.put(1L, Product.builder()
				.id(1L)
				.name("Wireless Mouse")
				.description("Ergonomic wireless mouse")
				.price(new BigDecimal("29.99"))
				.build());
		products.put(2L, Product.builder()
				.id(2L)
				.name("USB-C Cable")
				.description("1m braided USB-C cable")
				.price(new BigDecimal("12.50"))
				.build());
		products.put(3L, Product.builder()
				.id(3L)
				.name("Desk Mat")
				.description("Large fabric desk mat")
				.price(new BigDecimal("45.00"))
				.build());
	}

	public List<ProductResponse> findAll() {
		return products.values().stream()
				.sorted(Comparator.comparing(Product::getId))
				.map(this::toResponse)
				.toList();
	}

	public ProductResponse create(ProductCreateRequest request) {
		long id = idSequence.incrementAndGet();
		Product product = Product.builder()
				.id(id)
				.name(request.getName())
				.description(request.getDescription())
				.price(request.getPrice())
				.build();
		products.put(id, product);
		return toResponse(product);
	}

	public Optional<ProductResponse> update(Long id, ProductUpdateRequest request) {
		Product existing = products.get(id);
		if (existing == null) {
			return Optional.empty();
		}
		Product updated = Product.builder()
				.id(id)
				.name(request.getName())
				.description(request.getDescription())
				.price(request.getPrice())
				.build();
		products.put(id, updated);
		return Optional.of(toResponse(updated));
	}

	public boolean delete(Long id) {
		return products.remove(id) != null;
	}

	private ProductResponse toResponse(Product product) {
		return ProductResponse.builder()
				.id(product.getId())
				.name(product.getName())
				.description(product.getDescription())
				.price(product.getPrice())
				.build();
	}
}
