package com.nentor2.appointmentapp.Activity;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.nentor2.appointmentapp.Adapter.CategoryAdapter;
import com.nentor2.appointmentapp.Adapter.TopDoctorsAdapter;
import com.nentor2.appointmentapp.ViewModel.MainViewModel;
import com.nentor2.appointmentapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());

        // Initialize ViewModel using ViewModelProvider
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        setContentView(binding.getRoot());

        // Initialize categories and doctors
        initCategory();
        initTopDoctors();
    }

    private void initTopDoctors() {
        binding.progressBarDoctor.setVisibility(View.VISIBLE);

        // Observe the doctors data from the ViewModel
        viewModel.loadDoctors().observe(this, doctorsModels -> {
            if (doctorsModels != null) {
                binding.doctorView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
                binding.doctorView.setAdapter(new TopDoctorsAdapter(doctorsModels));
            }
            binding.progressBarDoctor.setVisibility(View.GONE);
        });
    }

    private void initCategory() {
        binding.progressBarCat.setVisibility(View.VISIBLE);

        // Observe the category data from the ViewModel
        viewModel.loadCategory().observe(this, categoryModels -> {
            if (categoryModels != null) {
                binding.CatView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
                binding.CatView.setAdapter(new CategoryAdapter(categoryModels));
            }
            binding.progressBarCat.setVisibility(View.GONE);
        });
    }
}
