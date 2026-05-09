package baitap;

import java.util.Scanner;

public class EvenOddArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // nhập số phần tử
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();

        // kiểm tra mảng rỗng
        if (n == 0) {
            System.out.println("Mảng không có phần tử");
            return;
        }

        int[] arr = new int[n];
        int[] result = new int[n];

        // nhập giá trị các phần tử
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        int index = 0;

        // đưa số chẵn vào trước
        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) {

                result[index] = arr[i];
                index++;
            }
        }

        // đưa số lẻ vào sau
        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 != 0) {

                result[index] = arr[i];
                index++;
            }
        }

        // in mảng sau khi sắp xếp
        System.out.println("\nMảng sau khi sắp xếp:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}