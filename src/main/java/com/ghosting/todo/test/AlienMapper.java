package com.ghosting.todo.test;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlienMapper {

    //define all of the methods

    // convert from the alien to the simple response dto

    public AlienSimpleResponse toSimpleResponseDto(Alien alien);

}
