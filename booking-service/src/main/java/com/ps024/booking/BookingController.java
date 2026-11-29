package com.ps024.booking;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {
  private final BookingRepository repository;
  public BookingController(BookingRepository repository) { this.repository = repository; }
  @GetMapping public List<Booking> getAll() { return repository.findAll(); }
  @GetMapping("/{id}") public Booking getById(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Booking create(@RequestBody Booking item) { return repository.save(item); }
  @PutMapping("/{id}") public Booking update(@PathVariable Long id, @RequestBody Booking item) {
    item.setId(id); return repository.save(item);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
