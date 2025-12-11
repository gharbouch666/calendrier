package com.bis5.fares.ui.groupes;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Groupe;

public class GroupeListAdapter extends ListAdapter<Groupe, GroupeListAdapter.GroupeViewHolder> {

    private OnItemClickListener listener;

    public GroupeListAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Groupe> DIFF_CALLBACK = new DiffUtil.ItemCallback<Groupe>() {
        @Override
        public boolean areItemsTheSame(@NonNull Groupe oldItem, @NonNull Groupe newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Groupe oldItem, @NonNull Groupe newItem) {
            return oldItem.nom.equals(newItem.nom);
        }
    };

    @NonNull
    @Override
    public GroupeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_groupe, parent, false);
        return new GroupeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GroupeViewHolder holder, int position) {
        Groupe current = getItem(position);
        holder.bind(current);
    }

    class GroupeViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageViewGroupeIcon;
        private final TextView textViewGroupeNom;

        public GroupeViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewGroupeIcon = itemView.findViewById(R.id.imageViewGroupeIcon);
            textViewGroupeNom = itemView.findViewById(R.id.textViewGroupeNom);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(getItem(position));
                }
            });
        }

        public void bind(Groupe groupe) {
            textViewGroupeNom.setText(groupe.nom);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(Groupe groupe);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}
