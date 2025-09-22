package au.com.lodgerio.sbecommerceh2jpa.service;

import au.com.lodgerio.sbecommerceh2jpa.exceptions.APIException;
import au.com.lodgerio.sbecommerceh2jpa.exceptions.ResourceNotFoundException;
import au.com.lodgerio.sbecommerceh2jpa.model.Category;
import au.com.lodgerio.sbecommerceh2jpa.payload.CategoryDTO;
import au.com.lodgerio.sbecommerceh2jpa.payload.CategoryResponse;
import au.com.lodgerio.sbecommerceh2jpa.repositories.CategoryRepository;
import jakarta.persistence.Access;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class CategoryServiceImplementation implements CategoryService {

    private static final Logger log = LoggerFactory.getLogger(CategoryServiceImplementation.class);

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    /**************************** getAllCategories()  ****************************/
    @Override
    public CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder) {

        Sort sortByAndOrder = sortOrder.equalsIgnoreCase("asc")
            ? Sort.by(sortBy).ascending()
            : Sort.by(sortBy).descending();

        Pageable pageDetails = PageRequest.of(pageNumber, pageSize, sortByAndOrder);
        Page<Category> categoryPage = categoryRepository.findAll(pageDetails);

        List<Category> categories = categoryPage.getContent();
        if (categories.isEmpty())
            throw new APIException("No category created till now.");


        // we are converting categories to stream, and every object in the stream (by using map() method), we are mapping
        // category to CategoryDTO, see the code --> ".map(category -> modelMapper.map(category, CategoryDTO.class))"
        // we need to use stream here, because we are converting list of objects

        // every category, we are using modelMapper, convert it to object of type CategoryDTO
        List<CategoryDTO> categoryDTOS = categories.stream()
            .map(category -> modelMapper.map(category, CategoryDTO.class))
            .toList();

        // we used categoryDTOS to create a category response
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(categoryDTOS);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setLastPage(categoryPage.isLast());

        return categoryResponse;
    }

    /**************************** createCategory()  ****************************/
    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        // converting DTO to category
        Category category = modelMapper.map(categoryDTO, Category.class);
        Category categoryFromDb = categoryRepository.findByCategoryName(category.getCategoryName());
        if (categoryFromDb != null)
            throw new APIException("Category with the name " + category.getCategoryName() + " already exists !!!");
        Category savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }

    /**************************** deleteCategory()  ****************************/
    @Override
    public CategoryDTO deleteCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));

        categoryRepository.delete(category);
        return modelMapper.map(category, CategoryDTO.class);
    }

    /**************************** updateCategory()  ****************************/
    @Override
    public CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId) {
        Category savedCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));

        Category category = modelMapper.map(categoryDTO, Category.class);
        category.setCategoryId(categoryId);
        savedCategory = categoryRepository.save(category);
        return modelMapper.map(savedCategory, CategoryDTO.class);
    }


/*    @Override
     public List<Category> getAllCategories() {
        // return categoryRepository.findAll();
        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty())
            throw new APIException("No category created till now.");
        return categories;
    } was changed to DTO above */

/*    @Override
    public void addCategory(Category category) {
        // categoryRepository.save(category);
        Category savedCategory = categoryRepository.findByCategoryName(category.getCategoryName());
        if (savedCategory != null)
            throw new APIException("Category already exists");
        categoryRepository.save(category);
    } was changed to DTO above */


/*    @Override
    public String deleteCategory(Long categoryId) {

        List<Category> categories = categoryRepository.findAll();

        Category categoryToDelete = categories.stream()
                .filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
                //.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found"));
        categoryRepository.delete(categoryToDelete);
        return "Category with category id " + categoryId + " deleted successfully";
    } was changed to DTO above */


/*    @Override
    public String deleteCategoryBetterVersion(Long categoryId) {
        Category categoryIdToDelete = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category Not Found"));
        categoryRepository.delete(categoryIdToDelete);

        return "Category with category id " + categoryId + " deleted successfully";
    } was changed to DTO above */

/*    @Override
    public Category updateCategory(Category category, Long categoryId) {
        List<Category> categories = categoryRepository.findAll();
        Optional<Category> categoryToUpdate = categories.stream()
                .filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst();

        // another way (if-else) instead of orElseThrow mentioned above
        if (categoryToUpdate.isPresent()) {
            Category existingCategory = categoryToUpdate.get();
            existingCategory.setCategoryName(category.getCategoryName());
            Category updatedCategory = categoryRepository.save(existingCategory);

            return updatedCategory;

        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found");
        }
    } was changed to DTO above */

/*    @Override
    public Category updateCategoryBetterVersion(Category category, Long categoryId) {
        // Instead of getting all categories like above, we use findById
        //Optional<Category> categoryIdToUpdate = categoryRepository.findById(categoryId);

        Category categoryIdToUpdate = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));
                //.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category Not Found"));
        category.setCategoryId(categoryId);
        categoryIdToUpdate = categoryRepository.save(category);
        return categoryIdToUpdate;

    } was changed to DTO above */

}

