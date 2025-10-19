package store.product;

import java.util.List;
import java.util.stream.StreamSupport;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {

    private final Logger logger = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ProductRepository productRepository;

    public Product create(Product product) {
        if (product == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Product payload is required!"
            );
        }

        // name
        if (product.name() == null || product.name().trim().isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Name is mandatory!"
            );
        }
        product.name(product.name().trim());

        // unit
        if (product.unit() == null || product.unit().trim().isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Unit is mandatory!"
            );
        }
        product.unit(product.unit().trim());

        // price
        if (product.price() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price is mandatory!"
            );
        }
        if (product.price().signum() < 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Price cannot be negative!"
            );
        }

        // (Opcional) regra de unicidade por nome:
        // se desejar, exponha um método no repository como findByNameIgnoreCase
        // e descomente este bloco.
        /*
        if (productRepository.findByNameIgnoreCase(product.name()) != null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Product already registered!"
            );
        }
        */

        return productRepository.save(
            new ProductModel(product)
        ).to();
    }

    public List<Product> findAll() {
        return StreamSupport.stream(
            productRepository.findAll().spliterator(), false
        )
        .map(ProductModel::to)
        .toList();
    }

    public Product findById(String id) {
        return productRepository.findById(id)
                .map(ProductModel::to)
                .orElse(null);
    }

    public void delete(String id) {
        productRepository.delete(new ProductModel().id(id));
    }
}
