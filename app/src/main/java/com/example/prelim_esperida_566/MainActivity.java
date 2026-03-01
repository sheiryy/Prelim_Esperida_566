package com.example.prelim_esperida_566;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.graphics.Insets;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // variables
        EditText Name, YrsExp, MonSalary, MonSales;
        EditText Rate, TotalCom, NetPay;
        Button Compute, Clear, Exit;

        // Find views by xml id
        Name = findViewById(R.id.edtName);
        YrsExp = findViewById(R.id.edtExperience);
        MonSalary = findViewById(R.id.edtSalary);
        MonSales = findViewById(R.id.edtSales);
        Rate = findViewById(R.id.edtRate);
        TotalCom = findViewById(R.id.edtTotalCommission);
        NetPay = findViewById(R.id.edtNetpay);
        Compute = findViewById(R.id.btnCompute);
        Clear = findViewById(R.id.btnClear);
        Exit = findViewById(R.id.btnExit);

        // When "Compute" button is clicked
        Compute.setOnClickListener(view -> {

            // Check if the user left some important fields empty to avoid errors
            if (YrsExp.getText().toString().isEmpty() ||
                    MonSalary.getText().toString().isEmpty() ||
                    MonSales.getText().toString().isEmpty()) {

                // a message asking user to fill all the fields
                Toast.makeText(MainActivity.this,
                        "Please fill in all required fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Get the numbers from the text boxes and turn them into numbers
            int years = Integer.parseInt(YrsExp.getText().toString());
            double salary = Double.parseDouble(MonSalary.getText().toString());
            double sales = Double.parseDouble(MonSales.getText().toString());

            double rate; // This will hold the commission percentage

            // Decide the commission rate based on years of experience
            if (years <= 2) {
                rate = 0.03; // 3% commission for 0-2 years.
            } else if (years <= 5) {
                rate = 0.05; // 5% commission for 3-5 years.
            } else {
                rate = 0.06; // 6% commission for over 5 years.
            }

            double commission = sales * rate;
            double netPay = salary + commission;

            Rate.setText(String.format("%s%%", rate * 100)); // Show the rate as a percentage
            TotalCom.setText(String.format("%.2f", commission)); // Show the total commission with 2 decimal places
            NetPay.setText(String.format("%.2f", netPay)); // Show the total money the agent gets
        });

        // When the user clicks "Clear", erase all the fields
        Clear.setOnClickListener(view -> {
            Name.setText("");
            YrsExp.setText("");
            MonSalary.setText("");
            MonSales.setText("");
            Rate.setText("");
            TotalCom.setText("");
            NetPay.setText("");
        });

        // When the user clicks "Exit", close the app
        Exit.setOnClickListener(view -> finish());
    }
}