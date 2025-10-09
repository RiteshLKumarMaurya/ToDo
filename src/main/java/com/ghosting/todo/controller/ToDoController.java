package com.ghosting.todo.controller;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ghosting.todo.dtos.request.ToDoCreateRequest;
import com.ghosting.todo.dtos.request.ToDoDeleteRequest;
import com.ghosting.todo.dtos.request.ToDoUpdateRequest;
import com.ghosting.todo.dtos.response.ToDoCreateResponse;
import com.ghosting.todo.dtos.response.ToDoDeleteResponse;
import com.ghosting.todo.dtos.response.ToDoSelectResponse;
import com.ghosting.todo.dtos.response.ToDoUpdateResponse;
import com.ghosting.todo.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/todo")
@RequiredArgsConstructor
public class ToDoController {

    private final ToDoService toDoService;

    //to just create a new one
    //POST:
    @PostMapping
    private ResponseEntity<ToDoCreateResponse> createNewTodo(@RequestBody ToDoCreateRequest request){
        ToDoCreateResponse response= toDoService.createNewTodo(request);

        if (response==null){
            return new ResponseEntity<>(new ToDoCreateResponse(true,400, Instant.now(),"todo creation failed!"), HttpStatus.BAD_REQUEST);
        }else{
            return new ResponseEntity<>(response,HttpStatus.CREATED);
        }
    }

    //show all of the todos
    //GET:
    @GetMapping
    @JsonIgnoreProperties("occurTime,error,statusCode")
    private ResponseEntity<List<ToDoSelectResponse>> getAllToDos(){
        List<ToDoSelectResponse> res=toDoService.getAllToDos();
        return new ResponseEntity<>(res,HttpStatus.OK);
    }

    //get one by the id
    //GET:
    @GetMapping("/id/{id}")
    private ResponseEntity<ToDoSelectResponse> getToDoById(@PathVariable Long id){
        ToDoSelectResponse response=toDoService.getToDoById(id);
        if (response==null){
            return new ResponseEntity<>(new ToDoSelectResponse(true,400, Instant.now(),"id for odo does not exists !"),HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


    //Update the existing todo by the help of id and the contents
    //PUT:
    @PutMapping("/id/{id}")
    private ResponseEntity<ToDoUpdateResponse> updateToDo(@PathVariable Long id, @RequestBody ToDoUpdateRequest request)
    {
        ToDoUpdateResponse response=toDoService.updateToDo(id,request);
        if (response==null){
            return new ResponseEntity<>(new ToDoUpdateResponse(true,400, Instant.now(),"id for odo does not exists !"),HttpStatus.BAD_REQUEST);
        }

        ToDoUpdateResponse res=toDoService.updateToDo(id,request);
        return new ResponseEntity<>(res,HttpStatus.OK);
    }

    //Delete the existing todo
    //DELETE:
    @DeleteMapping("/id/{id}")
    private ResponseEntity<ToDoDeleteResponse> deleteExistingToDo(@PathVariable Long id, @RequestBody ToDoDeleteRequest request){
        ToDoDeleteResponse response = toDoService.deleteExistingToDo(id, request);

        if (response.isError()) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

}
