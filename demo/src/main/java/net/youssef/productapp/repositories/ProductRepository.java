package net.youssef.productapp.repositories;

import net.youssef.productapp.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Long pour JpaRepository Represent L'ID
@Repository
public interface ProductRepository extends JpaRepository<Product , Long > {

}
