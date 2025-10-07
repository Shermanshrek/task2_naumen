package org.example;

// Найти максимальное значение по модулю в массиве

import java.util.Random;

public class Array_number1 {
    private int n;
    private int[] arr;

    public Array_number1(int n) {
        this.n = n;
        this.arr = new int[n];
        initArray();
    }

    private void initArray() {
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(-1000, 1000);
        }
    }

    public void printArray() {
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }

    public int getAbsoluteMax(){
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (Math.abs(arr[i]) > Math.abs(max)) {
                max = arr[i];
            }
        }
        return max;
    }
}
