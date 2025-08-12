package com.example.QuestionServiceMicro.Service;

import com.example.QuestionServiceMicro.DAO.QuestionDao;
import com.example.QuestionServiceMicro.Model.Question;
import com.example.QuestionServiceMicro.Model.QuestionWrapper;
import com.example.QuestionServiceMicro.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService{
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<List<Question>> getAll() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getCat(String category) {
        return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        return new ResponseEntity<>("success",HttpStatus.OK);
    }

    public ResponseEntity<List<Integer>> getQuestionquiz(String category, Integer numQuestion) {
        List<Integer> question=questionDao.findRandomQuestionsByCategory(category,numQuestion);
        return new ResponseEntity<>(question,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> questionId(List<Integer> questionid) {
        List<QuestionWrapper> wrappers=new ArrayList<>();
        List<Question> questions = new ArrayList<>();
        for(Integer id:questionid) {
            questions.add(questionDao.findById(id).get());
        }
        for(Question q:questions) {
            QuestionWrapper questionWrapper = new QuestionWrapper();
            questionWrapper.setId(q.getId());
            questionWrapper.setQuestionTitle(q.getQuestionTitle());
            questionWrapper.setOption1(q.getOption1());
            questionWrapper.setOption2(q.getOption2());
            questionWrapper.setOption3(q.getOption3());
            questionWrapper.setOption4(q.getOption4());
            wrappers.add(questionWrapper);
        }
        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right=0;
        for(Response response: responses)
        {
            Question question=questionDao.findById(response.getId()).get();
            if(response.getResponse().equals(question.getRightAnswer())) {
                right++;
            }
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
