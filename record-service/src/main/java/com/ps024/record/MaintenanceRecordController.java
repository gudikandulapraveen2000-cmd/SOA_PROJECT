package com.ps024.record;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/records")
@CrossOrigin
public class MaintenanceRecordController {
  private final MaintenanceRecordRepository repository;
  public MaintenanceRecordController(MaintenanceRecordRepository repository) { this.repository = repository; }
  @GetMapping public List<MaintenanceRecord> getAll() { return repository.findAll(); }
  @GetMapping("/{id}") public MaintenanceRecord getById(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public MaintenanceRecord create(@RequestBody MaintenanceRecord item) { return repository.save(item); }
  @PutMapping("/{id}") public MaintenanceRecord update(@PathVariable Long id, @RequestBody MaintenanceRecord item) {
    item.setId(id); return repository.save(item);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
