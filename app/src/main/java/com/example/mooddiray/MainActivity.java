package com.example.mooddiray;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText noteEditText;
    private Button saveButton, viewButton;
    private TextView notesTextView;
    private static final String FILE_NAME = "mood_diary.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteEditText = findViewById(R.id.noteEditText);
        saveButton = findViewById(R.id.saveButton);
        viewButton = findViewById(R.id.viewButton);
        notesTextView = findViewById(R.id.notesTextView);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveNoteToFile();
            }
        });

        viewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                readNotesFromFile();
            }
        });
    }

    private void saveNoteToFile(){
        String note = noteEditText.getText().toString().trim();

        if (note.isEmpty()){
            Toast.makeText(this,"Введите текст записи!", Toast.LENGTH_SHORT).show();
            return;
        }

        String currentTime = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(new Date());
        String noteWithTime = "["+currentTime+"]\n" + note+"\n\n";

        try{
            FileOutputStream fos = openFileOutput(FILE_NAME, MODE_APPEND);
            fos.write(noteWithTime.getBytes());
            fos.close();

            noteEditText.setText("");
            Toast.makeText(this, "Запись сохранена!", Toast.LENGTH_SHORT).show();
        }catch (IOException e){
            e.printStackTrace();
            Toast.makeText(this, "Ошибка при сохранении!", Toast.LENGTH_SHORT).show();
        }
    }

    private void readNotesFromFile(){
        try{
            FileInputStream fis = openFileInput(FILE_NAME);
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);

            StringBuilder stringBuilder = new StringBuilder();
            String line;

            while ((line = br.readLine())!= null){
                stringBuilder.append(line).append("\n");
            }

            br.close();
            isr.close();
            fis.close();

            if (stringBuilder.length() > 0){
                notesTextView.setText(stringBuilder.toString());
            }else {
                notesTextView.setText("В дневнике пока нет записей...");
            }
        }catch (IOException e){
            e.printStackTrace();
            notesTextView.setText("В дневнике пока нет записей...");
        }
    }

    @Override
    protected void onResume(){
        super.onResume();
        readNotesFromFile();
    }
}