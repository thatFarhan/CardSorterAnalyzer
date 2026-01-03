package com.tubes.cardsorteranalyzer;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Toast;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    int numOfCards, deckType;
    Random random;
    LineChart lineChart;
    CheckBox insertionSortToggle, quickSortToggle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lineChart = findViewById(R.id.lineChart);
        SeekBar seekBar = findViewById(R.id.seekBar);
        MaterialButton button = findViewById(R.id.button);
        RadioButton bestCase = findViewById(R.id.best);
        RadioButton worstCase = findViewById(R.id.worst);
        RadioButton randomCase = findViewById(R.id.random);
        insertionSortToggle = findViewById(R.id.insertionSort);
        quickSortToggle = findViewById(R.id.quickSort);

        numOfCards = 500;
        deckType = 0;
        random = new Random();

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (progress != 0){
                    numOfCards = progress * 10;
                    button.setText("Simulate " + numOfCards + " Card Sorts");
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        bestCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deckType = 1;
            }
        });

        worstCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deckType = 2;
            }
        });

        randomCase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deckType = 0;
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (insertionSortToggle.isChecked() || quickSortToggle.isChecked()){
                    runSimulation();
                } else {
                    Toast.makeText(MainActivity.this, "Choose a sorting algorithm!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void runSimulation(){
        ArrayList<Entry> insertionSortRuntimes = new ArrayList<>();
        ArrayList<Entry> quickSortRuntimes = new ArrayList<>();
        lineChart.clear();

        // Create a deck of cards with the size of i
        for (int i = 1; i <= numOfCards; i++){
            int[] insertionDeck, quickDeck;
            switch (deckType){
                case 1: // Best case
                    insertionDeck = reverseSortedDeck(i);
                    quickDeck = quickSortOptimizedDeck(i);
                    break;
                case 2: // Worst case
                    insertionDeck = sortedDeck(i);
                    quickDeck = reverseSortedDeck(i);
                    break;
                default: // Random
                    insertionDeck = randomizedDeck(i);
                    quickDeck = randomizedDeck(i);
                    break;
            }

            if (quickSortToggle.isChecked()){
                // Get the runtime for sorting the deck with quick sort
                long startTime = System.nanoTime();
                quickSort(quickDeck, 0, i - 1);
                long endTime = System.nanoTime();
                float quickSortTime = (endTime - startTime) / 1_000_000f;

                // Insert runtime into ArrayList
                quickSortRuntimes.add(new Entry(i, quickSortTime));
            }

            if (insertionSortToggle.isChecked()){
                // Get the runtime for sorting the deck with insertion sort
                float insertionSortTime = insertionSort(insertionDeck, i);

                // Insert runtime into ArrayList
                insertionSortRuntimes.add(new Entry(i, insertionSortTime));
            }
        }

        ArrayList<ILineDataSet> dataSets = new ArrayList<>();

        LineDataSet insertionSortDataSet = new LineDataSet(insertionSortRuntimes, "Insertion Sort Runtimes");
        insertionSortDataSet.setCircleColor(Color.parseColor("#5A9CB5"));
        insertionSortDataSet.setColor(Color.parseColor("#5A9CB5"));

        LineDataSet quickSortDataSet = new LineDataSet(quickSortRuntimes, "Quick Sort Runtimes");
        quickSortDataSet.setCircleColor(Color.parseColor("#FAAC68"));
        quickSortDataSet.setColor(Color.parseColor("#FAAC68"));

        dataSets.add(insertionSortDataSet);
        dataSets.add(quickSortDataSet);

        LineData data = new LineData(dataSets);
        lineChart.setData(data);
        lineChart.invalidate();
    }
    private int[] sortedDeck(int deckSize){
        int[] cards = new int[deckSize];
        for (int i = 0; i < deckSize; i++){
            cards[i] = i;
        }
        return cards;
    }
    private int[] reverseSortedDeck(int deckSize){
        int[] cards = new int[deckSize];
        int i = 0;
        int card = deckSize;
        while (i < deckSize){
            cards[i] = card;
            i++;
            card--;
        }
        return cards;
    }
    private int[] randomizedDeck(int deckSize){
        int[] cards = new int[deckSize];
        for (int i = 0; i < deckSize; i++){
            cards[i] = random.nextInt(52);
        }
        return cards;
    }
    private int[] quickSortOptimizedDeck(int deckSize) {
        int[] result = new int[deckSize];
        List<Integer> values = new ArrayList<>();

        for (int i = 0; i < deckSize; i++) {
            values.add(i);
        }

        buildBestCase(values, result, 0);
        return result;
    }
    private int buildBestCase(List<Integer> values, int[] result, int index) {
        if (values.isEmpty()) return index;

        int mid = values.size() / 2;

        // Left
        index = buildBestCase(values.subList(0, mid), result, index);

        // Right
        index = buildBestCase(values.subList(mid + 1, values.size()), result, index);

        // Median goes last
        result[index++] = values.get(mid);

        return index;
    }
    private float insertionSort(int[] cards, int n){
        long startTime = System.nanoTime();

        for (int i = 1; i < n; i++){
            int key = cards[i];
            int j = i - 1;

            while (j >= 0 && cards[j] < key){
                cards[j + 1] = cards[j];
                j--;
            }
            cards[j + 1] = key;
        }

        long endTime = System.nanoTime();

        return (endTime - startTime) / 1_000_000f;
    }
    private int partition(int[] cards, int low, int high) {

        int pivot = cards[high];

        int i = low - 1;

        for (int j = low; j <= high - 1; j++) {
            if (cards[j] > pivot) {
                i++;
                swap(cards, i, j);
            }
        }

        swap(cards, i + 1, high);
        return i + 1;
    }

    private void swap(int[] cards, int i, int j) {
        int temp = cards[i];
        cards[i] = cards[j];
        cards[j] = temp;
    }

    private void quickSort(int[] cards, int low, int high) {
        if (low < high) {

            int pi = partition(cards, low, high);

            quickSort(cards, low, pi - 1);
            quickSort(cards, pi + 1, high);
        }
    }
}