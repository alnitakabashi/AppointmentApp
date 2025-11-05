package com.nentor2.appointmentapp.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.nentor2.appointmentapp.Domain.CategoryModel;
import com.nentor2.appointmentapp.Domain.DoctorsModel;
import com.nentor2.appointmentapp.Repository.MainRepository;

import java.util.List;

public class MainViewModel extends ViewModel {

    private final MainRepository repository;

    public MainViewModel() {

        this.repository =new MainRepository();
    }
    public LiveData<List<CategoryModel>> loadCategory(){return repository.loadCategrory();

    }
    public LiveData<List<DoctorsModel>> loadDoctors(){
        return repository.loadDoctor();
    }
}

