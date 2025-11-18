package nbcc.springproducts.repositories;

import nbcc.springproducts.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    default Product get(int id) {
        return findById(id).orElse(null);
    }

    default Product insert(Product product) {
        return save(product);
    }

    default Product update(Product product) {
        return save(product);
    }
}


