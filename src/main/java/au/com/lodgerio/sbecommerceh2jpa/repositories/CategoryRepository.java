package au.com.lodgerio.sbecommerceh2jpa.repositories;

import au.com.lodgerio.sbecommerceh2jpa.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    // add a custom method if JPA is not giving you
    Category findByCategoryName(@NotBlank @Size(min =5, message = "Category name must contain at least 5 characters") String categoryName);
}
