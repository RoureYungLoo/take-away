# take-away

Take away is a project based Spring Boot technology.

# 技术选型

- Java 17
- MySQL 8
- Spring 6.2.18
- Spring Boot 3.5.14
- MyBatis 3.5.19


# SQL

1. address_book
2. category
3. dish
4. dish_flavor
5. orders
6. order_detail
7. setmeal
8. setmeal_dish
9. shopping_cart
10. employee
11. user

主表 user
子表 address_book

主表 orders
子表 order_detail

主表 dish
子表 dish_flavor

主表 category
子表 dish

orders表关联user表, address_book表
order_detail表关联orders表, dish表, setmeal 表



[E-R 图的不同表示方法（Chen 方法和 Crow‘s foot 方法）_er图有几种画法-CSDN博客](https://blog.csdn.net/aopstudio/article/details/122772545)


```mermaid
erDiagram
    USER {
        bigint id PK
    }
    
    ADDRESS_BOOK {
        bigint id PK
        bigint user_id FK
       
    }
    
    CATEGORY {
        bigint id PK
       
    }
    
    DISH {
        bigint id PK
        bigint category_id FK
        
    }
    
    DISH_FLAVOR {
        bigint id PK
        bigint dish_id FK
        
    }
    
    SETMEAL {
        bigint id PK
        bigint category_id FK
       
    }
    
    SETMEAL_DISH {
        bigint id PK
        varchar setmeal_id FK
        varchar dish_id FK
       
    }
    
    ORDERS {
        bigint id PK
        bigint user_id FK
        bigint address_book_id FK
        
    }
    
    ORDER_DETAIL {
        bigint id PK
        bigint order_id FK
        bigint dish_id FK
        bigint setmeal_id FK
        
    }
    
    SHOPPING_CART {
        bigint id PK
        bigint user_id FK
        bigint dish_id FK
        bigint setmeal_id FK
        
    }
    
    EMPLOYEE {
        bigint id PK
        
    }
    
    USER ||--o{ ADDRESS_BOOK : "has"
    USER ||--o{ ORDERS : "places"
    USER ||--o{ SHOPPING_CART : "has"
    CATEGORY ||--o{ DISH : "contains"
    CATEGORY ||--o{ SETMEAL : "contains"
    DISH ||--o{ DISH_FLAVOR : "has"
    DISH ||--o{ ORDER_DETAIL : "appears in"
    DISH ||--o{ SETMEAL_DISH : "included in"
    SETMEAL ||--o{ ORDER_DETAIL : "appears in"
    SETMEAL ||--o{ SETMEAL_DISH : "contains"
    ORDERS ||--o{ ORDER_DETAIL : "has"
    ADDRESS_BOOK ||--o{ ORDERS : "used in"
```