package roomescape.service;

import org.springframework.stereotype.Service;
import roomescape.dao.ReservationDAO;
import roomescape.dao.ReservationTimeDAO;
import roomescape.domain.ReservationTime;

import java.util.List;

@Service
public class ReservationTimeService {
    private final ReservationTimeDAO reservationTimeDAO;
    private final ReservationDAO reservationDAO;

    public ReservationTimeService(ReservationTimeDAO reservationTimeDAO, ReservationDAO reservationDAO) {
        this.reservationTimeDAO = reservationTimeDAO;
        this.reservationDAO = reservationDAO;
    }

    public ReservationTime create(ReservationTime reservationTime) {
        Long id = reservationTimeDAO.save(reservationTime);
        return reservationTimeDAO.findReservationTimeById(id);
    }

    public List<ReservationTime> findAllReservationTimes() {
        return reservationTimeDAO.findAllReservationTimes();
    }

    public void delete(Long id) {
        if(reservationDAO.existsByTimeId(id)){
            throw new IllegalArgumentException("예약이 존재하는 시간은 삭제할 수 없습니다.");
        }
        reservationTimeDAO.delete(id);
    }
}
