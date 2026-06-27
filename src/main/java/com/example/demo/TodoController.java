package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://127.0.0.1:5500") 
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;
    
    // 新增這段修改狀態的 API 路由
    @PutMapping("/{id}/toggle")
    public Todo toggleTodoStatus(@PathVariable Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("找不到該事項"));
        
        // 反轉完成狀態
        todo.setCompleted(!todo.isCompleted());
        
        // 存回資料庫並回傳
        return todoRepository.save(todo);
    }

    @Autowired
    private TodoService todoService;

    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.getAllTodos();
    }

    @PostMapping
    public Todo createTodo(@RequestBody Todo todo) {
        return todoService.createTodo(todo);
    }

    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo todoDetails) {
        return todoService.updateTodo(id, todoDetails);
    }

    @DeleteMapping("/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return "Todo deleted successfully with id: " + id;
    }
}