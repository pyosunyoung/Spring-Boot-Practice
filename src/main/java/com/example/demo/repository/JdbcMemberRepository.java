//package com.example.demo.repository;
//
//import com.example.demo.domain.Member;
//
//import javax.sql.DataSource;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.util.List;
//import java.util.Optional;
//
//public class JdbcMemberRepository implements MemberRepository {
//
//    private final DataSource dataSource;
//
//    public JdbcMemberRepository(DataSource dataSource) { // 데이터 소스를 가져와야 함.
//        this.dataSource = dataSource;
//    }
//
//    @Override
//    public Member save(Member member) {
//        String sql = "insert into member(name) values(?)";
//        Connection conn = null;
//        PreparedStatement pstmt = null;
//        ResultSet rs = null;
//        try {
//            conn = getConnection();
//            pstmt = conn.prepareStatement(sql,
//                    Statement.RETURN_GENERATED_KEYS);
//            pstmt.setString(1, member.getName());
//            pstmt.executeUpdate();
//            ResultSet rs = pstmt.getGeneratedKeys();
//            if (rs.next()) {
//                member.setId(rs.getLong(1));
//            }
//            else {
//                throw new SQLException("id 조회 실패");
//            }
//            return member;
//        }
//    }
//catch (Exception e) {
//        throw new IllegalStateException(e);
// finally {
//            close(conn, pstmt, rs);
//        }
//    }
//    }
//
//    @Override
//    public Optional<Member> findById(Long id) {
//        return Optional.empty();
//    }
//
//    @Override
//    public Optional<Member> findByName(String name) {
//        return Optional.empty();
//    }
//
//    @Override
//    public List<Member> findAll() {
//        return List.of();
//    }
//}
