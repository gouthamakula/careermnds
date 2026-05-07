## POV Creator

### Core :
Courses <- product
- Create Course
- Create Video
- Create Quizzes
- Create Contest (games)
- Create PDF
- Create Audio
- Create Course Bundle (Merge Multiple Courses)

Helpers :
- Communications
- Performance
- subscription

## POV Student
### Core :
Courses
- View Courses
- Recently Viewed
- Metadata
- Category of Courses
- Purchase Checkout
- Reviews

Helpers :
- Communications


### Logs
- DEBUG // local - 0 
- WARN // deprecation - 1
- INFO // create row in table - 2 
- ERROR // nullpointer dividebyzero - 3

### Having Multiple profiles for prod and dev
- using application-<profile>.properties
- ```spring.profiles.active=prod```

### Different types of beans
- ProductController <ProductRequestDTO, ProductResponseDTO>
- ProductService // createProduct, deleteProduct
- ProductRepository // operation on database e.g. create, delete
- Product // database model