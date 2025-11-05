package com.nentor2.appointmentapp.Repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.MutableData;
import com.google.firebase.database.ValueEventListener;
import com.nentor2.appointmentapp.Domain.CategoryModel;
import com.nentor2.appointmentapp.Domain.DoctorsModel;

import java.util.ArrayList;
import java.util.List;

public class MainRepository {
    private final FirebaseDatabase firebaseDatabase=FirebaseDatabase.getInstance();

    public LiveData<List<CategoryModel>> loadCategrory() {
        final MutableLiveData<List<CategoryModel>> listData = new MutableLiveData<>();

        DatabaseReference ref=firebaseDatabase.getReference("Category");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<CategoryModel> lists= new ArrayList<>();
                for(DataSnapshot childSnapShot:snapshot.getChildren()){
                    CategoryModel item=childSnapShot.getValue(CategoryModel.class);
                    if(item!=null){
                        lists.add(item);

                    }
                }
                listData.setValue(lists);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        return listData;
    }
    public  LiveData<List<DoctorsModel>> loadDoctor(){
        final MutableLiveData<List<DoctorsModel>> liveData=new MutableLiveData<>();
        DatabaseReference ref= firebaseDatabase.getReference("Doctors");


        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<DoctorsModel> lists=new ArrayList<>();
                for(DataSnapshot childSnapshot:snapshot.getChildren()){
                    DoctorsModel item=childSnapshot.getValue(DoctorsModel.class);
                    if(item!=null){
                        lists.add(item);
                    }
                }
                liveData.setValue(lists);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        return liveData;
    }
}
