package com.itgroup;

import com.itgroup.bean.Webtoon;
import com.itgroup.dao.WebtoonDao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DataManager {
    private WebtoonDao wdao = null;
    private Scanner scan = null;

    public DataManager() {
        this.wdao = new WebtoonDao();
        this.scan = new Scanner(System.in);
    }


    public void selectAllWebtoon() {
        List<Webtoon> webtoons = wdao.selectAll();

        System.out.println("제목\t작가\t장르\t연재 요일\t업데이트 날짜\t평점\t순위");

        for (Webtoon bean : webtoons) {
            String title = bean.getTitle();
            String author = bean.getAuthor();
            String genre = bean.getGenre();
            String serialdays = bean.getSerialdays();
            String upserialdate = bean.getUpserialdate();
            double rating = bean.getRating();
            int ranking = bean.getRanking();
            System.out.println(title + "\t" + author + "\t" + genre + "\t" + serialdays + "\t" + upserialdate + "\t" + rating + "\t" + ranking);
        }

    }


    public void selectWebtoon() {

        String findWebtoon = "김부장";

        Webtoon webtoon = wdao.selectWebtoon(findWebtoon);

        if (webtoon == null) {
            System.out.println("없는 웹툰입니다.");

        } else {
            String title = webtoon.getTitle();
            String author = webtoon.getAuthor();
            String genre = webtoon.getGenre();
            String serialdays = webtoon.getSerialdays();
            String upserialdate = webtoon.getUpserialdate();
            double rating = webtoon.getRating();
            int ranking = webtoon.getRanking();
            System.out.println(title + "\t" + author + "\t" + genre + "\t" + serialdays + "\t" + upserialdate + "\t" + rating + "\t" + ranking);
        }


    }

    public void insertWebtoon() {

        int cnt = -1;

        Webtoon bean = new Webtoon();

        System.out.print("제목 입력: ");
        String title = scan.next();

        System.out.print("작가 입력: ");
        String author = scan.next();

        System.out.print("장르 입력: ");
        String genre = scan.next();

        System.out.print("연재 요일 입력: ");
        String serialdays = scan.next();

        System.out.print("업데이트 날짜 입력: ");
        String upserialdate = scan.next();

        bean.setTitle(title);
        bean.setAuthor(author);
        bean.setGenre(genre);
        bean.setSerialdays(serialdays);
        bean.setUpserialdate(upserialdate);
        bean.setRating(0.0);


        cnt = wdao.insertWebtoon(bean);

        if (cnt == -1) {
            System.out.println("웹툰 추가 실패");
        } else if (cnt == 1) {
            System.out.println("웹툰이 추가 되었습니다.");
        }
    }

    public void updateWebtoon() {
        int cnt = -1;
        Webtoon bean = new Webtoon();

        System.out.print("수정할 웹툰 제목 입력:");
        String title = scan.next();

        System.out.print("작가 입력: ");
        String author = scan.next();

        System.out.print("장르 입력: ");
        String genre = scan.next();

        System.out.print("연재 요일 입력: ");
        String serialdays = scan.next();

        System.out.print("업데이트 날짜 입력: ");
        String upserialdate = scan.next();

        bean.setTitle(title);
        bean.setAuthor(author);
        bean.setGenre(genre);
        bean.setSerialdays(serialdays);
        bean.setUpserialdate(upserialdate);

        cnt = wdao.updateWebtoon(bean);

        if (cnt == -1) {
            System.out.println("업데이트 실패");
        } else if (cnt == 1) {
            System.out.println("업데이트 성공");
        } else {

        }

    }

    public void deleteWebtoon() {

        int cnt = -1;

        String title = "순돌이";

        cnt = wdao.deleteWebtoon(title);

        if (cnt == -1) {
            System.out.println("삭제 실패");
        } else if (cnt == 0) {
            System.out.println("삭제할 웹툰이 존재하지 않습니다.");
        } else if (cnt > 0) {
            System.out.println("삭제 성공");

        }
    }

    public void selectWebtoonRanking() {
        List<Webtoon> webtoons = wdao.selectWebtoonRanking();
        for (Webtoon bean : webtoons) {
            String title = bean.getTitle();
            String author = bean.getAuthor();
            String genre = bean.getGenre();
            String serialdays = bean.getSerialdays();
            String upserialdate = bean.getUpserialdate();
            double rating = bean.getRating();
            int ranking = bean.getRanking();
            System.out.println(title + "\t" + author + "\t" + genre + "\t" + serialdays + "\t" + upserialdate + "\t" + rating + "\t" + ranking);

        }
    }
}
