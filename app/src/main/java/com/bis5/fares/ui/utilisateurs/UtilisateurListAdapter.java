package com.bis5.fares.ui.utilisateurs;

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
import com.bis5.fares.data.model.Utilisateur;

public class UtilisateurListAdapter extends ListAdapter<Utilisateur, UtilisateurListAdapter.UtilisateurViewHolder> {

    private OnItemClickListener listener;

    public UtilisateurListAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Utilisateur> DIFF_CALLBACK = new DiffUtil.ItemCallback<Utilisateur>() {
        @Override
        public boolean areItemsTheSame(@NonNull Utilisateur oldItem, @NonNull Utilisateur newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Utilisateur oldItem, @NonNull Utilisateur newItem) {
            return oldItem.nomComplet.equals(newItem.nomComplet) &&
                    oldItem.email.equals(newItem.email) &&
                    oldItem.role.equals(newItem.role);
        }
    };

    @NonNull
    @Override
    public UtilisateurViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_utilisateur, parent, false);
        return new UtilisateurViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UtilisateurViewHolder holder, int position) {
        Utilisateur current = getItem(position);
        holder.bind(current);
    }

    class UtilisateurViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageViewUserIcon;
        private final TextView textViewNom;
        private final TextView textViewRole;

        public UtilisateurViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewUserIcon = itemView.findViewById(R.id.imageViewUserIcon);
            textViewNom = itemView.findViewById(R.id.textViewNom);
            textViewRole = itemView.findViewById(R.id.textViewRole);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(getItem(position));
                }
            });
        }

        public void bind(Utilisateur utilisateur) {
            textViewNom.setText(utilisateur.nomComplet);
            textViewRole.setText(utilisateur.role);
            // You could set different icons based on role here
            imageViewUserIcon.setImageResource(android.R.drawable.ic_menu_myplaces);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(Utilisateur utilisateur);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}
