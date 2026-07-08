package ma.enset.hajarberchil.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import ma.enset.hajarberchil.calculator.utils.Calculator;

public class PortraitActivity extends AppCompatActivity {
    private TextView display;
    private String currentInput = "";
    private double operand1 = 0;
    private String operator = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portrait);

        display = findViewById(R.id.display);
        // Astuce non documentée dans l'UI : appui long sur l'écran pour rejouer
        // la démo Click/LongClick de l'Activité n°1 du support de cours.
        display.setOnLongClickListener(v -> {
            startActivity(new Intent(this, ClickLongClickActivity.class));
            return true;
        });
    }

    public void onNumberClick(View view) {
        // Handle number button click
        String value = ((TextView) view).getText().toString();
        currentInput += value;
        updateDisplay();
    }

    public void onOperatorClick(View view) {
        // Handle operator button click.
        // Si aucun chiffre n'a encore été saisi (ex: appui sur un opérateur juste après
        // le lancement ou juste après un autre opérateur), on se contente de changer
        // l'opérateur sélectionné au lieu de planter sur un parseDouble("").
        if (!currentInput.isEmpty()) {
            operand1 = Double.parseDouble(currentInput);
            currentInput = "";
        }
        operator = ((TextView) view).getText().toString();
    }

    public void onChangeSign(View view) {
        // Handle change sign button click
        if (!currentInput.isEmpty()) {
            double currentValue = Double.parseDouble(currentInput);
            currentValue = -currentValue;
            currentInput = String.valueOf(currentValue);
            updateDisplay();
        }
    }

    public void onEqualsClick(View view) {
        // Handle equals button click
        if (!currentInput.isEmpty()) {
            double operand2 = Double.parseDouble(currentInput);
            double result = performOperation(operand1, operand2, operator);
            currentInput = Calculator.formatResult(result);
            updateDisplay();
        }
    }

    public void onPercentageClick(View view) {
        // Handle percentage button click
        if (!currentInput.isEmpty()) {
            double currentValue = Double.parseDouble(currentInput);
            currentValue = currentValue / 100.0;
            currentInput = String.valueOf(currentValue);
            updateDisplay();
        }
    }

    public void onClearClick(View view) {
        // Handle clear button click
        currentInput = "";
        operand1 = 0;
        operator = "";
        updateDisplay();
    }

    private double performOperation(double operand1, double operand2, String operator) {
        // Perform the calculation based on the operator
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "x":
                return operand1 * operand2;
            case "/":
                if (operand2 != 0) {
                    return operand1 / operand2;
                } else {
                    // Handle division by zero
                    return Double.NaN;
                }
            default:
                return Double.NaN;
        }
    }

    private void updateDisplay() {
        // Update the display with the current input
        display.setText(currentInput);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // Portrait (simple) et Landscape (scientifique) sont deux calculatrices différentes :
        // on ne peut pas transférer le calcul en cours de l'une à l'autre, mais les flags
        // ci-dessous évitent au moins d'empiler une nouvelle instance à chaque rotation.
        Class<?> targetActivity = newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE
                ? LandscapeActivity.class
                : PortraitActivity.class;

        Intent intent = new Intent(this, targetActivity)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NO_HISTORY);
        startActivity(intent);
        finish();
    }

}