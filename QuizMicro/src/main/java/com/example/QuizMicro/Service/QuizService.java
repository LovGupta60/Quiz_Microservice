package com.example.QuizMicro.Service;


import com.example.QuizMicro.DAO.QuizDao;
import com.example.QuizMicro.Feign.Quizinterface;
import com.example.QuizMicro.Model.QuestionWrapper;
import com.example.QuizMicro.Model.Quiz;
import com.example.QuizMicro.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;
    @Autowired
    Quizinterface quizinterface;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Integer> question=quizinterface.getQuestionQuiz(category, numQ).getBody();
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionList(question);
        quizDao.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

     public ResponseEntity<List<QuestionWrapper>> getQuestion(Integer id) {
        Quiz quiz=quizDao.findById(id).get();
        List<Integer> ques=quiz.getQuestionList();
         ResponseEntity<List<QuestionWrapper>> questionWrappers=quizinterface.getQuestionId(ques);
        return questionWrappers;
    }

    public ResponseEntity<Integer> Cal(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score=quizinterface.getScore(responses);
        return score;
    }
}
