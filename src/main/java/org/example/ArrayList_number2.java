package org.example;

// Сортировка слиянием (Merge Sort)

import java.util.ArrayList;
import java.util.Random;

public class ArrayList_number2 {
    private int n;
    private ArrayList<Double> arrayList;

    public ArrayList_number2(int n) {
        this.n = n;
        arrayList = new ArrayList<>(this.n);
        initArrayList();
    }

    private void initArrayList(){
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arrayList.add(rand.nextDouble(-1000, 1000));
        }
    }

    public void printArrayList(){
        for (int i = 0; i < n; i++) {
            System.out.println(arrayList.get(i));
        }
    }

    public void mergeSort(){
        if (arrayList.size() <= 1) return;
        ArrayList<Double> temp = new ArrayList<>(arrayList);
        mergeSort(0, arrayList.size() - 1, temp);
    }

    private void mergeSort(int left, int right, ArrayList<Double> temp){
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(left, mid, temp);
            mergeSort(mid + 1, right, temp);
            merge(left, mid, right, temp);
        }
    }

    private void merge(int left, int mid, int right, ArrayList<Double> temp){
        for (int i = left; i <= right; i++) {
            temp.set(i, arrayList.get(i));
        }

        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            if (temp.get(i) <= temp.get(j)) {
                arrayList.set(k++, temp.get(i++));
            } else {
                arrayList.set(k++, temp.get(j++));
            }
        }
        while (i <= mid) {
            arrayList.set(k++, temp.get(i++));
        }
        while (j <= right) {
            arrayList.set(k++, temp.get(j++));
        }
    }
}
