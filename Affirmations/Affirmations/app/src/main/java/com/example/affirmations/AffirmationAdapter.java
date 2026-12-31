package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmations.databinding.ItemAffirmationBinding;

import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final List<String> affirmationList;

    private final int[] imageList = {
            R.drawable.affirmation_01_rose,
            R.drawable.affirmation_02_sunrise,
            R.drawable.affirmation_03_open_book,
            R.drawable.affirmation_04_heart_coffee,
            R.drawable.affirmation_05_happy_cloud,
            R.drawable.affirmation_06_tulips,
            R.drawable.affirmation_07_lights_jar,
            R.drawable.affirmation_08_butterfly,
            R.drawable.affirmation_09_blossom_tree,
            R.drawable.affirmation_10_sunlit_flowers,
            R.drawable.affirmation_11_graduation,
            R.drawable.affirmation_12_petal_heart
    };

    public AffirmationAdapter(List<String> affirmationList) {
        this.affirmationList = affirmationList;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        ItemAffirmationBinding binding =
                ItemAffirmationBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false
                );

        return new AffirmationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(
            @NonNull AffirmationViewHolder holder, int position) {

        String currentAffirmation = affirmationList.get(position);

        holder.binding.tvAffirmation.setText(currentAffirmation);

        holder.binding.imgAffirmation.setImageResource(
                imageList[position]
        );

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(
                        v.getContext(),
                        currentAffirmation,
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    @Override
    public int getItemCount() {
        return affirmationList.size();
    }

    static class AffirmationViewHolder
            extends RecyclerView.ViewHolder {

        ItemAffirmationBinding binding;

        public AffirmationViewHolder(ItemAffirmationBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}