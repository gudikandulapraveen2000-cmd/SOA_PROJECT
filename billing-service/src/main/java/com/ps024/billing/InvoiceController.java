package com.ps024.billing;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/billing")
@CrossOrigin
public class InvoiceController {
  private final InvoiceRepository repository;
  public InvoiceController(InvoiceRepository repository) { this.repository = repository; }
  @GetMapping public List<Invoice> getAll() { return repository.findAll(); }
  @GetMapping("/{id}") public Invoice getById(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Invoice create(@RequestBody Invoice item) { return repository.save(item); }
  @PutMapping("/{id}") public Invoice update(@PathVariable Long id, @RequestBody Invoice item) {
    item.setId(id); return repository.save(item);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
