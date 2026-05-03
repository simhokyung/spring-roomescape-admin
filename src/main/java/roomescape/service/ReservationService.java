package roomescape.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import roomescape.dao.ReservationDAO;
import roomescape.dao.ReservationTimeDAO;
import roomescape.domain.Reservation;
import roomescape.domain.ReservationTime;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationDAO reservationDAO;
    private final ReservationTimeDAO reservationTimeDAO;
    private final JdbcTemplate jdbcTemplate;

    public ReservationService(ReservationDAO reservationDAO, ReservationTimeDAO reservationTimeDAO, JdbcTemplate jdbcTemplate) {
        this.reservationDAO = reservationDAO;
        this.reservationTimeDAO = reservationTimeDAO;
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Reservation> findAllReservations() {
        return reservationDAO.findAllReservations();
    }

    public Reservation create(String name, LocalDate date, Long timeId) {
        ReservationTime reservationTime = reservationTimeDAO.findReservationTimeById(timeId);
        Reservation reservation = new Reservation(name, date, reservationTime);

        Long id = reservationDAO.save(reservation);
        return reservationDAO.findReservationById(id);
    }

    public void delete(Long id) {
        reservationDAO.delete(id);
    }
}
