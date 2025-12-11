package com.bis5.fares.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bis5.fares.R;

import java.util.List;

public class DashboardAdapter extends RecyclerView.Adapter<DashboardAdapter.DashboardViewHolder> {

    private List<DashboardItem> items;

    public DashboardAdapter(List<DashboardItem> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public DashboardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_dashboard_card, parent, false);
        return new DashboardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DashboardViewHolder holder, int position) {
        DashboardItem current = items.get(position);
        holder.bind(current);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class DashboardViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageViewIcon;
        private final TextView textViewLabel;
        private final TextView textViewValue;

        public DashboardViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewIcon = itemView.findViewById(R.id.imageViewIcon);
            textViewLabel = itemView.findViewById(R.id.textViewLabel);
            textViewValue = itemView.findViewById(R.id.textViewValue);
        }

        public void bind(DashboardItem item) {
            imageViewIcon.setImageResource(item.getIconResId());
            textViewLabel.setText(item.getLabel());
            textViewValue.setText(item.getValue());
        }
    }
}
