package com.ghosting.todo.service;

import com.ghosting.todo.dtos.request.ToDoCreateRequest;
import com.ghosting.todo.dtos.request.ToDoDeleteRequest;
import com.ghosting.todo.dtos.request.ToDoUpdateRequest;
import com.ghosting.todo.dtos.response.ToDoCreateResponse;
import com.ghosting.todo.dtos.response.ToDoDeleteResponse;
import com.ghosting.todo.dtos.response.ToDoSelectResponse;
import com.ghosting.todo.dtos.response.ToDoUpdateResponse;

import java.util.List;

public interface ToDoService {

    /**
     * Create a new ToDo item
     * @param request contains title, description, etc.
     * @return details of the created ToDo item
     */
    ToDoCreateResponse createNewTodo(ToDoCreateRequest request);

    /**
     * Retrieve all existing ToDo items
     * @return list of all ToDos
     */
    List<ToDoSelectResponse> getAllToDos();

    /**
     * Retrieve a ToDo item by its ID
     * @param id unique identifier of the ToDo
     * @return ToDo details
     */
    ToDoSelectResponse getToDoById(Long id);

    /**
     * Update a ToDo item by ID
     * @param id ToDo ID
     * @param request updated fields
     * @return updated ToDo details
     */
    ToDoUpdateResponse updateToDo(Long id, ToDoUpdateRequest request);

    /**
     * Delete a ToDo item by ID
     * @param id ToDo ID
     * @param request contains delete confirmation details if any
     * @return delete response status
     */
    ToDoDeleteResponse deleteExistingToDo(Long id, ToDoDeleteRequest request);
}
