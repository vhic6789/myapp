package com.myapp.project261.Repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener
import com.myapp.project261.domain.CategoryModel
import com.myapp.project261.domain.FoodModel
import android.util.Log

class MainRepository {
    private val firebaseDatabase = FirebaseDatabase.getInstance()

    fun loadCategory(): LiveData<MutableList<CategoryModel>> {
        val listData = MutableLiveData<MutableList<CategoryModel>>()
        val ref = firebaseDatabase.getReference("Category")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
//                android.util.Log.d("DEBUG_FIREBASE", "snapshot = ${snapshot.value}")
                val list = mutableListOf<CategoryModel>()
                for (item in snapshot.children) {
                    val model = item.getValue(CategoryModel::class.java)
                    if (model != null) {
                        list.add(model)
                    }
                    listData.value = list
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Load failed: ${error.message}")
            }

        })

        return listData
    }


    fun loadBestFood(): LiveData<MutableList<FoodModel>> {
        val listData = MutableLiveData<MutableList<FoodModel>>()
        val ref = firebaseDatabase.getReference("Foods")
        val query: Query = ref.orderByChild("BestFood").equalTo(true)
        query.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<FoodModel>()
                for (item in snapshot.children) {
                    val model = item.getValue(FoodModel::class.java)
                    if (model != null) {
                        list.add(model)
                    }
                    listData.value = list
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Load best food failed: ${error.message}")
            }

        })
        return listData
    }


    fun loadFiltered(id: String): LiveData<MutableList<FoodModel>> {
        val listData = MutableLiveData<MutableList<FoodModel>>()
        val ref = firebaseDatabase.getReference("Foods")
        val query: Query = ref.orderByChild("CategoryId").equalTo(id)
        query.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<FoodModel>()
                for (item in snapshot.children) {
                    val model = item.getValue(FoodModel::class.java)
                    if (model != null) {
                        list.add(model)
                    }
                    listData.value = list
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Load best food failed: ${error.message}")
            }

        })
        return listData
    }
}