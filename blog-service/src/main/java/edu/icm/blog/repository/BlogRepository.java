package edu.icm.blog.repository;

import edu.icm.blog.controller.BlogController;
import edu.icm.blog.model.entity.BlogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<BlogEntity,Long>{

}
