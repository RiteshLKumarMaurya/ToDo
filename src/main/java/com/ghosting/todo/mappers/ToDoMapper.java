package com.ghosting.todo.mappers;

import com.ghosting.todo.dtos.request.ToDoCreateRequest;
import com.ghosting.todo.dtos.response.ToDoCreateResponse;
import com.ghosting.todo.dtos.response.ToDoSelectResponse;
import com.ghosting.todo.entity.ToDo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ToDoMapper {

    //declare all of the methods we need to be do the stuff with those

    //convert the entity to the resposne

    //convert the create request to the entity
    public ToDo mapCreateRequestToEntity(ToDoCreateRequest request);

    //convert the list of the ToDo into the list of the Select Resposne
    public List<ToDoSelectResponse> mapToListOfSelectResponseFromListOfEntity(List<ToDo> toDos);

    //from the dto to the response
    public ToDoSelectResponse mapToSelectResponseFromEntity(ToDo toDo);



}
