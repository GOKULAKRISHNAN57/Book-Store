package BookStoreApplication.Category.Service;

import BookStoreApplication.Category.DTO.CategoryRequestDTO;
import BookStoreApplication.Category.DTO.CategoryResponseDTO;
import BookStoreApplication.Category.Entity.Category;
import BookStoreApplication.Category.Repository.CategoryRepository;
import Exceptions.CategoryException.CategoryAlreadyExistsException;
import Exceptions.CategoryException.CategoryDoesNotExists;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CategoryService implements CategoryServiceInterface{

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CategoryResponseDTO> getCategories() {

        List<Category> categories =  categoryRepository.findAll();

        return categories.stream().map((category -> {

            return modelMapper.map(category, CategoryResponseDTO.class);

        })).collect(Collectors.toList());

    }

    @Override
    public CategoryResponseDTO getCategoryById(Long id){

        Category category = categoryRepository.findById(id).orElseThrow(() -> new CategoryDoesNotExists(String.valueOf(id)));
        return modelMapper.map(category, CategoryResponseDTO.class);

    }

    @Override
    public CategoryResponseDTO addCategory(CategoryRequestDTO categoryRequestDTO){

        String categoryName = categoryRequestDTO.getName().trim();

        if(categoryRepository.existsByNameIgnoreCase(categoryName)){

            log.info("Category {} is Already Present in the DataBase.", categoryName);

            throw new CategoryAlreadyExistsException(categoryName);

        }

        Category category = modelMapper.map(categoryRequestDTO, Category.class);

        Category savedCategory = categoryRepository.save(category);

        log.info("Category {} is Added Successfully to the DataBase.", categoryName);

        return modelMapper.map(savedCategory, CategoryResponseDTO.class);

    }

    @Override
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO categoryRequestDTO){

        Category category = categoryRepository.findById(id).orElseThrow(() -> new CategoryDoesNotExists(String.valueOf(id)));

        category.setName(categoryRequestDTO.getName());
        category.setDescription(categoryRequestDTO.getDescription());

        Category updatedCategory = categoryRepository.save(category);

        return modelMapper.map(updatedCategory, CategoryResponseDTO.class);

    }

    @Override
    public void deleteCategory(Long id){

        Category category = categoryRepository.findById(id).orElseThrow(() -> new CategoryDoesNotExists(String.valueOf(id)));

        categoryRepository.delete(category);

    }




}
