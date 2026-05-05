package com.example.studentcontactapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.studentcontactapp.database.AppDatabase
import com.example.studentcontactapp.database.entity.StudentEntity
import com.example.studentcontactapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var db: AppDatabase
    private lateinit var adapter: StudentAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentHomeBinding.bind(view)

        db = AppDatabase.getDatabase(requireContext())

        adapter = StudentAdapter()

        binding.rvMahasiswa.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMahasiswa.adapter = adapter

        lifecycleScope.launch {
            val list = db.studentDao().getAllOnce()
            if (list.isEmpty()) {
                db.studentDao().insert(
                    StudentEntity(
                        name = "Robiatul",
                        nim = "f1d02310023",
                        email = "robiatul@gmail.com",
                        semester = "6",
                        prodi = "Informatika"
                    )
                )
            }
        }

        db.studentDao().getAll().observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
        }
    }
}