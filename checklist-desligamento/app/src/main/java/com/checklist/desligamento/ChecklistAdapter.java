package com.checklist.desligamento;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChecklistAdapter extends RecyclerView.Adapter<ChecklistAdapter.ViewHolder> {
    
    private List<ChecklistItem> items;
    private OnItemCheckedChangeListener listener;
    
    public interface OnItemCheckedChangeListener {
        void onItemCheckedChanged(ChecklistItem item, boolean isChecked);
    }
    
    public ChecklistAdapter(List<ChecklistItem> items, OnItemCheckedChangeListener listener) {
        this.items = items;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_checklist, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ChecklistItem item = items.get(position);
        holder.bind(item);
    }
    
    @Override
    public int getItemCount() {
        return items.size();
    }
    
    class ViewHolder extends RecyclerView.ViewHolder {
        private CheckBox checkBox;
        private TextView titleTextView;
        private TextView descriptionTextView;
        private TextView systemBadge;
        
        ViewHolder(View itemView) {
            super(itemView);
            checkBox = itemView.findViewById(R.id.checkBox);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            descriptionTextView = itemView.findViewById(R.id.descriptionTextView);
            systemBadge = itemView.findViewById(R.id.systemBadge);
        }
        
        void bind(ChecklistItem item) {
            titleTextView.setText(item.getTitle());
            descriptionTextView.setText(item.getDescription());
            
            // Define cor do badge baseado no sistema
            if (item.getSystem().equals("eSocial")) {
                systemBadge.setBackgroundColor(0xFF2196F3); // Azul
            } else if (item.getSystem().equals("FGTS Digital")) {
                systemBadge.setBackgroundColor(0xFFFF9800); // Laranja
            } else if (item.getSystem().equals("Empregador Web")) {
                systemBadge.setBackgroundColor(0xFF4CAF50); // Verde
            }
            systemBadge.setText(item.getSystem());
            
            checkBox.setChecked(item.isCompleted());
            checkBox.setOnCheckedChangeListener(null); // Remove listener antigo
            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (listener != null) {
                    listener.onItemCheckedChanged(item, isChecked);
                }
            });
            
            // Destaca item completado
            if (item.isCompleted()) {
                itemView.setAlpha(0.5f);
            } else {
                itemView.setAlpha(1.0f);
            }
        }
    }
}
