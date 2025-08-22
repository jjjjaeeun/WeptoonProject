package com.itgroup.dao;

import com.itgroup.bean.Webtoon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WebtoonDao extends SuperDao {

    public WebtoonDao (){}

    public List<Webtoon> selectAll() {
        List<Webtoon> webtoons = new ArrayList<Webtoon>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql ="select * from webtoon";


        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()){

                Webtoon bean = new Webtoon();
                bean.setTitle(rs.getString("title"));
                bean.setAuthor(rs.getString("author"));
                bean.setGenre(rs.getString("genre"));
                bean.setSerialdays(rs.getString("serialdays"));
                bean.setUpserialdate(rs.getString("upserialdate"));
                bean.setRating(rs.getDouble("rating"));
                bean.setRanking(rs.getInt("ranking"));

                webtoons.add(bean);
            }

        }catch (Exception e){
            e.printStackTrace();

        }finally {
            try {
                if(rs != null){rs.close();}
                if(pstmt != null){pstmt.close();}
                if(conn != null){conn.close();}

            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return webtoons;
    }


    public Webtoon selectWebtoon(String findWebtoon) {
        Webtoon bean = null;

        return bean;
    }
}
