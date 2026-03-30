package com.monoMicro.quizapp.service;

import com.monoMicro.quizapp.dao.QuestionDao;
import com.monoMicro.quizapp.dao.QuizDao;
import com.monoMicro.quizapp.model.Question;
import com.monoMicro.quizapp.model.QuestionWrapper;
import com.monoMicro.quizapp.model.Quiz;
import com.monoMicro.quizapp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        try{
            List<Question> list = questionDao.findRandomQuestionByCategory(category, numQ);
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(list);
            quizDao.save(quiz);
            return new ResponseEntity<>("Quiz created successfully", HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>("Unable to create Quiz", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(Integer id) {
        try{
            Optional<Quiz> quiz = quizDao.findById(id);
            List<Question> questionFromDB = quiz.get().getQuestions();
            List<QuestionWrapper> questionsForUser = new ArrayList<>();
            for(Question question : questionFromDB){
                questionsForUser.add(new QuestionWrapper(question.getId(), question.getOptionD(), question.getOptionC(), question.getOptionB(), question.getOptionA(), question.getQuestionTitle()));
            }
            return new ResponseEntity<>(questionsForUser,HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<QuestionWrapper>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        try{
            int count = 0;
            Quiz quiz = quizDao.findById(id).get();
            List<Question> questions = quiz.getQuestions();
            int i = 0;
            for(Response everyResponse : responses){
                if(everyResponse.getRes().equals(questions.get(i).getRightAnswer())) count++;
                i++;
            }
            return new ResponseEntity<Integer>(count,HttpStatus.ACCEPTED);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<Integer>(0, HttpStatus.NOT_ACCEPTABLE);
    }
}
