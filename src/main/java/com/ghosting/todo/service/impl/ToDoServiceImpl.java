package com.ghosting.todo.service.impl;

import com.ghosting.todo.dtos.request.ToDoCreateRequest;
import com.ghosting.todo.dtos.request.ToDoDeleteRequest;
import com.ghosting.todo.dtos.request.ToDoUpdateRequest;
import com.ghosting.todo.dtos.response.ToDoCreateResponse;
import com.ghosting.todo.dtos.response.ToDoDeleteResponse;
import com.ghosting.todo.dtos.response.ToDoSelectResponse;
import com.ghosting.todo.dtos.response.ToDoUpdateResponse;
import com.ghosting.todo.entity.ToDo;
import com.ghosting.todo.mappers.ToDoMapper;
import com.ghosting.todo.repository.ToDoRepository;
import com.ghosting.todo.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ToDoServiceImpl implements ToDoService {

    private final ToDoRepository toDoRepository;
    private final ToDoMapper toDoMapper;

    @Override
    public ToDoCreateResponse createNewTodo(ToDoCreateRequest request) {
        //just check the null check

        if (request==null){
          return null;
        }


        //map the request to the entity
        ToDo toDo =toDoMapper.mapCreateRequestToEntity(request);

        //set the important stf
        toDo.setCreatedAt(Instant.now());
        toDo.setUpdatedAt(Instant.now());

        //just save this
        toDoRepository.save(toDo);


        return new ToDoCreateResponse(false,201, Instant.now(),"new todo created successfully!");
    }

    @Override
    public List<ToDoSelectResponse> getAllToDos() {

        //just find all and then map then return
        return toDoMapper.mapToListOfSelectResponseFromListOfEntity(toDoRepository.findAll()) ;
    }

    @Override
    public ToDoSelectResponse getToDoById(Long id) {
        //now just check is this exists or not

        if (!toDoRepository.existsById(id)){
            //return the error code and message
            return null;

        }

        //if exists then map and return
        return toDoMapper.mapToSelectResponseFromEntity(toDoRepository.findById(id).orElse(null));
    }

    @Override
    public ToDoUpdateResponse updateToDo(Long id, ToDoUpdateRequest request) {

        if (!toDoRepository.existsById(id)){
            //return the error code and message
            return null;

        }

        //now get the exact todo to update
        ToDo toDo=toDoRepository.findById(id).orElse(null);

        //now we need to do update
        toDo.setUpdatedAt(Instant.now());
        toDo.setContent(request.getContent());
        toDo.setTitle(request.getTitle());

        //now make the update
        toDoRepository.save(toDo);

        //return the success with flag and the message
        return new ToDoUpdateResponse(false,200, Instant.now()," todo updated successfully!");
    }
    public ToDoDeleteResponse deleteExistingToDo(Long id, ToDoDeleteRequest request) {
        try {
            // Find the todo first
            ToDo toDo = toDoRepository.findById(id).orElse(null);

            // Check if todo exists
            if (toDo == null) {
                return new ToDoDeleteResponse(true, 404, Instant.now(), "Todo with id " + id + " not found");
            }

            // If todo exists, set deletion reason and delete
            toDo.setDeletionReason(request.getDeletionReason());
            toDoRepository.delete(toDo);

            return new ToDoDeleteResponse(false, 200, Instant.now(), "Todo deleted successfully");

        } catch (Exception e) {
            return new ToDoDeleteResponse(true, 500, Instant.now(), "Error deleting todo: " + e.getMessage());
        }
    }
}
