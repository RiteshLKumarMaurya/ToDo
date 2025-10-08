package com.ghosting.todo.repository;

import com.ghosting.todo.entity.ToDo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ToDoRepository extends JpaRepository<ToDo,Long> {

    //just existance check
    public boolean existsById(Long id);

}
