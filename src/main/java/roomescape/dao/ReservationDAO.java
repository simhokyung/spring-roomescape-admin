package roomescape.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import roomescape.domain.Reservation;
import roomescape.domain.ReservationTime;

import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public class ReservationDAO {
    private final JdbcTemplate jdbcTemplate;

    public ReservationDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Reservation> findAllReservations() {
        String sql = "SELECT r.id AS reservation_id, r.name, r.date, t.id AS time_id , t.start_at FROM reservation r INNER JOIN reservation_time t ON r.time_id = t.id";

        return jdbcTemplate.query(sql,
                (rs, rowNum) -> {
                    return new Reservation(
                            rs.getLong("reservation_id"),
                            rs.getString("name"),
                            LocalDate.parse(rs.getString("date")),
                            new ReservationTime(rs.getLong("time_id"), LocalTime.parse(rs.getString("start_at")))
                    );
                });
    }

    public Reservation findReservationById(Long id) {
        String sql = "SELECT r.id AS reservation_id, r.name, r.date, t.id AS time_id, t.start_at FROM reservation r INNER JOIN reservation_time t ON r.time_id = t.id WHERE r.id = ?";

        return jdbcTemplate.queryForObject(sql,
                (rs, rowNum) -> {

                    return new Reservation(
                            rs.getLong("reservation_id"),
                            rs.getString("name"),
                            LocalDate.parse(rs.getString("date")),
                            new ReservationTime(rs.getLong("time_id"), LocalTime.parse(rs.getString("start_at")))
                    );
                }, id);
    }

    public boolean existsByTimeId(Long timeId) {
        String sql = "select count(*) from reservation where time_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, timeId);
        return count != null && count > 0;
    }

    public Long save(Reservation reservation) {
        String sql = "INSERT INTO reservation (name,date,time_id) VALUES(?,?,?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, reservation.getName());
            ps.setString(2, reservation.getDate().toString());
            ps.setLong(3, reservation.getTimeId());
            return ps;
        }, keyHolder);

        return keyHolder.getKey().longValue();
    }

    public void delete(Long id) {
        String sql = "DELETE FROM reservation WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
