package by.freddykray.ws.productmicroservice.service;

import by.freddykray.ws.productmicroservice.dto.CreateProductDto;
import java.util.concurrent.ExecutionException;

public interface ProductService {

    String createProduct(CreateProductDto createProductDto)
            throws ExecutionException, InterruptedException;
}
