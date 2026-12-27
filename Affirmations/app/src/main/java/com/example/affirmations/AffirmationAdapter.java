package com.example.affirmations;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmations.databinding.AffirmationItemBinding;

import java.util.ArrayList;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {
    private Context context;
    private final ArrayList<Affirmation> AffirmationList;

    public AffirmationAdapter(Context context, ArrayList<Affirmation> list) {
        this.context = context;
        AffirmationList = list;
    }

    public  static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        public AffirmationItemBinding affirmationbinding;
        public AffirmationViewHolder(AffirmationItemBinding affirmationbinding) {
            super(affirmationbinding.getRoot());
            this.affirmationbinding = affirmationbinding;
        }
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        AffirmationItemBinding binding = AffirmationItemBinding.inflate(LayoutInflater.from(context), parent, false);
        return new AffirmationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Affirmation current = AffirmationList.get(position);
        holder.affirmationbinding.imageAffirmation.setImageResource(current.getImageId());
        holder.affirmationbinding.textAffirmation.setText(current.getTextId());
    }

    @Override
    public int getItemCount() {
        return AffirmationList.size();
    }
}
