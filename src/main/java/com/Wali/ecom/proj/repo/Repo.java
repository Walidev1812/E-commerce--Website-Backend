package com.Wali.ecom.proj.repo;

import com.Wali.ecom.proj.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo extends JpaRepository<Product,Integer> {   //(JPARepo help in CRUD Operation on the basis of Primary Key)
    //JPQL in this we use class name instead of table and field instead of column name
   @Query("SELECT p FROM Product p WHERE "+
           "LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%')) OR "+
           "LOWER(p.brand) LIKE LOWER(CONCAT('%',:keyword,'%')) OR "
           +"LOWER(p.description) LIKE LOWER(CONCAT('%',:keyword,'%')) OR "+
           "LOWER(p.category) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    List<Product> searchProducts(String keyword);
}
