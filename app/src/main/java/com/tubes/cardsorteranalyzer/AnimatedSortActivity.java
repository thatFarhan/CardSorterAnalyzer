package com.tubes.cardsorteranalyzer;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.SeekBar;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class AnimatedSortActivity extends AppCompatActivity {

    Random random;
    List<CardModel> cardList;
    CardAdapter adapter;
    RecyclerView recyclerView;
    int numOfCards = 12;
    int cardId = 0;
    int ptr1 = 1;
    int ptr2 = 0;
    boolean inserting = false;
    int steps = 0;
    ArrayList<Integer> standardDeck;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animated_sort);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null){
            actionBar.setTitle("Card Sort Visualizer");
            actionBar.setDisplayUseLogoEnabled(true);
            actionBar.setDisplayShowHomeEnabled(true);
        }

        recyclerView = findViewById(R.id.recyclerView);
        SeekBar seekBar = findViewById(R.id.seekBar);
        MaterialButton btnAddCards = findViewById(R.id.btnAddCards);
        MaterialButton btnClear = findViewById(R.id.btnClear);
        MaterialButton btnInsertion = findViewById(R.id.btnInsertion);
        MaterialButton btnQuick = findViewById(R.id.btnQuick);

        random = new Random();
        cardList = new ArrayList<>();
        standardDeck = new ArrayList<>();

        buildStandardDeck();

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (progress != 0){
                    btnAddCards.setText("Add " + progress + " cards");
                    numOfCards = progress;
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        btnAddCards.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertCards();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearDeck();
            }
        });

        btnInsertion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertionSortStep();
            }
        });

        btnQuick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quickSort(0, cardList.size() - 1);
                Toast.makeText(AnimatedSortActivity.this, "Sorted in " + steps + " standard operations", Toast.LENGTH_SHORT).show();
                steps = 0;
            }
        });

        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        adapter = new CardAdapter(cardList);
        recyclerView.setAdapter(adapter);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        getMenuInflater().inflate(R.menu.main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        startActivity(new Intent(AnimatedSortActivity.this, MainActivity.class));
        return super.onOptionsItemSelected(item);
    }
    private void buildStandardDeck(){
        for (int i = 0; i < 52; i++){
            standardDeck.add(i);
        }
    }
    private void insertCards(){

        if (ptr2 >= numOfCards){
            ptr2 = 0;
            return;
        }
        int takeOut = random.nextInt(standardDeck.size());
        cardList.add(new CardModel(cardId, standardDeck.get(takeOut)));
        standardDeck.remove(takeOut);
        adapter.notifyItemInserted(cardId);
        cardId++;

        if (standardDeck.isEmpty()){
            buildStandardDeck();
        }

        ptr2++;
        recyclerView.postDelayed(this::insertCards, 50);
    }
    private void clearDeck(){
        int sizeBeforeCleared = cardList.size();
        cardList.clear();
        standardDeck.clear();
        buildStandardDeck();
        cardId = 0;
        adapter.notifyItemRangeRemoved(0, sizeBeforeCleared);

        ptr1 = 1;
        ptr2 = 0;
        inserting = false;
        steps = 0;
    }
    private void insertionSortStep() {
        if (ptr1 >= cardList.size()) { // Done
            Toast.makeText(this, "Sorted in " + steps + " standard operations", Toast.LENGTH_SHORT).show();
            ptr1 = 1;
            ptr2 = 0;
            steps = 0;
            return;
        }

        if (!inserting) {
            ptr2 = ptr1 - 1;
            inserting = true;
        }

        if (ptr2 >= 0 && cardList.get(ptr2).value < cardList.get(ptr2 + 1).value) {
            swap(ptr2 + 1, ptr2);
            ptr2--;
        } else {
            inserting = false;
            ptr1++;
        }
        steps++;
        recyclerView.postDelayed(this::insertionSortStep, 300);
    }
    private void swap(int i, int j){
        steps++;
        Collections.swap(cardList, i, j);
        adapter.notifyItemMoved(i, j);
        adapter.notifyItemMoved(j > i ? j - 1 : j + 1, i);
    }
    class IntWrapper {
        int value;
        IntWrapper(int value) {
            this.value = value;
        }
    }
    private void partitionStep(int high, int pivot, int j, IntWrapper i) {

        if (j > high - 1) {
            return;
        }

        steps++;
        if (cardList.get(j).value > pivot) {
            i.value++;
            swap(i.value, j);
        }

        partitionStep(high, pivot, j + 1, i);
    }
    private int partition(int low, int high) {

        int pivot = cardList.get(high).value;

        IntWrapper i = new IntWrapper(low - 1);

        partitionStep(high, pivot, low, i);

        swap(i.value + 1, high);
        return i.value + 1;
    }
    private void quickSort(int low, int high) {
        adapter.notifyItemChanged(low);
        adapter.notifyItemChanged(high);
        if (low < high) {

            int pi = partition(low, high);

            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }
}