//package com.example.myapplication2;
//
//import android.os.Bundle;
//import android.os.Handler;
//import android.view.View;
//import android.widget.Button;
//import android.widget.Toast;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.core.graphics.Insets;
//import androidx.core.view.ViewCompat;
//import androidx.core.view.WindowInsetsCompat;
//
//public class MainActivity extends AppCompatActivity {
//    Button b1, b2, b3, b4, b5, b6, b7, b8, b9;
//    int flag = 0;
//    int count=0;
//    String b11,b22,b33,b44,b55,b66,b77,b88,b99;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        init();
//    }
//
//    public void init() {
//        b1 = findViewById(R.id.b1);
//        b2 = findViewById(R.id.b2);
//        b3 = findViewById(R.id.b3);
//        b4 = findViewById(R.id.b4);
//        b5 = findViewById(R.id.b5);
//        b6 = findViewById(R.id.b6);
//        b7 = findViewById(R.id.b7);
//        b8 = findViewById(R.id.b8);
//        b9 = findViewById(R.id.b9);
//    }
//
//    public void start(View view) {
//           Button bCurrent =(Button) view;
//           if(flag==0){
//               bCurrent.setText("X");
//               flag =1;
//           }
//           else {
//               bCurrent.setText("O");
//               flag =0;
//           }
//           if (count>4)
//           {
//
//               b11 = b1.getText().toString();
//               b22 = b2.getText().toString();
//               b33 = b3.getText().toString();
//               b44 = b4.getText().toString();
//               b55 = b5.getText().toString();
//               b66 = b6.getText().toString();
//               b77 = b7.getText().toString();
//               b88 = b8.getText().toString();
//               b99 = b9.getText().toString();
//
//           }
//           if (b1.equals(b2) && b2.equals(b3) && !b1.equals("") )
//           {
//               Toast.makeText(this, "Winner is "+b1, Toast.LENGTH_SHORT).show();
//               reset();
//           }
//           else if(b4.equals(b4) && b5.equals(b6) && !b4.equals(""))
//           {
//               Toast.makeText(this, "Winner is "+b4, Toast.LENGTH_SHORT).show();
//               reset();
//           }
//           else if(b7.equals(b8) && b8.equals(b9) && !b7.equals(""))
//           {
//               Toast.makeText(this, "Winner is "+b7, Toast.LENGTH_SHORT).show();
//               reset();
//           }
//           else if (b1.equals(b4) && b4.equals(b7) && !b1.equals("")) {
//               Toast.makeText(this, "Winner is "+b1, Toast.LENGTH_SHORT).show();
//               reset();
//           }
//           else if (b2.equals(b5) && b5.equals(b8) && !b2.equals("")) {
//               Toast.makeText(this, "Winner is "+b2, Toast.LENGTH_SHORT).show();
//               reset();
//           } else if (b3.equals(b6) && b6.equals(b9) && !b3.equals("")) {
//               Toast.makeText(this, "Winner is "+b3, Toast.LENGTH_SHORT).show();
//               reset();
//           } else if (b1.equals(b5) && b5.equals(b9) && !b1.equals("")) {
//               Toast.makeText(this, "Winner is "+b1, Toast.LENGTH_SHORT).show();
//               reset();
//           }
//           else if (b3.equals(b5) && b5.equals(b7) && !b3.equals("")){
//               Toast.makeText(this, "Winner is "+b3, Toast.LENGTH_SHORT).show();
//               reset();
//           } else if (!b11.equals("") && !b22.equals("") && !b33.equals("")
//           && !b44.equals("") && !b55.equals("") && !b66.equals("")
//           && !b77.equals("") && !b88.equals("") && !b99.equals("")) {
//               Toast.makeText(this, "Match Draw", Toast.LENGTH_SHORT).show();
//               reset();
//           }
//else if (count==9){
//           Toast.makeText(this, "Match Draw", Toast.LENGTH_SHORT).show();
//         }
//        count ++;
//    }
//    private void reset()
//    {
//
//                b1.setText("");
//                b2.setText("");
//                b3.setText("");
//                b4.setText("");
//                b5.setText("");
//                b6.setText("");
//                b7.setText("");
//                b8.setText("");
//                b9.setText("");
//
//
//    }
//
//    }

package com.example.myapplication2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button b1, b2, b3, b4, b5, b6, b7, b8, b9;
    int flag = 0; // 0 = X's turn, 1 = O's turn
    int count = 0; // total moves

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        init();
    }

    private void init() {
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        b4 = findViewById(R.id.b4);
        b5 = findViewById(R.id.b5);
        b6 = findViewById(R.id.b6);
        b7 = findViewById(R.id.b7);
        b8 = findViewById(R.id.b8);
        b9 = findViewById(R.id.b9);
    }

    public void start(View view) {
        Button bCurrent = (Button) view;

        // Prevent overwriting a move
        if (!bCurrent.getText().toString().equals("")) {
            return;
        }

        // Set X or O
        if (flag == 0) {
            bCurrent.setText("X");
            flag = 1;
        } else {
            bCurrent.setText("O");
            flag = 0;
        }

        count++;

        // Get current values
        String b11 = b1.getText().toString();
        String b22 = b2.getText().toString();
        String b33 = b3.getText().toString();
        String b44 = b4.getText().toString();
        String b55 = b5.getText().toString();
        String b66 = b6.getText().toString();
        String b77 = b7.getText().toString();
        String b88 = b8.getText().toString();
        String b99 = b9.getText().toString();

        // Check rows
        if (b11.equals(b22) && b22.equals(b33) && !b11.equals("")) {
            showWinner(b11);
        } else if (b44.equals(b55) && b55.equals(b66) && !b44.equals("")) {
            showWinner(b44);
        } else if (b77.equals(b88) && b88.equals(b99) && !b77.equals("")) {
            showWinner(b77);
        }
        // Check columns
        else if (b11.equals(b44) && b44.equals(b77) && !b11.equals("")) {
            showWinner(b11);
        } else if (b22.equals(b55) && b55.equals(b88) && !b22.equals("")) {
            showWinner(b22);
        } else if (b33.equals(b66) && b66.equals(b99) && !b33.equals("")) {
            showWinner(b33);
        }
        // Check diagonals
        else if (b11.equals(b55) && b55.equals(b99) && !b11.equals("")) {
            showWinner(b11);
        } else if (b33.equals(b55) && b55.equals(b77) && !b33.equals("")) {
            showWinner(b33);
        }
        // Draw check
        else if (count == 9) {
            Toast.makeText(this, "Match Draw", Toast.LENGTH_SHORT).show();
            reset();
        }
    }

    private void showWinner(String winner) {
        Toast.makeText(this, "Winner is " + winner, Toast.LENGTH_SHORT).show();
        reset();
    }

    private void reset() {
        b1.setText("");
        b2.setText("");
        b3.setText("");
        b4.setText("");
        b5.setText("");
        b6.setText("");
        b7.setText("");
        b8.setText("");
        b9.setText("");

        flag = 0;
        count = 0;
    }
}






























































































































































