package com.itgroup.dao;

import com.itgroup.bean.Webtoon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class WebtoonDao extends SuperDao {

    public WebtoonDao() {
    }

    public List<Webtoon> selectAll() {
        List<Webtoon> webtoons = new ArrayList<Webtoon>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        String sql = "select * from webtoon";


        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {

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

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return webtoons;
    }


    public Webtoon selectWebtoon(String title) {
        Webtoon bean = null;
        Connection conn = null;
        PreparedStatement pstst = null;
        ResultSet rs = null;


        String sql = "select * from webtoon where title = ?";

        try {
            conn = super.getConnection();
            pstst = conn.prepareStatement(sql);
            pstst.setString(1, title);
            rs = pstst.executeQuery();

            if (rs.next()) {
                bean = new Webtoon();

                bean.setTitle(rs.getString("title"));
                bean.setAuthor(rs.getString("author"));
                bean.setGenre(rs.getString("genre"));
                bean.setSerialdays(rs.getString("serialdays"));
                bean.setUpserialdate(String.valueOf(rs.getDate("upserialdate")));
                bean.setRating(rs.getDouble("rating"));
                bean.setRanking(rs.getInt("ranking"));

            }
        } catch (Exception e) {
            e.printStackTrace();


        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstst != null) {
                    pstst.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        }


        return bean;
    }


    public int insertWebtoon(Webtoon bean) {
        int cnt = -1;

        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "insert into webtoon (title, author, genre, serialdays, upserialdate, rating, Ranking)";
        sql += "values (?,?,?,?,?,?,?)";

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, bean.getTitle());
            pstmt.setString(2, bean.getAuthor());
            pstmt.setString(3, bean.getGenre());
            pstmt.setString(4, bean.getSerialdays());
            pstmt.setString(5, bean.getUpserialdate());
            pstmt.setDouble(6, bean.getRating());
            pstmt.setInt(7, bean.getRanking());
            cnt = pstmt.executeUpdate();

            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();

            try {
                conn.rollback();
            } catch (Exception e2) {
                e2.printStackTrace();
            }

        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        return cnt;
    }

    public int updateWebtoon(Webtoon bean) {
        int cnt = -1;
        Connection conn = null;
        PreparedStatement pstmt = null;
        String sql = "update webtoon set title = ?, author = ?, genre = ?, serialdays = ?, upserialdate = ?";
        sql += "where title = ? ";
        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, bean.getTitle());
            pstmt.setString(2, bean.getAuthor());
            pstmt.setString(3, bean.getGenre());
            pstmt.setString(4, bean.getSerialdays());
            pstmt.setString(5, bean.getUpserialdate());
            pstmt.setString(6, bean.getTitle());
            cnt = pstmt.executeUpdate();

            conn.commit();
        } catch (Exception e) {
            e.printStackTrace();

            try {

                conn.rollback();

            } catch (Exception e2) {
                e2.printStackTrace();

            }

        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        return cnt;

    }

    public int deleteWebtoon(String title) {
        int cnt = -1;

        Connection conn = null;
        PreparedStatement pstmt = null;

        String sql = "delete from webtoon where title = ?";

        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, title);
            cnt = pstmt.executeUpdate();
            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();

            try {

                conn.rollback();

            } catch (Exception e2) {
                e2.printStackTrace();
            }

        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }

            } catch (Exception e) {
                e.printStackTrace();


            }

            return cnt;
        }
    }

    public List<Webtoon> selectWebtoonRanking() {
        List<Webtoon> webtoons = new ArrayList<Webtoon>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from webtoon order by Ranking asc";
        try {
            conn = super.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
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
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return webtoons;
    }
}

