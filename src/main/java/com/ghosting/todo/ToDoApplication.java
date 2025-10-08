package com.ghosting.todo;

import com.ghosting.todo.test.Alien;
import com.ghosting.todo.test.AlienController;
import com.ghosting.todo.test.AlienMapper;
import com.ghosting.todo.test.AlienSimpleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ToDoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ToDoApplication.class, args);
	}

}
