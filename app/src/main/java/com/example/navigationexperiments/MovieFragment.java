package com.example.navigationexperiments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.recyclerview.widget.GridLayoutManager;

public class MovieFragment extends Fragment {

    private RecyclerView seznam;
    private static final String KLJUC = "kategorija";

    String[] akcijski = {
            "Top Gun: Maverick",
            "John Wick",
            "Mission: Impossible",
            "Gladiator",
            "The Dark Knight"
    };

    String[] komedije = {
            "Home Alone",
            "The Mask",
            "Mr. Bean's Holiday",
            "Dumb and Dumber",
            "Groundhog Day"
    };

    String[] sciFi = {
            "Interstellar",
            "The Matrix",
            "Inception",
            "Avatar",
            "Dune"
    };

    public static MovieFragment newInstance(String kategorija) {
        MovieFragment fragment = new MovieFragment();

        Bundle podatki = new Bundle();
        podatki.putString(KLJUC, kategorija);
        fragment.setArguments(podatki);

        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_movie, container, false);

        TextView besedilo = view.findViewById(R.id.txtKategorija);
        seznam = view.findViewById(R.id.seznamFilmov);

        String kategorija = getArguments().getString(KLJUC);

        besedilo.setText(kategorija);

        String[] izbraniFilmi;

        if (kategorija.equals("Akcijski filmi")) {
            izbraniFilmi = akcijski;
        } else if (kategorija.equals("Komedije")) {
            izbraniFilmi = komedije;
        } else {
            izbraniFilmi = sciFi;
        }

        if (MainActivity.mrezniPrikaz) {
            seznam.setLayoutManager(new GridLayoutManager(getContext(), 2));
        } else {
            seznam.setLayoutManager(new LinearLayoutManager(getContext()));
        }

        seznam.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {

            @NonNull
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(
                    @NonNull ViewGroup parent, int viewType) {

                View vrstica = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_movie, parent, false);

                return new RecyclerView.ViewHolder(vrstica) {};
            }

            @Override
            public void onBindViewHolder(
                    @NonNull RecyclerView.ViewHolder holder, int position) {

                TextView naslov = holder.itemView.findViewById(R.id.naslovFilma);
                TextView opis = holder.itemView.findViewById(R.id.opisFilma);

                naslov.setText(izbraniFilmi[position]);
                opis.setText("Film iz kategorije " + kategorija);
            }

            @Override
            public int getItemCount() {
                return izbraniFilmi.length;
            }
        });

        return view;
    }

    public void spremeniPrikaz(boolean mreza) {
        if (seznam != null) {
            if (mreza) {
                seznam.setLayoutManager(new GridLayoutManager(getContext(), 2));
            } else {
                seznam.setLayoutManager(new LinearLayoutManager(getContext()));
            }
        }
    }

}
