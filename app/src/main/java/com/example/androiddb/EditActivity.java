package com.example.androiddb;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        int mangaId = getIntent().getIntExtra("manga_id", -1);
        String mangaName = getIntent().getStringExtra("manga_name");
        String mangaAuthor = getIntent().getStringExtra("manga_author");

        EditText editMangaName = findViewById(R.id.edit_manga_name);
        EditText editMangaAuthor = findViewById(R.id.edit_manga_author);
        Button saveButton = findViewById(R.id.save_button);

        editMangaName.setText(mangaName);
        editMangaAuthor.setText(mangaAuthor);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {                String updatedMangaName = editMangaName.getText().toString();
                String updatedMangaAuthor = editMangaAuthor.getText().toString();

                DataBaseHelper dbHelper = new DataBaseHelper(EditActivity.this);
                Manga updatedManga = new Manga(mangaId, updatedMangaName, updatedMangaAuthor);
                dbHelper.updateManga(updatedManga);

                Intent intent = new Intent(EditActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
