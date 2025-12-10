package by.freddykray.ws.productmicroservice.controller;

import by.freddykray.ws.productmicroservice.dto.CreateProductDto;
import by.freddykray.ws.productmicroservice.service.ProductService;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
public class ProductController {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Object> createProduct(@RequestBody CreateProductDto createProductDto) {
        String productId = null;
        try {
          productId = productService.createProduct(createProductDto);
      } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorMessage(new Date(),
                                                                                         e.getMessage()));
      }

        return ResponseEntity.status(HttpStatus.CREATED).body(productId);
    }

}
