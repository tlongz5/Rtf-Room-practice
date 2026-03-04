package com.example.rtfroom

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rtfroom.bai1.ApiImpl
import com.example.rtfroom.bai1.ApiService
import com.example.rtfroom.bai1.TodoAdapter
import com.example.rtfroom.bai1.TodoDao
import com.example.rtfroom.bai2.ProductAdapter
import com.example.rtfroom.bai2.ProductApi
import com.example.rtfroom.bai2.ProductDao
import com.example.rtfroom.bai2.ProductService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var apiService: ApiService
    private lateinit var todoDao: TodoDao

    private lateinit var productDao: ProductDao
    private lateinit var productService: ProductService
    private lateinit var rcv: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        rcv = findViewById(R.id.rcv)
        rcv.layoutManager = LinearLayoutManager(this)

//      bai1()
        bai2()




    }

    private fun bai2() {
        productService = ProductApi()
        productDao = AppDatabase.getInstance(this).productDao()

        rcv.adapter = ProductAdapter(callback = {
            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    productDao.updateFavorite(it.id, !it.isFavorite)
                }
            }
        })

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                productDao.getAll().collectLatest { crrList ->
                    (rcv.adapter as ProductAdapter).submitList(crrList)
                }
            }
        }

        lifecycleScope.launch {
            val remoteList = withContext(Dispatchers.IO) { productService.getProduct() }
            if (remoteList.isSuccessful) {
                val productList = remoteList.body()!!.map { it.toProduct() }
                withContext(Dispatchers.IO) {
                    productDao.insertAll(productList)
                }
            }

        }

    }

    private fun bai1() {
        todoDao = AppDatabase.getInstance(this).todoDao()

        apiService = ApiImpl()
        lifecycleScope.launch {
            val localList = withContext(Dispatchers.IO) {
                todoDao.getAll()
            }
            if (localList.isNotEmpty()) {
                rcv.adapter = TodoAdapter(localList)
            }
            val remoteList = withContext(Dispatchers.IO) { apiService.getTodos() }
            if (remoteList.isNotEmpty()) {
                withContext(Dispatchers.IO) {
                    todoDao.deleteAll()
                    todoDao.insertAll(remoteList)
                }
                rcv.adapter = TodoAdapter(remoteList)
            }
        }
    }
}