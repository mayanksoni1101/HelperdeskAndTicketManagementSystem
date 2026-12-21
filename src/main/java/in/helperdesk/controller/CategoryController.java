package in.helperdesk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.CategoryRequest;
import in.helperdesk.dto.CategoryResponse;
import in.helperdesk.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	private CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public ApiResponse<CategoryResponse> addCategory(@RequestBody CategoryRequest categoryRequest){
		return categoryService.addCategory(categoryRequest);
	}
	
	@GetMapping
	public ApiResponse<List<CategoryResponse>> fetchAllCategories(@RequestParam int page , @RequestParam int size){
		return categoryService.getAllCategories(page , size);
	}

}
