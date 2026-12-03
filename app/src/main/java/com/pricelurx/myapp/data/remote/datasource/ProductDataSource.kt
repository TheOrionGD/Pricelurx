package com.pricelurx.myapp.data.remote.datasource

import com.pricelurx.myapp.core.model.PriceSnapshot
import com.pricelurx.myapp.core.model.Product
import com.pricelurx.myapp.core.model.ProductVariant
import com.pricelurx.myapp.core.model.Store

interface ProductDataSource {
    suspend fun searchProducts(query: String): Result<List<Product>>
    suspend fun getProduct(productId: String): Result<Product>
    suspend fun getPrice(productId: String, store: Store): Result<PriceSnapshot>
    suspend fun getVariants(productId: String): Result<List<ProductVariant>>
}
