package ma.enset.hajarberchil.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import ma.enset.hajarberchil.calculator.utils.Calculator;
import ma.enset.hajarberchil.calculator.utils.ObservableValue;

public class LandscapeActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView resultDisplay;
    private TextView expressionDisplay;
    private ObservableValue<StringBuilder> expression = new ObservableValue<>(new StringBuilder(), this::updateExpression);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landscape);
        initializeViews();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // Portrait et Landscape sont deux calculatrices différentes (simple / scientifique) :
        // on ne peut pas transférer l'état de l'une à l'autre, mais on évite au moins
        // d'empiler une nouvelle instance à chaque rotation (FLAG_ACTIVITY_CLEAR_TOP/NO_HISTORY).
        Class<?> targetActivity = newConfig.orientation == Configuration.ORIENTATION_LANDSCAPE
                ? LandscapeActivity.class
                : PortraitActivity.class;

        Intent intent = new Intent(this, targetActivity)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NO_HISTORY);
        startActivity(intent);
        finish();
    }
    public void initializeViews(){

        // Initialize TextView for display
        resultDisplay = findViewById(R.id.resultDisplay);
        expressionDisplay = findViewById(R.id.expressionDisplay);

        // Set OnClickListener for number buttons
        findViewById(R.id.btn0).setOnClickListener(this);
        findViewById(R.id.btn1).setOnClickListener(this);
        findViewById(R.id.btn2).setOnClickListener(this);
        findViewById(R.id.btn3).setOnClickListener(this);
        findViewById(R.id.btn4).setOnClickListener(this);
        findViewById(R.id.btn5).setOnClickListener(this);
        findViewById(R.id.btn6).setOnClickListener(this);
        findViewById(R.id.btn7).setOnClickListener(this);
        findViewById(R.id.btn8).setOnClickListener(this);
        findViewById(R.id.btn9).setOnClickListener(this);


//         Set OnClickListener for operation buttons
        findViewById(R.id.btnPlus).setOnClickListener(this::handleOperation);
        findViewById(R.id.btnMinus).setOnClickListener(this::handleOperation);
        findViewById(R.id.btnMultiply).setOnClickListener(this::handleOperation);
        findViewById(R.id.btnDivide).setOnClickListener(this::handleOperation);
        findViewById(R.id.btnDot).setOnClickListener(this::handleOperation);

        // Set OnClickListener for trigonometric function buttons
        findViewById(R.id.btnSin).setOnClickListener(this);
        findViewById(R.id.btnCos).setOnClickListener(this);
        findViewById(R.id.btnTan).setOnClickListener(this);
        findViewById(R.id.btnPi).setOnClickListener(this);

        // Set OnClickListener for exponential function buttons
        findViewById(R.id.btnExp).setOnClickListener(this);
        findViewById(R.id.btnLn).setOnClickListener(this);
        findViewById(R.id.btnLog).setOnClickListener(this);
        findViewById(R.id.btnSqrt).setOnClickListener(this);

        // parenthèses
        findViewById(R.id.btnLeftBracket).setOnClickListener(this::handleInput);
        findViewById(R.id.btnRightBracket).setOnClickListener(this::handleInput);

        // Contrôles
        findViewById(R.id.btnDel).setOnClickListener(this::handleSupp);
        findViewById(R.id.btnAC).setOnClickListener(this::handleClear);

        findViewById(R.id.btnAns).setOnClickListener(this::addAns);

        // Set OnClickListener for equal button
        findViewById(R.id.btnResult).setOnClickListener(this::evaluateExpression);
    }

    @Override
    public void onClick(View v) {
        expression.setValue(expression.getValue().append(((TextView)v).getText()));
    }

    public void addAns(View view){
        expression.setValue(expression.getValue().append(resultDisplay.getText()));
    }
    public void evaluateExpression(View view){
        // Handle the equal button click
        try {
            double result = Calculator.evaluate(expression.getValue().toString());
            resultDisplay.setText(Calculator.formatResult(result));
        } catch (RuntimeException e){
            // Couvre à la fois une expression mal formée (IllegalArgumentException)
            // et une division par zéro (ArithmeticException), qui plantait l'app avant.
            resultDisplay.setText("Error");
        }
    }

    public void handleOperation(View view){
        String input = expressionDisplay.getText().toString();
        if(input.length() > 0 && Calculator.isOperator(input.charAt(input.length() - 1))){
            input = input.substring(0, input.length() - 1) ;
        }
        input += ((TextView)view).getText();
        expression.setValue(new StringBuilder(input));
    }


    public void handleInput(View view){
        expression.setValue(expression.getValue().append(((TextView)view).getText()));
    }

    public void handleSupp(View view){
        // Handle the delete button click
        if(expression.getValue().length() > 0){
            expression.setValue(expression.getValue().deleteCharAt(expression.getValue().length() - 1));
        }
    }

    public void handleClear(View view){
        // Handle the clear button click
        expression.setValue(new StringBuilder());
    }

    public void updateExpression(){
        // Update the expression
        expressionDisplay.setText(expression.getValue());
    }



}