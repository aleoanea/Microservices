package nttdata.taskservice.controller;

import lombok.RequiredArgsConstructor;
import nttdata.taskservice.dto.TaskDto;
import nttdata.taskservice.service.TaskServiceImpl;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
public class TaskController {
    private final TaskServiceImpl taskService;
    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/all")
    public ResponseEntity<List<TaskDto>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAll());
     }

     @GetMapping("/user/{id}")
     public ResponseEntity<List<TaskDto>> getTasksByUserId(@PathVariable Long id) {
         try {
             restTemplate.getForEntity(
                     "http://localhost:8080/api/user/exists/" + id,
                     Boolean.class
             );
         } catch (HttpClientErrorException.NotFound e) {
             return ResponseEntity.notFound().build();
         }
        return ResponseEntity.ok(taskService.findByUserId(id));
    }

    @PostMapping
    public ResponseEntity<Long> createTask(@RequestBody TaskDto taskDto) {
            HttpHeaders headers = new HttpHeaders();
            HttpEntity<?> entity = new HttpEntity<>(headers);
            ResponseEntity<Boolean> response = restTemplate.exchange(
                    "http://localhost:8080/api/user/exists/" + taskDto.userId(),
                    HttpMethod.GET,
                    entity,
                    Boolean.class
            );
            System.out.println(response.getBody());
        Long id = taskService.save(taskDto);
        return ResponseEntity.ok(id);
     }

     @GetMapping("/{id}")
     public ResponseEntity<TaskDto> getTaskById(@PathVariable Long id) {
         return ResponseEntity.ok(taskService.findById(id));
     }
}
