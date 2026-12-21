package in.helperdesk.service;

import in.helperdesk.repository.CategoryRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import in.helperdesk.controller.ApiResponse;
import in.helperdesk.dto.CategoryRequest;
import in.helperdesk.dto.CategoryResponse;
import in.helperdesk.entity.Category;

@Service
public class CategoryService {

	private CategoryRepository categoryRepository;

	CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	public ApiResponse<CategoryResponse> addCategory(CategoryRequest categoryRequest) {
		Category category = new Category();
		category.setCategoryName(categoryRequest.name());
		category.setDescription(categoryRequest.description());
		categoryRepository.save(category);
		return new ApiResponse<CategoryResponse>(HttpStatus.CREATED.value(), Instant.now(), "New Category created with id : " + category.getId(),mapToCategoryResponse(category));
	}
	
	private CategoryResponse mapToCategoryResponse(Category category) {
		return new CategoryResponse(
				category.getId(),
				category.getCategoryName(),
				category.getDescription()
				);
	}

	public ApiResponse<List<CategoryResponse>> getAllCategories(int page , int size) {
		Page<Category> response = categoryRepository.findAll(PageRequest.of(page, size)); 
		List<CategoryResponse> categories = new ArrayList<CategoryResponse>();
		for(Category category : response.getContent()) {
			categories.add(mapToCategoryResponse(category));
		}
		return new ApiResponse<List<CategoryResponse>>(HttpStatus.FOUND.value(), Instant.now(), "List of categories present in database...", categories);
	}

}
