package com.example.rtfroom

import com.example.rtfroom.bai2.Product
import com.example.rtfroom.bai2.ProductDTO

fun ProductDTO.toProduct(): Product {
    return Product(this.id, this.title, this.price, this.image, false)
}