package com.example.quizapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView questionText;
    RadioGroup optionsGroup;
    RadioButton option1, option2, option3, option4;
    Button nextBtn;

    ArrayList<Question> questionList;
    int index = 0;
    int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextBtn = findViewById(R.id.nextBtn);

        nextBtn.setText(getString(R.string.next_button));

        loadQuestionsFromXML();
        setQuestion();

        nextBtn.setOnClickListener(v -> {

            if (optionsGroup.getCheckedRadioButtonId() == -1) {
                Toast.makeText(MainActivity.this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedOption = optionsGroup.indexOfChild(
                    findViewById(optionsGroup.getCheckedRadioButtonId())
            );

            if (selectedOption == questionList.get(index).correctAnswer) {
                score++;
            }

            index++;

            if (index < questionList.size()) {
                setQuestion();
            } else {
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("score", score);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestionsFromXML() {
        questionList = new ArrayList<>();

        // Question 1
        questionList.add(
                new Question(
                        getString(R.string.q1),
                        new String[]{
                                getString(R.string.q1_op1),
                                getString(R.string.q1_op2),
                                getString(R.string.q1_op3),
                                getString(R.string.q1_op4)
                        },
                        1 // correct option index
                )
        );

        // Question 2
        questionList.add(
                new Question(
                        getString(R.string.q2),
                        new String[]{
                                getString(R.string.q2_op1),
                                getString(R.string.q2_op2),
                                getString(R.string.q2_op3),
                                getString(R.string.q2_op4)
                        },
                        1
                )
        );

        // Question 3
        questionList.add(
                new Question(
                        getString(R.string.q3),
                        new String[]{
                                getString(R.string.q3_op1),
                                getString(R.string.q3_op2),
                                getString(R.string.q3_op3),
                                getString(R.string.q3_op4)
                        },
                        2
                )
        );

        // Question 4
        questionList.add(
                new Question(
                        getString(R.string.q4),
                        new String[]{
                                getString(R.string.q4_op1),
                                getString(R.string.q4_op2),
                                getString(R.string.q4_op3),
                                getString(R.string.q4_op4)
                        },
                        2
                )
        );

        // Question 5
        questionList.add(
                new Question(
                        getString(R.string.q5),
                        new String[]{
                                getString(R.string.q5_op1),
                                getString(R.string.q5_op2),
                                getString(R.string.q5_op3),
                                getString(R.string.q5_op4)
                        },
                        1
                )
        );

        // Question 6
        questionList.add(
                new Question(
                        getString(R.string.q6),
                        new String[]{
                                getString(R.string.q6_op1),
                                getString(R.string.q6_op2),
                                getString(R.string.q6_op3),
                                getString(R.string.q6_op4)
                        },
                        1
                )
        );

        // Question 7
        questionList.add(
                new Question(
                        getString(R.string.q7),
                        new String[]{
                                getString(R.string.q7_op1),
                                getString(R.string.q7_op2),
                                getString(R.string.q7_op3),
                                getString(R.string.q7_op4)
                        },
                        1
                )
        );

        // Question 8
        questionList.add(
                new Question(
                        getString(R.string.q8),
                        new String[]{
                                getString(R.string.q8_op1),
                                getString(R.string.q8_op2),
                                getString(R.string.q8_op3),
                                getString(R.string.q8_op4)
                        },
                        2
                )
        );

        // Question 9
        questionList.add(
                new Question(
                        getString(R.string.q9),
                        new String[]{
                                getString(R.string.q9_op1),
                                getString(R.string.q9_op2),
                                getString(R.string.q9_op3),
                                getString(R.string.q9_op4)
                        },
                        2
                )
        );

        // Question 10
        questionList.add(
                new Question(
                        getString(R.string.q10),
                        new String[]{
                                getString(R.string.q10_op1),
                                getString(R.string.q10_op2),
                                getString(R.string.q10_op3),
                                getString(R.string.q10_op4)
                        },
                        0
                )
        );

        // Question 11
        questionList.add(
                new Question(
                        getString(R.string.q11),
                        new String[]{
                                getString(R.string.q11_op1),
                                getString(R.string.q11_op2),
                                getString(R.string.q11_op3),
                                getString(R.string.q11_op4)
                        },
                        2
                )
        );

        // Question 12
        questionList.add(
                new Question(
                        getString(R.string.q12),
                        new String[]{
                                getString(R.string.q12_op1),
                                getString(R.string.q12_op2),
                                getString(R.string.q12_op3),
                                getString(R.string.q12_op4)
                        },
                        2
                )
        );

        // Question 13
        questionList.add(
                new Question(
                        getString(R.string.q13),
                        new String[]{
                                getString(R.string.q13_op1),
                                getString(R.string.q13_op2),
                                getString(R.string.q13_op3),
                                getString(R.string.q13_op4)
                        },
                        1
                )
        );

        // Question 14
        questionList.add(
                new Question(
                        getString(R.string.q14),
                        new String[]{
                                getString(R.string.q14_op1),
                                getString(R.string.q14_op2),
                                getString(R.string.q14_op3),
                                getString(R.string.q14_op4)
                        },
                        1
                )
        );
    }

    private void setQuestion() {
        optionsGroup.clearCheck();

        Question q = questionList.get(index);
        questionText.setText(q.question);
        option1.setText(q.options[0]);
        option2.setText(q.options[1]);
        option3.setText(q.options[2]);
        option4.setText(q.options[3]);
    }
}
