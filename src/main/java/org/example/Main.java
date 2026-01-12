package org.example;


import java.io.FileReader;

public class Main {
    public static void main(String[] args) throws AgeVerfException {
        // ExceptionDemo.show();
        var age = verfAge(5);
        System.out.println(age);

//        Scanner sc = new Scanner(System.in);
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//
//        MusicTest2 m2 = new MusicTest2();
//        m2.play(a, b);

//        MusicTest1 m1 = new MusicTest1();
//        m1.play();
    }

    public static int verfAge(int age) throws AgeVerfException {
        if (age < 0) {
            throw new AgeVerfException();
        }
        return age;
    }
}