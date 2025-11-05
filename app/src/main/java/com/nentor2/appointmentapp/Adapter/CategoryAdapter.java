package com.nentor2.appointmentapp.Adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nentor2.appointmentapp.Domain.CategoryModel;
import com.nentor2.appointmentapp.R;
import com.nentor2.appointmentapp.databinding.ViewholderCategoryBinding;
import com.bumptech.glide.Glide;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.Viewholder> {

    private List<CategoryModel> items;

    public CategoryAdapter(List<CategoryModel> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public Viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ViewholderCategoryBinding binding = ViewholderCategoryBinding.inflate(
                LayoutInflater.from(parent.getContext()),parent, false);
        return new Viewholder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull Viewholder holder, int position) {


        CategoryModel item = items.get(position);

        holder.binding.titleCat.setText(item.getName());

         if (item.getPicture().startsWith("http")) {
            Glide.with(holder.itemView.getContext())
                    .load(item.getPicture())
                    .into(holder.binding.picCat);
        } else {
            int drawableId = holder.itemView.getContext().getResources().getIdentifier(
                    item.getPicture(), "drawable", holder.itemView.getContext().getPackageName()
            );
            Glide.with(holder.itemView.getContext())
                    .load(item.getPicture())
                    .into(holder.binding.picCat);
        }

        // Background Color Cycler
        int[] backgrounds = {
                R.drawable.orange_rec_bg,
                R.drawable.purple_rec_bg,
                R.drawable.blue_rec_bg,
                R.drawable.blue_btn_bg
        };
         int backgroundsRes=backgrounds[position%4];

        holder.binding.getRoot().setBackgroundResource(backgroundsRes);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class Viewholder extends RecyclerView.ViewHolder {
        ViewholderCategoryBinding binding;

        public Viewholder(ViewholderCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
