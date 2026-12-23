package in.helperdesk.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import in.helperdesk.dto.CategoryRequest;
import in.helperdesk.dto.CategoryResponse;
import in.helperdesk.service.CategoryService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	private CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}
	
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED)
	public ApiResponse<CategoryResponse> addCategory(@Valid @RequestBody CategoryRequest categoryRequest){
		return categoryService.addCategory(categoryRequest);
	}
	
	@GetMapping
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<List<CategoryResponse>> fetchAllCategories(@RequestParam(defaultValue = "0") int page , @RequestParam(defaultValue = "10") int size){
		return categoryService.getAllCategories(page , size);
	}
	
	@GetMapping("/{id}")
	@ResponseStatus(code = HttpStatus.FOUND)
	public ApiResponse<CategoryResponse> fecthCategoryById(@PathVariable Long id){
		return categoryService.getCategoryById(id);
	}
	
	@PutMapping("/{id}")
	@ResponseStatus(code = HttpStatus.OK)
	public ApiResponse<CategoryResponse> updateCategoryById(@PathVariable Long id ,@Valid @RequestBody CategoryRequest categoryRequest){
		return categoryService.updateCategoryById(id , categoryRequest);
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(code = HttpStatus.GONE)
	public ApiResponse<CategoryResponse> removeCategoryById(@PathVariable Long id){
		return categoryService.deleteCategoryById(id);
	}
}
