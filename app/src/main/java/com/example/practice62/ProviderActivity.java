package com.example.practice62;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProviderActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor;
    private TextView tvBooks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider);

        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        tvBooks = findViewById(R.id.tvBooks);

        Button btnAddBook = findViewById(R.id.btnAddBook);
        Button btnReadBooks = findViewById(R.id.btnReadBooks);

        // Добавление книги через ContentResolver
        btnAddBook.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String author = etAuthor.getText().toString();
            if (title.isEmpty()) {
                Toast.makeText(this, "Введите название книги", Toast.LENGTH_SHORT).show();
                return;
            }
            ContentValues values = new ContentValues();
            values.put(BookDbHelper.COLUMN_TITLE, title);
            values.put(BookDbHelper.COLUMN_AUTHOR, author);

            ContentResolver resolver = getContentResolver();
            resolver.insert(BookProvider.CONTENT_URI, values);
            Toast.makeText(this, "Книга добавлена", Toast.LENGTH_SHORT).show();
        });

        // Чтение данных через провайдер (так же делает и другое приложение)
        btnReadBooks.setOnClickListener(v -> {
            Uri contentUri = Uri.parse("content://com.example.practice62.provider/books");
            ContentResolver resolver = getContentResolver();
            Cursor cursor = resolver.query(contentUri,
                    new String[]{"_id", "title", "author"}, null, null, "title ASC");

            StringBuilder sb = new StringBuilder();
            if (cursor != null) {
                try {
                    int idCol = cursor.getColumnIndex("_id");
                    int titleCol = cursor.getColumnIndex("title");
                    int authorCol = cursor.getColumnIndex("author");
                    while (cursor.moveToNext()) {
                        int id = cursor.getInt(idCol);
                        String title = cursor.getString(titleCol);
                        String author = cursor.getString(authorCol);
                        sb.append(id).append(". ").append(title)
                                .append(" — ").append(author).append('\n');
                    }
                } finally {
                    cursor.close();
                }
            }
            if (sb.length() == 0) {
                sb.append("Книг пока нет");
            }
            tvBooks.setText(sb.toString());
        });
    }
}
