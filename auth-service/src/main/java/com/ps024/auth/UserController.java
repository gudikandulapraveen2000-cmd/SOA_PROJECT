package com.ps024.auth;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class UserController {
  private final UserRepository repository;
  public UserController(UserRepository repository) { this.repository = repository; }
  @GetMapping public List<User> getAll() { return repository.findAll(); }
  @GetMapping("/{id}") public User getById(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public User create(@RequestBody User item) { return repository.save(item); }
  @PutMapping("/{id}") public User update(@PathVariable Long id, @RequestBody User item) {
    item.setId(id); return repository.save(item);
  }
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
