package com.example.hw4;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class MainActivity extends AppCompatActivity {

    private TextView tvInfo;
    private ListView birdsListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvInfo = findViewById(R.id.tvInfo);
        birdsListView = findViewById(R.id.birdsListView);

        String[] birdsArray = {
                "Дятел",
                "Воробей",
                "Синица",
                "Сова",
                "Коршун"
        };

        ArrayList<String> birdsArrayList = new ArrayList<>(Arrays.asList(birdsArray));

        birdsArrayList.add("Ласточка");
        birdsArrayList.add("Дятел");
        birdsArrayList.add("Сокол");

        LinkedList<String> birdsLinkedList = new LinkedList<>(birdsArrayList);

        birdsLinkedList.addFirst("Аист");
        birdsLinkedList.addLast("Чайка");

        Collections.sort(birdsLinkedList);

        String birdToFind = "Сова";
        int index = Collections.binarySearch(birdsLinkedList, birdToFind);

        if (index >= 0) {
            tvInfo.setText("Птица \"" + birdToFind + "\" найдена. Индекс: " + index);
        } else {
            tvInfo.setText("Птица \"" + birdToFind + "\" не найдена");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                birdsLinkedList
        );

        birdsListView.setAdapter(adapter);

        birdsListView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedBird = birdsLinkedList.get(position);

            Toast.makeText(
                    MainActivity.this,
                    "Вы выбрали: " + selectedBird,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}