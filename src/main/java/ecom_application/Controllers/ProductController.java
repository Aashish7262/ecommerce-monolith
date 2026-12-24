package ecom_application.Controllers;

import ecom_application.Service.ProductService;
import ecom_application.dto.ProductResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {
     private final ProductService productService ;
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductResponse productResponse){
        return new ResponseEntity<ProductResponse>((ProductResponse) productService.createProduct(productResponse), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProducts(){
        return ResponseEntity.ok(productService.getAllproducts());
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id,@RequestBody ProductResponse productResponse){
        return productService.updateproduct(id, productResponse)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
                 Boolean deleted = productService.deleteProduct(id);
                if(deleted){
                    return ResponseEntity.noContent().build();
                }
                return ResponseEntity.notFound().build();
    }
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProducts(@RequestParam String keyword){
        return ResponseEntity.ok(productService.searchProducts(keyword));
    }

}
