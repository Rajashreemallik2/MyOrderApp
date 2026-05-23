package com.example.myordersapp.model

data class OrderModel(
    val title: String,
    val date: String,
    val orderId: String,
    val pickUp: String,
    val drop: String,
    val price: String
)