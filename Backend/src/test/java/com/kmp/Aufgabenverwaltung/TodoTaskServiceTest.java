package com.kmp.Aufgabenverwaltung;

import com.kmp.Aufgabenverwaltung.TodoTask.TodoTask;
import com.kmp.Aufgabenverwaltung.TodoTask.TodoTaskDTO;
import com.kmp.Aufgabenverwaltung.TodoTask.TodoTaskRepository;
import com.kmp.Aufgabenverwaltung.TodoTask.TodoTaskService;
import com.kmp.Aufgabenverwaltung.User.User;
import com.kmp.Aufgabenverwaltung.User.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.stubbing.Answer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

public class TodoTaskServiceTest {

    @Mock
    private TodoTaskRepository todoTaskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TodoTaskService todoTaskService;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setId(1L);
        user.setEmail("test@example.com");
    }

    @Test
    void testCreateTask() {
        // Mocking: Benutzer wird gefunden
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(user);

        TodoTaskDTO todoTaskDTO = new TodoTaskDTO(null, "Test Task", "Test Description", false, 0);

        TodoTask todoTask = new TodoTask("Test Task", "Test Description", false, 0);
        todoTask.setUser(user);
        todoTask.setId(1L);

        // Mocking: Speicherung des Tasks
        when(todoTaskRepository.save(any(TodoTask.class))).thenReturn(todoTask);

        // Test
        TodoTaskDTO result = todoTaskService.createTask("test@example.com", todoTaskDTO);

        // Assertions
        assertEquals(1L, result.getId());
        assertEquals(todoTaskDTO.getTitle(), result.getTitle());
        assertEquals(todoTaskDTO.getDescription(), result.getDescription());
        assertEquals(todoTaskDTO.isCompleted(), result.isCompleted());
        assertEquals(todoTaskDTO.getOrder(), result.getOrder());

        // Verifizierung der Interaktionen
        verify(userRepository, times(1)).findUserByEmail("test@example.com");
        verify(todoTaskRepository, times(1)).save(any(TodoTask.class));
    }

    @Test
    void testCreateTaskWithInvalidUser() {
        // Mocking: Benutzer wird nicht gefunden
        when(userRepository.findUserByEmail("invalid@example.com")).thenReturn(null);

        TodoTaskDTO todoTaskDTO = new TodoTaskDTO(null, "Test Task", "Test Description", false, 0);

        // Test und Exception-Handling
        assertThrows(IllegalArgumentException.class, () -> todoTaskService.createTask("invalid@example.com", todoTaskDTO));

        // Verifizierung der Interaktionen
        verify(userRepository, times(1)).findUserByEmail("invalid@example.com");
        verify(todoTaskRepository, times(0)).save(any(TodoTask.class));
    }

    @Test
    void testUpdateTaskSuccessfully() {
        // Mocking: Benutzer existiert
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(user);

        // Mocking: Bestehender Task
        TodoTask existingTask = new TodoTask("Old Title", "Old Description", false, 0);
        existingTask.setId(1L);
        existingTask.setUser(user);

        when(todoTaskRepository.findById(1L)).thenReturn(java.util.Optional.of(existingTask));

        // Neues DTO mit aktualisierten Werten
        TodoTaskDTO updatedTaskDTO = new TodoTaskDTO(1L, "Updated Title", "Updated Description", true, 1);

        // Mocking: Speicherung des geänderten Tasks
        when(todoTaskRepository.save(any(TodoTask.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Test
        TodoTaskDTO result = todoTaskService.updateTask("test@example.com", 1L, updatedTaskDTO);

        // Assertions
        assertEquals(updatedTaskDTO.getTitle(), result.getTitle());
        assertEquals(updatedTaskDTO.getDescription(), result.getDescription());
        assertEquals(updatedTaskDTO.isCompleted(), result.isCompleted());

        // Verifizierung
        verify(userRepository, times(1)).findUserByEmail("test@example.com");
        verify(todoTaskRepository, times(1)).findById(1L);
        verify(todoTaskRepository, times(1)).save(any(TodoTask.class));
    }

    @Test
    void testUpdateTaskNotFound() {
        // Mocking: Benutzer existiert
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(user);

        // Mocking: Task nicht gefunden
        when(todoTaskRepository.findById(1L)).thenReturn(java.util.Optional.empty());

        // Neues DTO mit aktualisierten Werten
        TodoTaskDTO updatedTaskDTO = new TodoTaskDTO(1L, "Updated Title", "Updated Description", true, 1);

        // Test und Exception-Handling
        assertThrows(IllegalArgumentException.class, () -> todoTaskService.updateTask("test@example.com", 1L, updatedTaskDTO));

        // Verifizierung
        verify(userRepository, times(1)).findUserByEmail("test@example.com");
        verify(todoTaskRepository, times(1)).findById(1L);
        verify(todoTaskRepository, times(0)).save(any(TodoTask.class));
    }

    @Test
    void testUpdateTaskUnauthorizedUser() {
        // Mocking: Benutzer existiert
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(user);

        // Anderer Benutzer als Besitzer des Tasks
        User otherUser = new User();
        otherUser.setId(2L);

        TodoTask existingTask = new TodoTask("Old Title", "Old Description", false, 0);
        existingTask.setId(1L);
        existingTask.setUser(otherUser);

        when(todoTaskRepository.findById(1L)).thenReturn(java.util.Optional.of(existingTask));

        // Neues DTO mit aktualisierten Werten
        TodoTaskDTO updatedTaskDTO = new TodoTaskDTO(1L, "Updated Title", "Updated Description", true, 1);

        // Test und Exception-Handling
        assertThrows(IllegalArgumentException.class, () -> todoTaskService.updateTask("test@example.com", 1L, updatedTaskDTO));

        // Verifizierung
        verify(userRepository, times(1)).findUserByEmail("test@example.com");
        verify(todoTaskRepository, times(1)).findById(1L);
        verify(todoTaskRepository, times(0)).save(any(TodoTask.class));
    }

    @Test
    void testUpdateTaskOrder(){
        // Mocking: Benutzer existiert
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(user);

        // Mocking Das die zu neu Ordnende Liste bereits exestiert
        List<TodoTaskDTO> updatedTaskDTO = new ArrayList<>();
        List<TodoTask> existingTaskList = new ArrayList<>();
        TodoTask existingTask = null;
        for(Long i = 1L; i< 10L; i++){
            updatedTaskDTO.add(new TodoTaskDTO(i, "Test Task: " + i, "Test Description", false, 10 - i.intValue()));

            existingTask = new TodoTask("Test Task: " + i, "Test Description", false,  i.intValue());
            existingTask.setUser(user);
            existingTask.setId(i);
            existingTaskList.add(existingTask);
            
        }

        // Mocking: Speicherung des geänderten Tasks
        when(todoTaskRepository.findByUserId(1L)).thenReturn(existingTaskList);
        when(todoTaskRepository.saveAll(anyList())).thenAnswer((Answer<List<TodoTask>>) invocation -> invocation.getArgument(0));

        //Test
        List<TodoTaskDTO> result = todoTaskService.updateTaskOrder("test@example.com", updatedTaskDTO);

        for(Long i = 1L; i< 10L; i++){
        assertEquals(updatedTaskDTO.get(i.intValue()-1).getOrder(), result.get(i.intValue()-1).getOrder());
        }

        // Verifizierung
        verify(userRepository, times(1)).findUserByEmail("test@example.com");
        verify(todoTaskRepository, times(0)).save(any(TodoTask.class));
        verify(todoTaskRepository, times(1)).findByUserId(user.getId());
    }
	@Test
    void testDeleteTaskUnauthorizedUser(){
        // Mocking: Benutzer existiert
        when(userRepository.findUserByEmail("test@example.com")).thenReturn(user);

        // Anderer Benutzer als Besitzer des Tasks
        User otherUser = new User();
        otherUser.setId(2L);

        TodoTask existingTask = new TodoTask("Old Title", "Old Description", false, 0);
        existingTask.setId(1L);
        existingTask.setUser(otherUser);

        when(todoTaskRepository.findById(1L)).thenReturn(java.util.Optional.of(existingTask));

        // Test und Exception-Handling
        assertThrows(IllegalArgumentException.class, () -> todoTaskService.deleteTask("test@example.com", existingTask.getId()));

        // Verifizierung
        verify(userRepository, times(1)).findUserByEmail("test@example.com");
        verify(todoTaskRepository, times(1)).findById(1L);
        verify(todoTaskRepository, times(0)).deleteById(1L);
    }
}
