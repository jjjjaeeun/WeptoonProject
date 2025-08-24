package com.itgroup;

import com.itgroup.bean.Webtoon;
import com.itgroup.dao.WebtoonDao;

import java.util.List;
import java.util.Scanner;

public class DataManager {
    private WebtoonDao wdao = null;

    public DataManager(){
        this.wdao =new WebtoonDao();
    }

    public void selectAllWebtoon() {
        List<Webtoon> webtoons = wdao.selectAll();

        System.out.println("제목\t작가\t장르\t연재 요일\t업데이트 날짜\t평점\t순위");

        for(Webtoon bean : webtoons){
            String title = bean.getTitle();
            String author = bean.getAuthor();
            String genre = bean.getGenre();
            String serialdays = bean.getSerialdays();
            String upserialdate = bean.getUpserialdate();
            double rating = bean.getRating();
            int ranking = bean.getRanking();
            System.out.println(title+"\t"+author+"\t"+genre+"\t"+serialdays+"\t"+upserialdate+"\t"+rating+"\t"+ranking);
        }
    }


    public void selectWebtoon() {

        String findWebtoon = "김부장" ;

        Webtoon webtoon = wdao.selectWebtoon(findWebtoon);

        if (webtoon == null){
            System.out.println("없는 웹툰입니다.");

        }else {
            String title = webtoon.getTitle();
            String author = webtoon.getAuthor();
            String genre = webtoon.getGenre();
            String serialdays = webtoon.getSerialdays();
            String upserialdate = webtoon.getUpserialdate();
            double rating = webtoon.getRating();
            int ranking = webtoon.getRanking();
            System.out.println(title+"\t"+author+"\t"+genre+"\t"+serialdays+"\t"+upserialdate+"\t"+rating+"\t"+ranking);
        }


    }
}
