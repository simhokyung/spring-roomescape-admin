package roomescape.domain;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class ReservationTimeTest {

    @Test
    void 시작시간이_null이면_예외가_발생한다() {
        assertThatThrownBy(() -> new ReservationTime(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 유효한_시작시간이면_예약시간을_생성한다() {
        assertDoesNotThrow(() -> new ReservationTime(LocalTime.of(10, 0)));
    }
}
