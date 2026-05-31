package com.example.practice62;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class JsonActivity extends AppCompatActivity {

    private static final String FILE_NAME = "user.json";

    private EditText etName, etAge, etEmail;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_json);

        etName = findViewById(R.id.etJsonName);
        etAge = findViewById(R.id.etJsonAge);
        etEmail = findViewById(R.id.etJsonEmail);
        tvResult = findViewById(R.id.tvJsonResult);

        Button btnToJson = findViewById(R.id.btnToJson);
        Button btnFromJson = findViewById(R.id.btnFromJson);

        // Преобразование данных в JSON и сохранение в файл
        btnToJson.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String ageStr = etAge.getText().toString();
            String email = etEmail.getText().toString();
            if (name.isEmpty() || ageStr.isEmpty()) {
                Toast.makeText(this, "Заполните имя и возраст", Toast.LENGTH_SHORT).show();
                return;
            }
            User user = new User(name, Integer.parseInt(ageStr), email);

            Gson gson = new Gson();
            String json = gson.toJson(user);

            try (FileOutputStream fos = openFileOutput(FILE_NAME, Context.MODE_PRIVATE)) {
                fos.write(json.getBytes());
                tvResult.setText("Сохранено в JSON:\n" + json);
                Toast.makeText(this, "Сохранено в файл", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Ошибка записи", Toast.LENGTH_SHORT).show();
            }
        });

        // Чтение JSON из файла и преобразование в поля объекта
        btnFromJson.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder();
            try (FileInputStream fis = openFileInput(FILE_NAME)) {
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(fis, StandardCharsets.UTF_8));
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Сначала сохраните данные в JSON", Toast.LENGTH_SHORT).show();
                return;
            }

            Gson gson = new Gson();
            User user = gson.fromJson(sb.toString(), User.class);

            String result = "Данные из JSON:\n" +
                    "Имя: " + user.name + "\n" +
                    "Возраст: " + user.age + "\n" +
                    "Email: " + user.email;
            tvResult.setText(result);
        });
    }
}
