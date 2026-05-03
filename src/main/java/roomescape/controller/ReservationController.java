package roomescape.controller;

import org.springframework.web.bind.annotation.*;
import roomescape.dto.ReservationRequest;
import roomescape.domain.Reservation;
import roomescape.dto.ReservationResponse;
import roomescape.service.ReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<ReservationResponse> read() {
        return reservationService.findAllReservations()
                .stream()
                .map(ReservationResponse::from)
                .toList();
    }

    @PostMapping
    public ReservationResponse create(@RequestBody ReservationRequest request) {
        Reservation reservation = reservationService.create(request.name(), request.date(), request.timeId());
        return ReservationResponse.from(reservation);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.delete(id);
    }
}
