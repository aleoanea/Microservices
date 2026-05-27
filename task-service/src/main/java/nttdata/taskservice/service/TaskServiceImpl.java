package nttdata.taskservice.service;

import lombok.RequiredArgsConstructor;
import nttdata.taskservice.dto.TaskDto;
import nttdata.taskservice.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl {
    private final TaskRepository taskRepository;

    public Long save(TaskDto taskDto) {
        var task = new nttdata.taskservice.model.Task();
        task.setTitle(taskDto.title());
        task.setDescription(taskDto.description());
        task.setUserId(taskDto.userId());
        var saved = taskRepository.save(task);
        return saved.getId();
     }

     public List<TaskDto> getAll() {
         var tasks = taskRepository.findAll();
         return tasks.stream()
                 .map(task -> new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getUserId()))
                 .toList();
     }

     public List<TaskDto> findByUserId(Long userId) {
         var tasks = taskRepository.findAll().stream()
                 .filter(task -> task.getUserId().equals(userId))
                 .toList();
         return tasks.stream()
                 .map(task -> new TaskDto(task.getId(), task.getTitle(), task.getDescription(), task.getUserId()))
                 .toList();
     }

     public TaskDto findById(Long id) {
         var task = taskRepository.findById(id);
         if (task.isEmpty()) {
             throw new RuntimeException("Task not found");
         }
         var foundTask = task.get();
         return new TaskDto(foundTask.getId(), foundTask.getTitle(), foundTask.getDescription(), foundTask.getUserId());
     }
}
