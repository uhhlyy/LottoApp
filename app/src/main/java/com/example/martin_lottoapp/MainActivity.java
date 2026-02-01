package com.example.martin_lottoapp;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Integer> selectedNumbers = new ArrayList<>();
    private TextView tvUserNumbers, tvWinningNumbers, tvPrize;
    private TextView[] numberBoxes = new TextView[6];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvUserNumbers = findViewById(R.id.tvUserNumbers);
        tvWinningNumbers = findViewById(R.id.tvWinningNumbers);
        tvPrize = findViewById(R.id.tvPrize);

        numberBoxes[0] = findViewById(R.id.box1);
        numberBoxes[1] = findViewById(R.id.box2);
        numberBoxes[2] = findViewById(R.id.box3);
        numberBoxes[3] = findViewById(R.id.box4);
        numberBoxes[4] = findViewById(R.id.box5);
        numberBoxes[5] = findViewById(R.id.box6);

        findViewById(R.id.btnPlay).setOnClickListener(v -> playLotto());
        findViewById(R.id.btnReset).setOnClickListener(v -> resetLotto());

        // Initialize number buttons
        for (int i = 1; i <= 42; i++) {
            int id = getResources().getIdentifier("btn" + i, "id", getPackageName());
            MaterialButton btn = findViewById(id);
            int finalI = i;
            if (btn != null) {
                btn.setText(String.valueOf(i));
                btn.setOnClickListener(v -> handleNumberSelection(btn, finalI));
            }
        }
    }

    private void handleNumberSelection(MaterialButton btn, int number) {
        if (selectedNumbers.contains(number)) {
            selectedNumbers.remove(Integer.valueOf(number));
            btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#7E57C2")));
            btn.setTextColor(Color.WHITE);
        } else {
            if (selectedNumbers.size() >= 6) {
                Toast.makeText(this, "You can only select 6 numbers!", Toast.LENGTH_SHORT).show();
                return;
            }
            selectedNumbers.add(number);
            btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFB74D")));
            btn.setTextColor(Color.BLACK);
        }

        updateBoxes();
    }

    private void updateBoxes() {
        for (int i = 0; i < 6; i++) {
            if (i < selectedNumbers.size()) {
                numberBoxes[i].setText(String.valueOf(selectedNumbers.get(i)));
            } else {
                numberBoxes[i].setText("");
            }
        }
        tvUserNumbers.setText("Your Numbers: " + selectedNumbers.toString());
    }

    private void playLotto() {
        if (selectedNumbers.size() != 6) {
            Toast.makeText(this, "Please select 6 numbers first!", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayList<Integer> winningNumbers = Generator.generateWinningNumbers(); // Use Generator class
        int matches = countMatches(selectedNumbers, winningNumbers);
        String prize = Generator.checkPrize(selectedNumbers, winningNumbers);

        tvWinningNumbers.setText("Winning Numbers: " + winningNumbers);
        tvPrize.setText("PRIZE: " + prize + " (Matched: " + matches + ")");
    }

    // Count how many numbers match
    private int countMatches(ArrayList<Integer> userNumbers, ArrayList<Integer> winningNumbers) {
        int matches = 0;
        for (int num : userNumbers) {
            if (winningNumbers.contains(num)) matches++;
        }
        return matches;
    }

    private void resetLotto() {
        selectedNumbers.clear();
        for (int i = 1; i <= 42; i++) {
            int id = getResources().getIdentifier("btn" + i, "id", getPackageName());
            MaterialButton btn = findViewById(id);
            if (btn != null) {
                btn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#7E57C2")));
                btn.setTextColor(Color.WHITE);
            }
        }
        for (TextView box : numberBoxes) box.setText("");
        tvUserNumbers.setText("Your Numbers: 0, 0, 0, 0, 0, 0");
        tvWinningNumbers.setText("Winning Numbers: 0, 0, 0, 0, 0, 0");
        tvPrize.setText("PRIZE:");
    }
}
