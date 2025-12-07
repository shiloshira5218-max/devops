package com.example.devops.controller;

import com.example.devops.student.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hello")
public class Controller {

    @RequestMapping(value = "/world", method = RequestMethod.GET)
    public ResponseEntity<?> world(){
        return new ResponseEntity<>("Hello World!", HttpStatus.OK);
    }
    @RequestMapping(value = "/java", method = RequestMethod.GET)
    public ResponseEntity<?> java(){
        return new ResponseEntity<>("Hello java!", HttpStatus.OK);
    }
    Student student=new Student();

    @RequestMapping(value = "/student", method = RequestMethod.GET)
    public ResponseEntity<?> student(){
        return new ResponseEntity<>("hello my name is "+student.getName()+" and imy age is "+student.getAge(), HttpStatus.OK);
    }

}
