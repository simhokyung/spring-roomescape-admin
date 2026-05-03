package roomescape.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {

    @Test
    void 이름이_null이면_예외가_발생한다() {
        ReservationTime time = new ReservationTime(1L, LocalTime.of(10, 0));
        assertThatThrownBy(() -> new Reservation(null, LocalDate.of(2026, 5, 3), time))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 날짜가_null이면_예외가_발생한다() {
        ReservationTime time = new ReservationTime(1L, LocalTime.of(10, 0));
        assertThatThrownBy(() -> new Reservation("맥스", null, time))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시간이_null이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Reservation("맥스", LocalDate.of(2026, 5, 3), null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 이름이_255자를_초과하면_예외가_발생한다() {
        ReservationTime time = new ReservationTime(1L, LocalTime.of(10, 0));
        String name = "a".repeat(256);

        assertThatThrownBy(() -> new Reservation(name, LocalDate.of(2026, 5, 3), time))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 유효한_값이면_예약을_생성한다() {
        ReservationTime time = new ReservationTime(1L, LocalTime.of(10, 0));
        assertDoesNotThrow(() -> new Reservation("맥스", LocalDate.of(2026, 5, 3), time));
    }
}
