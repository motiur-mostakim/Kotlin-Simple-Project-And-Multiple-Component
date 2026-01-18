package com.example.component_project.api_integrate

class ProductRepository {

    suspend fun getProducts(limit: Int): ApiResult<ProductResponse> {
        return ApiHelper.safeApiCall {
            RetrofitClient.api.getProducts(limit)
        }
    }
    suspend fun getCategories(): ApiResult<List<CategoryModel>> {
        return try {
            val response = RetrofitClient.api.getCategories()
            ApiResult.Success(response)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage ?: "Something went wrong")
        }
    }

//    suspend fun addProduct(
//        request: AddProductRequest
//    ): ApiResult<Product> {
//        return ApiHelper.safeApiCall {
//            RetrofitClient.api.addProduct(request)
//        }
//    }
}
