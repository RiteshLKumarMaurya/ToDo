package com.ghosting.todo.controller;

import com.ghosting.todo.dtos.request.ToDoCreateRequest;
import com.ghosting.todo.dtos.request.ToDoDeleteRequest;
import com.ghosting.todo.dtos.request.ToDoUpdateRequest;
import com.ghosting.todo.dtos.response.ToDoCreateResponse;
import com.ghosting.todo.dtos.response.ToDoDeleteResponse;
import com.ghosting.todo.dtos.response.ToDoSelectResponse;
import com.ghosting.todo.dtos.response.ToDoUpdateResponse;
import com.ghosting.todo.service.ToDoService;
import lombok.RequiredArgsConstructor;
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
    private ToDoCreateResponse createNewTodo(@RequestBody ToDoCreateRequest request){
        ToDoCreateResponse response= toDoService.createNewTodo(request);

        if (response==null){
            return new ToDoCreateResponse(true,400, Instant.now(),"todo creation failed!");
        }else{
            return response;
        }
    }

    //show all of the todos
    //GET:
    @GetMapping
    private List<ToDoSelectResponse> getAllToDos(){
        return toDoService.getAllToDos();
    }

    //get one by the id
    //GET:
    @GetMapping("/id/{id}")
    private ToDoSelectResponse getToDoById(@PathVariable Long id){
        ToDoSelectResponse response=toDoService.getToDoById(id);
        if (response==null){
            return new ToDoSelectResponse(true,400, Instant.now(),"id for odo does not exists !");
        }
        return response;
    }


    //Update the existing todo by the help of id and the contents
    //PUT:
    @PutMapping("/id/{id}")
    private ToDoUpdateResponse updateToDo(@PathVariable Long id, @RequestBody ToDoUpdateRequest request)
    {
        ToDoUpdateResponse response=toDoService.updateToDo(id,request);
        if (response==null){
            return new ToDoUpdateResponse(true,400, Instant.now(),"id for odo does not exists !");
        }
        return toDoService.updateToDo(id,request) ;
    }

    //Delete the existing todo
    //DELETE:
    @DeleteMapping("/id/{id}")//no need of the delete request any more-> make use of this way
    private ToDoDeleteResponse deleteExistingToDo(@PathVariable Long id, @RequestBody ToDoDeleteRequest request){
        return toDoService.deleteExistingToDo(id,request);
    }

}
