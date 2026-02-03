package com.example.myshopapp_clean.data.repo

import com.example.myshopapp_clean.data.remote.RetrofitInstance
import com.example.myshopapp_clean.domain.model.Category
import com.example.myshopapp_clean.domain.model.Product
import com.example.myshopapp_clean.domain.model.ProductDetail
import com.example.myshopapp_clean.domain.repo.ProductRepo

class ProductRepoImpl : ProductRepo {
    override suspend fun getCategories(): List<Category> {
        return RetrofitInstance.api.getCategories().map {
            Category(
                slug = it.slug,
                name = it.name
            )
        }
    }

    override suspend fun getProductsByCategory(category: String): List<Product> {
        return RetrofitInstance
            .api
            .getProductsByCategory(category)
            .products.map {
                Product(
                    id = it.id,
                    title = it.title,
                    image = it.thumbnail,
                    price = it.price,
                    rating = it.rating
                )
            }
    }

    override suspend fun getProductDetails(id: Int): ProductDetail {
        val dto = RetrofitInstance.api.getProductDetails(id)
        return ProductDetail(
            id=dto.id,
            title=dto.title,
            images=dto.images,
            price=dto.price,
            rating=dto.rating,
            description=dto.description,
            brand=dto.brand
        )

    }


}



