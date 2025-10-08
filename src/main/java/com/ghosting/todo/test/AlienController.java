package com.ghosting.todo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AlienController {

    private final AlienMapper alienMapper;

    //execute
    @PostMapping("/execute-alien-mapping")
    public String execute(@RequestBody Alien alien){
        AlienSimpleResponse res=alienMapper.toSimpleResponseDto(alien);
        //now print this
        System.out.println(res);
        return "DONE".concat(res.toString());
    }

}
