package com.bis5.fares.ui.conges;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bis5.fares.R;
import com.bis5.fares.data.model.Conge;

import java.text.DateFormat;
import java.util.Date;

public class CongeListAdapter extends ListAdapter<Conge, CongeListAdapter.CongeViewHolder> {

    private OnItemClickListener listener;

    public CongeListAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Conge> DIFF_CALLBACK = new DiffUtil.ItemCallback<Conge>() {
        @Override
        public boolean areItemsTheSame(@NonNull Conge oldItem, @NonNull Conge newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Conge oldItem, @NonNull Conge newItem) {
            return oldItem.utilisateurId == newItem.utilisateurId &&
                    oldItem.dateDebut == newItem.dateDebut &&
                    oldItem.dateFin == newItem.dateFin &&
                    oldItem.statut.equals(newItem.statut);
        }
    };

    @NonNull
    @Override
    public CongeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_conge, parent, false);
        return new CongeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CongeViewHolder holder, int position) {
        Conge current = getItem(position);
        holder.bind(current);
    }

    class CongeViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageViewCongeIcon;
        private final TextView textViewUtilisateur;
        private final TextView textViewDates;
        private final TextView textViewStatut;

        public CongeViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewCongeIcon = itemView.findViewById(R.id.imageViewCongeIcon);
            textViewUtilisateur = itemView.findViewById(R.id.textViewUtilisateur);
            textViewDates = itemView.findViewById(R.id.textViewDates);
            textViewStatut = itemView.findViewById(R.id.textViewStatut);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(getItem(position));
                }
            });
        }

        public void bind(Conge conge) {
            // In a real app, you'd fetch the user's name from the ID.
            textViewUtilisateur.setText("User ID: " + conge.utilisateurId);
            String dates = DateFormat.getDateInstance().format(new Date(conge.dateDebut)) +
                    " - " + DateFormat.getDateInstance().format(new Date(conge.dateFin));
            textViewDates.setText(dates);
            textViewStatut.setText(conge.statut);

            // Set status color
            Context context = itemView.getContext();
            int colorRes;
            switch (conge.statut) {
                case "Approuvé":
                    colorRes = R.color.status_done;
                    break;
                case "Refusé":
                    colorRes = R.color.status_late;
                    break;
                case "En attente":
                default:
                    colorRes = R.color.status_todo;
                    break;
            }
            textViewStatut.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(context, colorRes)));
        }
    }

    public interface OnItemClickListener {
        void onItemClick(Conge conge);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}
