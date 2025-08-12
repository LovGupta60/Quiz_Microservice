package com.example.QuestionServiceMicro.Controller;


import com.example.QuestionServiceMicro.Model.Question;
import com.example.QuestionServiceMicro.Model.QuestionWrapper;
import com.example.QuestionServiceMicro.Model.Response;
import com.example.QuestionServiceMicro.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    QuestionService questionService;
    @GetMapping("/allQuestion")
    public ResponseEntity<List<Question>> getAll()
    {
        return questionService.getAll();
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getByCategory(@PathVariable String category)
    {
        return questionService.getCat(category);
    }

    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question)
    {
        return questionService.addQuestion(question);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionQuiz(@RequestParam String category,@RequestParam Integer numQuestion)
    {
        return questionService.getQuestionquiz(category,numQuestion);
    }

    @PostMapping("/getQuestion")
    public ResponseEntity<List<QuestionWrapper>>getQuestionId(@RequestBody List<Integer> questionid)
    {
        return questionService.questionId(questionid);
    }

    @PostMapping("/Score")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses)
    {
        return questionService.getScore(responses);
    }
}
