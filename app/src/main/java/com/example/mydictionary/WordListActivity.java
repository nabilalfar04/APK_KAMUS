package com.example.mydictionary;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class WordListActivity extends AppCompatActivity {

    RecyclerView recyclerWords;

    EditText etSearch;

    WordAdapter adapter;

    DictionaryDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_word_list);

        recyclerWords =
                findViewById(R.id.recyclerWords);

        etSearch =
                findViewById(R.id.etSearch);

        dbHelper =
                new DictionaryDBHelper(this);

        recyclerWords.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadData();

        // SEARCH FEATURE
        etSearch.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after) {

                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count) {

                        adapter.getFilter().filter(s);
                    }

                    @Override
                    public void afterTextChanged(
                            Editable s) {

                    }
                }
        );
    }

    private void loadData() {

        List<Word> wordList =
                dbHelper.listAll();

        adapter =
                new WordAdapter(
                        this,
                        wordList
                );

        recyclerWords.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadData();
    }
}