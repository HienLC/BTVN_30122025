package org.example;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    // Bài 1:
    private static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; i * i <= x; i++) {
            if (x % i == 0) return false;
        }
        return true;
    }

    private static void bai1(Scanner sc) {
        System.out.print("Nhap so phan tu n: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Nhap " + n + " so nguyen:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean found = false;
        System.out.print("Cac so nguyen to trong mang: ");
        for (int x : arr) {
            if (isPrime(x)) {
                System.out.print(x + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("Khong co so nguyen to");
        }
        System.out.println();
    }

    // Bài 2:
    private static boolean isPalindrome(String s) {
        s = s.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    private static void bai2(Scanner sc) {
        sc.nextLine();
        System.out.print("Nhap vao mot chuoi: ");
        String str = sc.nextLine();

        if (isPalindrome(str)) {
            System.out.println("Chuoi la chuoi doi xung");
        } else {
            System.out.println("Chuoi khong la chuoi doi xung");
        }
    }

    // Bài 3:
    static class Student {
        String id;
        String name;
        double score;

        Student(String id, String name, double score) {
            this.id = id;
            this.name = name;
            this.score = score;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | " + score;
        }
    }

    private static void bai3(Scanner sc) {
        System.out.print("Nhap so luong sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        List<Student> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Score: ");
            double score = sc.nextDouble();
            sc.nextLine();

            list.add(new Student(id, name, score));
        }

        double sum = 0;
        for (Student s : list) {
            sum += s.score;
        }
        double avg = sum / list.size();

        System.out.println("Diem trung binh: " + avg);

        Student maxStudent = list.get(0);
        for (Student s : list) {
            if (s.score > maxStudent.score) {
                maxStudent = s;
            }
        }

        System.out.println("Sinh vien co diem cao nhat:");
        System.out.println(maxStudent);

        System.out.println("Sinh vien co diem >= trung binh:");
        for (Student s : list) {
            if (s.score >= avg) {
                System.out.println(s);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        bai1(sc);
        bai2(sc);
        bai3(sc);

        sc.close();
    }
}
