package com.example.mydictionary;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class WordAdapter extends RecyclerView.Adapter<WordAdapter.ViewHolder>
        implements Filterable {

    Context context;

    List<Word> wordList;

    List<Word> wordListFull;

    DictionaryDBHelper dbHelper;

    public WordAdapter(Context context,
                       List<Word> wordList) {

        this.context = context;

        this.wordList = wordList;

        this.wordListFull =
                new ArrayList<>(wordList);

        dbHelper =
                new DictionaryDBHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view =
                LayoutInflater.from(context)
                        .inflate(
                                R.layout.item_word,
                                parent,
                                false
                        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Word word = wordList.get(position);

        holder.tvEnglish.setText(word.english);

        holder.tvIndonesia.setText(word.indonesia);

        // EDIT
        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            context,
                            EditWordActivity.class
                    );

            intent.putExtra("id", word.id);

            intent.putExtra(
                    "english",
                    word.english
            );

            intent.putExtra(
                    "indonesia",
                    word.indonesia
            );

            context.startActivity(intent);
        });

        // DELETE
        holder.itemView.setOnLongClickListener(v -> {

            new AlertDialog.Builder(context)
                    .setTitle("Delete")
                    .setMessage(
                            "Yakin ingin menghapus data?"
                    )

                    .setPositiveButton(
                            "Ya",
                            (dialog, which) -> {

                                dbHelper.deleteById(word.id);

                                wordList.remove(position);

                                notifyDataSetChanged();
                            })

                    .setNegativeButton(
                            "Tidak",
                            null
                    )

                    .show();

            return true;
        });
    }

    @Override
    public int getItemCount() {

        return wordList.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvEnglish;

        TextView tvIndonesia;

        public ViewHolder(
                @NonNull View itemView) {

            super(itemView);

            tvEnglish =
                    itemView.findViewById(
                            R.id.tvEnglish
                    );

            tvIndonesia =
                    itemView.findViewById(
                            R.id.tvIndonesia
                    );
        }
    }

    // SEARCH FEATURE
    @Override
    public Filter getFilter() {

        return filter;
    }

    Filter filter = new Filter() {

        @Override
        protected FilterResults performFiltering(
                CharSequence constraint) {

            List<Word> filteredList =
                    new ArrayList<>();

            if (constraint == null
                    || constraint.length() == 0) {

                filteredList.addAll(wordListFull);

            } else {

                String filterPattern =
                        constraint.toString()
                                .toLowerCase()
                                .trim();

                for (Word item : wordListFull) {

                    if (item.english
                            .toLowerCase()
                            .contains(filterPattern)

                            ||

                            item.indonesia
                                    .toLowerCase()
                                    .contains(filterPattern)) {

                        filteredList.add(item);
                    }
                }
            }

            FilterResults results =
                    new FilterResults();

            results.values = filteredList;

            return results;
        }

        @Override
        protected void publishResults(
                CharSequence constraint,
                FilterResults results) {

            wordList.clear();

            wordList.addAll(
                    (List<Word>) results.values
            );

            notifyDataSetChanged();
        }
    };
}