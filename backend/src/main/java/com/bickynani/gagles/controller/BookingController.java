package com.bickynani.gagles.controller;
import com.bickynani.gagles.model.Booking;
import com.bickynani.gagles.repository.BookingRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    private final BookingRepository repository;
    public BookingController(BookingRepository repository) { this.repository = repository; }

    public record BookingRequest(
        @NotBlank @Size(max=100) String customerName,
        @NotBlank @Pattern(regexp="[0-9+() -]{7,20}") String phone,
        @Email @Size(max=150) String email,
        @Size(max=150) String productName,
        Integer price
    ) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Booking create(@Valid @RequestBody BookingRequest request) {
        Booking booking = new Booking();
        booking.setCustomerName(request.customerName().trim());
        booking.setPhone(request.phone().trim());
        booking.setEmail(request.email());
        booking.setProductName("GAGLES Black & Gold Glasses");
        booking.setPrice(2500);
        return repository.save(booking);
    }

    @GetMapping
    public List<Booking> all() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Booking byId(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
    }
}
