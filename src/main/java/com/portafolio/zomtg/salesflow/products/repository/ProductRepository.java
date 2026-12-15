package com.portafolio.zomtg.salesflow.products.repository;

import com.portafolio.zomtg.salesflow.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByStoreId(UUID storeId);

    @Query(value = "select count(*)  as total_products from products where store_id= :storeId" , nativeQuery = true)
    Integer getTotalProductsByStoreId(@Param("storeId")  UUID storeId);

    @Query (value= "select Coalesce(sum(existence),0) as total_items from products where store_id=:storeId ", nativeQuery = true)
    Integer getTotalItemsByStoreId(@Param("storeId")  UUID storeId);


}
