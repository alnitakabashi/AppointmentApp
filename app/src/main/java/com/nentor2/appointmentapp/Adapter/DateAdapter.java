package com.nentor2.appointmentapp.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.nentor2.appointmentapp.R;
import com.nentor2.appointmentapp.databinding.ViewholderDateBinding;

import java.util.List;

public class DateAdapter extends RecyclerView.Adapter<DateAdapter.TimeViewholder> {
    private final List<String> timeSlots;
    private int selectedPosition = -1;
    private int lastSelectedPosition = -1;

    public DateAdapter(List<String> timeSlots) {
        this.timeSlots = timeSlots;
    }

    @NonNull
    @Override
    public DateAdapter.TimeViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ViewholderDateBinding binding = ViewholderDateBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new TimeViewholder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DateAdapter.TimeViewholder holder, int position) {
        holder.bind(timeSlots.get(position), position, DateAdapter.this);
    }

    @Override
    public int getItemCount() {
        return timeSlots.size();
    }

    public class TimeViewholder extends RecyclerView.ViewHolder {
        private final ViewholderDateBinding binding;

        public TimeViewholder(ViewholderDateBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(String date, int position, DateAdapter adapter) {
            // Shpërndajmë datën
            String[] dateParts = date.split("/");
            if (dateParts.length == 3) {
                binding.daytxt.setText(dateParts[0]);
                binding.datemonthtxt.setText(dateParts[1] + " " + dateParts[2]);

                // Përshtatni ngjyrat dhe backgroundin në varësi të pozicionit të zgjedhur
                if (adapter.selectedPosition == position) {
                    binding.mainlayout.setBackgroundResource(R.drawable.blue_btn_bg);
                    binding.daytxt.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.white));
                    binding.datemonthtxt.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.white));
                } else {
                    binding.mainlayout.setBackgroundResource(R.drawable.light_grey_bg);
                    binding.daytxt.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.black));
                    binding.datemonthtxt.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.black));
                }

                // Ndrysho pozicionin e zgjedhur kur klikoni
                binding.getRoot().setOnClickListener(view -> {
                    // Ruaj pozitat aktuale dhe bëj update në RecyclerView
                    adapter.lastSelectedPosition = adapter.selectedPosition;
                    adapter.selectedPosition = position;
                    adapter.notifyItemChanged(adapter.lastSelectedPosition); // Përdor notifyItemChanged për pozitat e vjetra
                    adapter.notifyItemChanged(adapter.selectedPosition); // Përdor notifyItemChanged për pozitat e reja
                });
            }
        }
    }
}
