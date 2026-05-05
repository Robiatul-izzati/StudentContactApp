package com.example.studentcontactapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.studentcontactapp.database.entity.StudentEntity
import com.example.studentcontactapp.databinding.ItemMahasiswaBinding

class StudentAdapter : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    private var list = listOf<StudentEntity>()

    fun submitList(data: List<StudentEntity>) {
        list = data
        notifyDataSetChanged()
    }

    class ViewHolder(val binding: ItemMahasiswaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMahasiswaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = list[position]

        holder.binding.tvNama.text = data.name
        holder.binding.tvNim.text = data.nim
        holder.binding.tvEmail.text = data.email
    }
}