package com.example.QuizMicro.Controller;


import com.example.QuizMicro.Model.QuestionWrapper;
import com.example.QuizMicro.Model.QuizDto;
import com.example.QuizMicro.Model.Response;
import com.example.QuizMicro.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Quiz")
public class QuizCOntroller {
    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto)
    {
       return quizService.createQuiz(quizDto.getCategoryName(),quizDto.getNumq(),quizDto.getTitle());
    }

   @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQues(@PathVariable Integer id)
    {
        return quizService.getQuestion(id);
    }

  @PostMapping("/Submit/{id}")
    public ResponseEntity<Integer> sub(@PathVariable Integer id,@RequestBody List<Response> responses)
    {
        return quizService.Cal(id,responses);
    }

}
