package com.itgroup;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        DataManager dataManager = new DataManager();
        Scanner scan = new Scanner(System.in);

        while (true) {

            System.out.println("메뉴 선택");
            System.out.println("0: 종료, 1:모든 웹툰 조회, 2:단일 웹툰 조회, 3:요일 조회, 4:작가 조회, 5:장르 조회, 6:평점 높은순 조회, 7:순위 조회");

            int menu = scan.nextInt();

            switch (menu) {
                case 0:
                    System.out.println("조회를 종료합니다.");
                    System.exit(0);
                    break;
                case 1:
                    dataManager.selectAllWebtoon();
                    break;
                case 2:
                    dataManager.selectWebtoon();
                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                case 7:

                    break;


            }

        }
    }
}