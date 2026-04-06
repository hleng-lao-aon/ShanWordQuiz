package com.itlaolao.ShanWordGuess;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    LinearLayout selectedContainer;
    TextView scoreText, questionText;
    Button checkAnswerButton;
    Button[] buttons;

    int score = 0;

    // Quiz data (question -> syllables)
    Map<String, String[]> questions = new HashMap<>();
    String correctAnswer;
    String[] currentSyllables;
    StringBuilder selectedAnswer = new StringBuilder();
    ArrayList<String> selectedWords = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        selectedContainer = findViewById(R.id.selectedContainer);
        scoreText = findViewById(R.id.scoreText);
        questionText = findViewById(R.id.questionText);
        checkAnswerButton = findViewById(R.id.checkAnswerButton);

        buttons = new Button[] {
                findViewById(R.id.btn1),
                findViewById(R.id.btn2),
                findViewById(R.id.btn3),
                findViewById(R.id.btn4)
        };

        // Add questions
        questions.put("ယူႇတႃႇၵိၼ်", new String[]{"ယူႇ", "တႃႇ", "ၵိၼ်"});
        questions.put("ၵိၼ်တႃႇယူႇ", new String[]{"ၵိၼ်", "တႃႇ", "ယူႇ"});
        questions.put("ႁႂ်ႈယူႇလီၵိၼ်ဝၢၼ်", new String[]{"ႁႂ်ႈ", "ယူႇ","လီ","ၵိၼ်","ဝၢၼ်"});
        questions.put("ႁႂ်ႈသိူဝ်းၸႂ်မူၼ်း", new String[]{"ႁႂ်ႈ","သိူဝ်း","ၸႂ်","မူၼ်း"});
        questions.put("ယႃႈလီၵိၼ်ႁၢႆ", new String[]{"ယႃႈ","လီ","ၵိၼ်","ႁၢႆ"});
        questions.put("ၵဝ်ႁၵ်ႉမႂ်းၶႃႈဢေႃႈ", new String[]{"ၵဝ်","ႁၵ်ႉ","မႂ်း","ၶႃႈ","ဢေႃႈ"});
        questions.put("ပီးယူႇလၢႆ ပၢႆးယူႇလီ", new String[]{"ပီး","ယူႇ","လၢႆ", "ပၢႆး","ယူႇ","လီ"});
        questions.put("မေႃယႃႁႂ်ႈလီ", new String[]{"မေႃ","ယႃ","ႁႂ်ႈ","လီ"});
        questions.put("ယႃႇၵိၼ်ႁႂ်ႈပီး", new String[]{"ယႃႇ","ၵိၼ်","ႁႂ်ႈ","ပီး"});
        questions.put("ႁႂ်ႈယူႇလီမီးသႄႇလႄႇ", new String[]{"ႁႂ်ႈ","ယူႇ","လီ","မီး","သႄႇ","လႄႇ"});
        questions.put("မိူင်းတႆးလွတ်ႈလႅဝ်း", new String[]{"မိူင်း","တႆး","လွတ်ႈ","လႅဝ်း"});
        questions.put("လီဝၼ်းမိူဝ်းၼႃႈ", new String[]{"လီ","ဝၼ်း","မိူဝ်း","ၼႃႈ"});
        questions.put("လိင်းထဝ်ႈ", new String[]{"လိင်း","ထဝ်ႈ"});
        questions.put("တႃမိုဝ်း", new String[]{"တႃ","မိုဝ်း"});
        questions.put("သိူဝ်ႈသွၼ်ႉ", new String[]{"သိူဝ်ႈ","သွၼ်ႉ"});
        questions.put("ႁဵၼ်းတႃႇဝၼ်းမိူဝ်းၼႃႈ", new String[]{"ႁဵၼ်း","တႃႇ","ဝၼ်း","မိူဝ်း","ၼႃႈ"});
        questions.put("တႃႇၵဝ်တေသိူဝ်း", new String[]{"တႃႇ","ၵဝ်","တေ","သိူဝ်း"});
        questions.put("ႁဵတ်းဢၼ်မႂ်းၶႂ်ႈပဵၼ်", new String[]{"ႁဵတ်း","ဢၼ်","မႂ်း","ၶႂ်ႈ","ပဵၼ်"});
        questions.put("ႁဵတ်းယဝ်ႉၸၢင်ႇၵိၼ်", new String[]{"ႁဵတ်း","ယဝ်ႉ","ၸၢင်ႇ","ၵိၼ်"});
        questions.put("ႁူင်းႁဵၼ်းလူင်မု", new String[]{"ႁူင်း","ႁဵၼ်း","လူင်","မု"});
        questions.put("ၵဝ်တေသွၼ်မႂ်း", new String[]{"ၵဝ်","တေ","သွၼ်","မႂ်း"});
        questions.put("ၶတ်းၸႂ်တႃႇဝၼ်းမိူဝ်းၼႃႈ", new String[]{"ၶတ်း","ၸႂ်","တႃႇ","ဝၼ်း","မိူဝ်း","ၼႃႈ"});
        questions.put("ဢေးၼၢင်းမႂ်းတိုၼ်းႁၢင်ႈလီ", new String[]{"ဢေး","ၼၢင်း","မႂ်း","တိုၼ်း","ႁၢင်ႈ","လီ"});
        questions.put("ဝၼ်းယဝ်ႉဝၼ်း", new String[]{"ဝၼ်း","ယဝ်ႉ","ဝၼ်း"});
        questions.put("ဢပုမ်ႇပွတ်းပိတ်း", new String[]{"ဢ","ပုမ်ႇ","ပွတ်း","ပိတ်း"});

        loadNewQuestion();

        View.OnClickListener listener = v -> {
            Button clicked = (Button) v;
            String word = clicked.getText().toString();

            if (selectedWords.contains(word)) {
                removeWord(word);
                clicked.setAlpha(1f);
            } else {
                selectedWords.add(word);
                selectedAnswer.append(word);
                addSelectedWord(word);
                clicked.setAlpha(0.5f);
            }
        };

        for (Button btn : buttons) {
            btn.setOnClickListener(listener);
        }

        checkAnswerButton.setOnClickListener(v -> checkAnswer());
        updateScore();
    }

    private void loadNewQuestion() {
        selectedWords.clear();
        selectedAnswer.setLength(0);
        selectedContainer.removeAllViews();

        List<String> keys = new ArrayList<>(questions.keySet());
        correctAnswer = keys.get(new Random().nextInt(keys.size()));
        currentSyllables = questions.get(correctAnswer);

        // Shuffle syllables
        List<String> shuffled = new ArrayList<>();
        Collections.addAll(shuffled, currentSyllables);
        Collections.shuffle(shuffled);

        // Set buttons text
        for (int i = 0; i < buttons.length; i++) {
            if (i < shuffled.size()) {
                buttons[i].setVisibility(View.VISIBLE);
                buttons[i].setText(shuffled.get(i));
                buttons[i].setAlpha(1f);
            } else {
                buttons[i].setVisibility(View.GONE);
            }
        }

        // Show shuffled syllables at the top
        StringBuilder display = new StringBuilder();
        for (String s : shuffled) {
            display.append(s).append("   ");
        }

        questionText.setText("Rearrange these syllables: \n" + display.toString());
    }

    private void addSelectedWord(String word) {
        TextView tv = new TextView(this);
        tv.setText(word);
        tv.setTextSize(18f);
        tv.setTextColor(getResources().getColor(android.R.color.white));
        tv.setPadding(20, 10, 20, 10);
        tv.setBackgroundColor(0xFF4A5BD4); // blue like header

        tv.setOnClickListener(v -> {
            removeWord(word);
            restoreButton(word);
        });

        selectedContainer.addView(tv);
    }

    private void removeWord(String word) {
        selectedWords.remove(word);
        selectedAnswer.setLength(0);
        for (String w : selectedWords) {
            selectedAnswer.append(w);
        }

        selectedContainer.removeAllViews();
        for (String w : selectedWords) {
            addSelectedWord(w);
        }
    }

    private void restoreButton(String word) {
        for (Button btn : buttons) {
            if (btn.getText().toString().equals(word)) {
                btn.setAlpha(1f);
            }
        }
    }

    private void checkAnswer() {
        String userAnswer = selectedAnswer.toString();
        if (userAnswer.equals(correctAnswer)) {
            score++;
            showDialog(true);
        } else {
            showDialog(false);
        }
    }

    private void showDialog(boolean isCorrect) {
        BottomSheetDialog dialog = new BottomSheetDialog(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_correct, null);
        dialog.setContentView(dialogView);

        TextView topText = dialogView.findViewById(R.id.dialogMessageTop);
        TextView messageText = dialogView.findViewById(R.id.dialogMessage);
        TextView correctAnswerText = dialogView.findViewById(R.id.correctAnswerText);
        Button nextButton = dialogView.findViewById(R.id.btnNext);

        if (isCorrect) {
            topText.setText("ထုၵ်ႇယဝ်ႉၶႃႈ!");
            messageText.setText("Correct!");
            correctAnswerText.setText("");
        } else {
            topText.setText("ၽိတ်းယဝ်ႉၶႃႈ!");
            messageText.setText("Wrong!");
            correctAnswerText.setText("Correct Answer: " + correctAnswer);
        }

        nextButton.setOnClickListener(v -> {
            dialog.dismiss();
            loadNewQuestion();
            updateScore();
        });

        dialog.show();
    }

    private void updateScore() {
        scoreText.setText("Score: " + score);
    }
}