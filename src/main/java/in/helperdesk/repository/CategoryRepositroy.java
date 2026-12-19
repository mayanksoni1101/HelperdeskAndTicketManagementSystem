package in.helperdesk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.helperdesk.entity.Category;

public interface CategoryRepositroy extends JpaRepository<Category, Long>{

}
