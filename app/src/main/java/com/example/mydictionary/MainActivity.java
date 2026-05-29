package com.example.mydictionary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEnglish, etIndonesia;

    TextView tvMessage;

    Button btnViewAll;

    DictionaryDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        etEnglish =
                findViewById(R.id.etEnglish);

        etIndonesia =
                findViewById(R.id.etIndonesia);

        tvMessage =
                findViewById(R.id.tvMessage);

        btnViewAll =
                findViewById(R.id.btnViewAll);

        dbHelper =
                new DictionaryDBHelper(this);

        // BUTTON VIEW ALL
        btnViewAll.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            WordListActivity.class
                    );

            startActivity(intent);
        });
    }

    // TRANSLATE
    public void translate(View view) {

        String english =
                etEnglish.getText()
                        .toString()
                        .trim();

        if (english.isEmpty()) {

            tvMessage.setVisibility(View.VISIBLE);

            tvMessage.setText(
                    "English word cannot be empty"
            );

            return;
        }

        tvMessage.setVisibility(View.GONE);

        String indonesia =
                dbHelper.queryTranslation(english);

        if (indonesia != null) {

            etIndonesia.setText(indonesia);

        } else {

            etIndonesia.setText("");

            Toast.makeText(
                    this,
                    "Word not found",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    // ADD DATA
    public void addData(View view) {

        Intent intent =
                new Intent(
                        MainActivity.this,
                        AddDataActivity.class
                );

        startActivity(intent);
    }
}