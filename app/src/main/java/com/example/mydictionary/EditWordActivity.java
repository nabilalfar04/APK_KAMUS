package com.example.mydictionary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditWordActivity extends AppCompatActivity {

    EditText etEnglish, etIndonesia;

    Button btnUpdate;

    DictionaryDBHelper dbHelper;

    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_edit_word);

        etEnglish =
                findViewById(R.id.etEnglish);

        etIndonesia =
                findViewById(R.id.etIndonesia);

        btnUpdate =
                findViewById(R.id.btnUpdate);

        dbHelper =
                new DictionaryDBHelper(this);

        id =
                getIntent().getIntExtra("id", 0);

        String english =
                getIntent().getStringExtra("english");

        String indonesia =
                getIntent().getStringExtra("indonesia");

        etEnglish.setText(english);

        etIndonesia.setText(indonesia);

        btnUpdate.setOnClickListener(v -> {

            String newEnglish =
                    etEnglish.getText().toString();

            String newIndonesia =
                    etIndonesia.getText().toString();

            int result =
                    dbHelper.updateWord(
                            id,
                            newEnglish,
                            newIndonesia
                    );

            if (result > 0) {

                Toast.makeText(
                        this,
                        "Update berhasil",
                        Toast.LENGTH_SHORT
                ).show();

                finish();
            }
        });
    }
}