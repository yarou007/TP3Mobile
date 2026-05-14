package com.example.recyclerviewapp;

import android.app.AlertDialog;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    private final List<Pair<String, String>> characters = Arrays.asList(
        Pair.create("Lyra Belacqua",
            "Brave, curious, and crafty, she has been prophesied by the witches to help the balance of life."),
        Pair.create("Pantalaimon",
            "Lyra's daemon, nicknamed Pan."),
        Pair.create("Roger Parslow",
            "Lyra's best friend from Jordan College."),
        Pair.create("Lord Asriel",
            "Lyra's uncle — a powerful and imperious scholar."),
        Pair.create("Marisa Coulter",
            "Intelligent and beautiful, but extremely ruthless and callous."),
        Pair.create("Iorek Byrnison",
            "Armoured bear, rightful king of the panserbjørne. Reduced to a slave of the human village Trollesund."),
        Pair.create("Serafina Pekkala",
            "Witch who closely follows Lyra on her travels."),
        Pair.create("Lee Scoresby",
            "Texan aeronaut who transports Lyra in his balloon. Good friend with Iorek Byrnison."),
        Pair.create("Ma Costa",
            "Gyptian woman whose son, Billy Costa, is abducted by the \"Gobblers\"."),
        Pair.create("John Faa",
            "The King of all gyptian people.")
    );

    @Override
    public int getItemCount() {
        return characters.size();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.list_cell, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Pair<String, String> pair = characters.get(position);
        holder.display(pair);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        private final TextView name;
        private final TextView description;
        private Pair<String, String> currentPair;

        public MyViewHolder(final View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            description = itemView.findViewById(R.id.description);

            itemView.setOnClickListener(view -> new AlertDialog.Builder(itemView.getContext())
                .setTitle(currentPair.first)
                .setMessage(currentPair.second)
                .setPositiveButton("OK", null)
                .show());
        }

        public void display(Pair<String, String> pair) {
            currentPair = pair;
            name.setText(pair.first);
            description.setText(pair.second);
        }
    }
}
