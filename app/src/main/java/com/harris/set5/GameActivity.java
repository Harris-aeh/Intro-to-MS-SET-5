package com.harris.set5;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GameActivity extends AppCompatActivity {

    public static final String EXTRA_RESUME = "resume";
    public static final String EXTRA_ROW    = "row";
    public static final String EXTRA_COL    = "col";

    private int currentRow;
    private int currentCol;

    private Button btnUp, btnDown, btnLeft, btnRight;
    private TextView textCoords;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        btnUp      = findViewById(R.id.btnUp);
        btnDown    = findViewById(R.id.btnDown);
        btnLeft    = findViewById(R.id.btnLeft);
        btnRight   = findViewById(R.id.btnRight);
        textCoords = findViewById(R.id.textCoords);

        boolean resume = getIntent().getBooleanExtra(EXTRA_RESUME, false);

        if (resume) {
            currentRow = getIntent().getIntExtra(EXTRA_ROW, -1);
            currentCol = getIntent().getIntExtra(EXTRA_COL, -1);
            if (currentRow < 0) {
                int[] start = Maze.findStart();
                currentRow = start[0];
                currentCol = start[1];
            }
        } else {
            int[] start = Maze.findStart();
            currentRow = start[0];
            currentCol = start[1];
        }

        btnLeft.setOnClickListener(v  -> tryMove(Maze.DOOR_LEFT));
        btnRight.setOnClickListener(v -> tryMove(Maze.DOOR_RIGHT));
        btnUp.setOnClickListener(v    -> tryMove(Maze.DOOR_UP));
        btnDown.setOnClickListener(v  -> tryMove(Maze.DOOR_DOWN));

        updateUI();
    }

    private void tryMove(int direction) {
        if (!Maze.canMove(currentRow, currentCol, direction)) return;

        switch (direction) {
            case Maze.DOOR_LEFT:  currentCol--; break;
            case Maze.DOOR_RIGHT: currentCol++; break;
            case Maze.DOOR_UP:    currentRow--; break;
            case Maze.DOOR_DOWN:  currentRow++; break;
        }

        if (Maze.isEndRoom(currentRow, currentCol)) {
            openResultScreen();
            return;
        }

        updateUI();
    }

    private void updateUI() {
        // Show row/col as chamber coordinates
        textCoords.setText("[" + currentRow + "][" + currentCol + "]");
        updateButton(btnLeft,  Maze.DOOR_LEFT);
        updateButton(btnRight, Maze.DOOR_RIGHT);
        updateButton(btnUp,    Maze.DOOR_UP);
        updateButton(btnDown,  Maze.DOOR_DOWN);
    }

    private void updateButton(Button btn, int direction) {
        boolean allowed = Maze.canMove(currentRow, currentCol, direction);
        btn.setEnabled(allowed);
        // Swap drawable: amber glow for open doors, stone-dark for blocked
        btn.setBackgroundResource(allowed ? R.drawable.door_open : R.drawable.door_blocked);
        btn.setTextColor(getResources().getColor(
                allowed ? R.color.text_primary : R.color.door_blocked_text, getTheme()));
    }

    private void openResultScreen() {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(EXTRA_ROW, currentRow);
        intent.putExtra(EXTRA_COL, currentCol);
        startActivity(intent);
        finish();
    }
}
