package com.nentor2.appointmentapp.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestOptions;
import com.nentor2.appointmentapp.Activity.DetailActivity;
import com.nentor2.appointmentapp.Domain.DoctorsModel;
import com.nentor2.appointmentapp.databinding.ViewholderTopDoctorBinding;

import java.util.List;



public class TopDoctorsAdapter extends RecyclerView.Adapter<TopDoctorsAdapter.Viewholder> {
    private final List<DoctorsModel> items;
    private Context context;

    public TopDoctorsAdapter(List<DoctorsModel> items) {
        this.items = items;
    }


    @NonNull
    @Override
    public TopDoctorsAdapter.Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context=parent.getContext();
        ViewholderTopDoctorBinding binding=ViewholderTopDoctorBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
        );
        return new Viewholder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TopDoctorsAdapter.Viewholder holder, int position) {
        DoctorsModel doctorsModel=items.get(position);
        holder.binding.nametxt.setText(doctorsModel.getName());
        holder.binding.specialtxt.setText(doctorsModel.getSpecial());
        holder.binding.ratingtxt.setText(doctorsModel.getRating()+" ");
        holder.binding.patientstxt.setText(doctorsModel.getPatines()+"Years");


        Glide.with(holder.itemView.getContext()) // Ka një pikë pas 'context', jo pas 'Glide.with()'
                .load(doctorsModel.getPicture())
                .apply(new RequestOptions().transform(new CenterCrop()))
                .into(holder.binding.img);




        holder.binding.getRoot().setOnClickListener(view -> {
            Intent intent=new Intent(context, DetailActivity.class);
            intent.putExtra("object",doctorsModel);
            context.startActivity(intent);
        });





    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class Viewholder extends RecyclerView.ViewHolder {
        private final ViewholderTopDoctorBinding binding;

        public Viewholder(ViewholderTopDoctorBinding binding) {
            super(binding.getRoot());
            this.binding=binding;
        }
    }
}
