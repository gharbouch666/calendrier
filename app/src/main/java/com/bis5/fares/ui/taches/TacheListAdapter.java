package com.bis5.fares.ui.taches;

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
import com.bis5.fares.data.model.Tache;

import java.text.DateFormat;
import java.util.Date;

public class TacheListAdapter extends ListAdapter<Tache, TacheListAdapter.TacheViewHolder> {

    private OnItemClickListener listener;

    public TacheListAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Tache> DIFF_CALLBACK = new DiffUtil.ItemCallback<Tache>() {
        @Override
        public boolean areItemsTheSame(@NonNull Tache oldItem, @NonNull Tache newItem) {
            return oldItem.id == newItem.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Tache oldItem, @NonNull Tache newItem) {
            // Add other fields if necessary
            return oldItem.titre.equals(newItem.titre) &&
                    oldItem.statut.equals(newItem.statut) &&
                    oldItem.dateEcheance == newItem.dateEcheance;
        }
    };

    @NonNull
    @Override
    public TacheViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_tache, parent, false);
        return new TacheViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TacheViewHolder holder, int position) {
        Tache current = getItem(position);
        holder.bind(current);
    }

    class TacheViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageViewTaskIcon;
        private final TextView textViewTitre;
        private final TextView textViewDescription;
        private final TextView textViewDateEcheance;
        private final TextView textViewStatut;

        public TacheViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewTaskIcon = itemView.findViewById(R.id.imageViewTaskIcon);
            textViewTitre = itemView.findViewById(R.id.textViewTitre);
            textViewDescription = itemView.findViewById(R.id.textViewDescription);
            textViewDateEcheance = itemView.findViewById(R.id.textViewDateEcheance);
            textViewStatut = itemView.findViewById(R.id.textViewStatut);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(getItem(position));
                }
            });
        }

        public void bind(Tache tache) {
            textViewTitre.setText(tache.titre);
            textViewDescription.setText(tache.description);
            textViewDateEcheance.setText(DateFormat.getDateInstance().format(new Date(tache.dateEcheance)));
            textViewStatut.setText(tache.statut);

            // Set status color
            Context context = itemView.getContext();
            int colorRes;
            switch (tache.statut) {
                case "En cours":
                    colorRes = R.color.status_inprogress;
                    break;
                case "Terminée":
                    colorRes = R.color.status_done;
                    break;
                case "À faire":
                default:
                    colorRes = R.color.status_todo;
                    break;
            }
            textViewStatut.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(context, colorRes)));
            textViewStatut.setTextColor(ContextCompat.getColor(context, R.color.white));
        }
    }

    public interface OnItemClickListener {
        void onItemClick(Tache tache);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}
