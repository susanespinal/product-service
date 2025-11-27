# product-service

## Arquitectura
```
product/
 ├── controller/
 │    ├── CategoryController.java
 |    ├── ProductController.java
 |    └── KafkaTestController.java
 ├── dto/
 │    ├── CategoryRequest.java
 │    ├── CategoryResponse.java
 │    ├── ErrorResponse.java
 │    ├── ProductRequest.java
 │    ├── ProductResponse.java
 │    └── ProductSummaryResponse.java
 ├── exceptions/
 │    ├── CategoryAlreadyExistsException.java
 │    ├── GlobalExceptionHandler.java
 │    └── ResourceNotFoundException.java
 ├── kafka/
 |    └── consumer/
 |         └──
 |    └── event/
 |         └── ProductCreatedEvent.java
 |    └── producer/
 |         └── ProductEventProducer
 ├── mapper/
 │    └── ProductMapper.java
 ├── model/
 │    ├── Category.java
 │    └── Product.java
 ├── repository/
 │    ├── CategoryRepository.java
 │    └── ProductRepository.java
 ├── service/
 │    ├── CategoryService.java
 │    └── ProductService.java
 └── ProductServiceApplication.java
      
```
