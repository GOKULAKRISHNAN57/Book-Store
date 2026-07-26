package BookStoreApplication.Category.Service;

import BookStoreApplication.Category.DTO.CategoryRequestDTO;
import BookStoreApplication.Category.DTO.CategoryResponseDTO;

import java.util.List;

public interface CategoryServiceInterface {

    List<CategoryResponseDTO> getCategories();

    CategoryResponseDTO addCategory(CategoryRequestDTO categoryRequestDTO);

    CategoryResponseDTO getCategoryById(Long id);

    CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryRequestDTO);

    void deleteCategory(Long id);

}
