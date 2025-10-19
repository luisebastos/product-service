package store.product;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends CrudRepository<ProductModel, String> {

    // (Opcional) para regra de unicidade por nome
    ProductModel findByNameIgnoreCase(String name);

    // (Opcional) para "search by like name"
    Iterable<ProductModel> findByNameContainingIgnoreCase(String name);
}
