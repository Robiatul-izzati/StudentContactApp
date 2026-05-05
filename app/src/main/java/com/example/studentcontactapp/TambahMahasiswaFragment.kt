package com.example.studentcontactapp

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.studentcontactapp.database.AppDatabase
import com.example.studentcontactapp.database.entity.StudentEntity
import com.example.studentcontactapp.databinding.FragmentTambahMahasiswaBinding
import com.example.studentcontactapp.utils.Mahasiswa
import kotlinx.coroutines.launch

class TambahMahasiswaFragment : Fragment() {

    private var _binding: FragmentTambahMahasiswaBinding? = null
    private val binding get() = _binding!!

    private var mahasiswaId: Int? = null

    private lateinit var db: AppDatabase

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTambahMahasiswaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        db = AppDatabase.getDatabase(requireContext())

        val listProdi = arrayOf("Informatika", "Sistem Informasi", "Teknik Komputer")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, listProdi)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerProdi.adapter = adapter

        val dataMhs = arguments?.getParcelable<Mahasiswa>("EXTRA_MAHASISWA")
        if (dataMhs != null) {
            mahasiswaId = dataMhs.id
            binding.etNama.setText(dataMhs.nama)
            binding.etNim.setText(dataMhs.nim)
            binding.etEmail.setText(dataMhs.email)
            binding.etSemester.setText(dataMhs.semester)
            binding.spinnerProdi.setSelection(adapter.getPosition(dataMhs.prodi))
            binding.btnSimpan.text = "Update Data"
        }

        binding.btnSimpan.setOnClickListener {
            if (validasi()) {

                val nama = binding.etNama.text.toString()
                val nim = binding.etNim.text.toString()
                val email = binding.etEmail.text.toString()
                val semester = binding.etSemester.text.toString()
                val prodi = binding.spinnerProdi.selectedItem.toString()

                lifecycleScope.launch {

                    if (mahasiswaId == null) {
                        val student = StudentEntity(
                            name = nama,
                            nim = nim,
                            email = email,
                            semester = semester,
                            prodi = prodi
                        )

                        db.studentDao().insert(student)

                        Toast.makeText(context, "$nama berhasil ditambah", Toast.LENGTH_SHORT).show()

                    } else {
                        val student = StudentEntity(
                            id = mahasiswaId!!,
                            name = nama,
                            nim = nim,
                            email = email,
                            semester = semester,
                            prodi = prodi
                        )

                        db.studentDao().update(student)

                        Toast.makeText(context, "$nama berhasil diupdate", Toast.LENGTH_SHORT).show()
                    }

                    parentFragmentManager.popBackStack()
                }
            }
        }
    }

    private fun validasi(): Boolean {
        var status = true

        if (binding.etNama.text.isNullOrBlank()) {
            binding.tilNama.error = "Isi Nama"
            status = false
        } else {
            binding.tilNama.error = null
        }

        if (binding.etNim.text.isNullOrBlank()) {
            binding.tilNim.error = "Isi NIM"
            status = false
        } else {
            binding.tilNim.error = null
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(binding.etEmail.text.toString()).matches()) {
            binding.tilEmail.error = "Email tidak valid"
            status = false
        } else {
            binding.tilEmail.error = null
        }

        if (binding.etSemester.text.isNullOrBlank()) {
            binding.tilSemester.error = "Isi Semester"
            status = false
        } else {
            binding.tilSemester.error = null
        }

        return status
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}