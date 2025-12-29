package com.example.s72375_soalan1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {

    private EditText billAmountEditText;
    private RadioGroup tipPercentageRadioGroup;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmountEditText = findViewById(R.id.bill_amount_edit_text);
        tipPercentageRadioGroup = findViewById(R.id.tip_percentage_radio_group);
        calculateButton = findViewById(R.id.calculate_button);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTip();
            }
        });
    }

    private void calculateTip() {
        String billAmountString = billAmountEditText.getText().toString();

        if (billAmountString.isEmpty()) {
            Toast.makeText(this, "Bill amount must not be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        double billAmount = Double.parseDouble(billAmountString);

        if (billAmount <= 0) {
            Toast.makeText(this, "Bill amount must be greater than 0", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedTipPercentageId = tipPercentageRadioGroup.getCheckedRadioButtonId();

        if (selectedTipPercentageId == -1) {
            Toast.makeText(this, "A tip percentage must be selected", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton selectedRadioButton = findViewById(selectedTipPercentageId);
        String tipPercentageString = selectedRadioButton.getText().toString();
        int tipPercentage = Integer.parseInt(tipPercentageString.replace("%", ""));

        double tipAmount = billAmount * tipPercentage / 100;

        Toast.makeText(this, String.format("Tip Amount: RM%.2f", tipAmount), Toast.LENGTH_LONG).show();
    }
}
