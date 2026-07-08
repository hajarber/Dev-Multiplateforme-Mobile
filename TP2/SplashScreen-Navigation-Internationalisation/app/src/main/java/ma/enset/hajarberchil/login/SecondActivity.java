package ma.enset.hajarberchil.login;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity  extends AppCompatActivity {

        TextView username, password;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.second_activity);

            username = findViewById(R.id.usernameTextView);
            password = findViewById(R.id.passwordTextView);
            Bundle bundle = getIntent().getExtras();

            // Évite un NPE si cet écran est relancé sans les extras attendus
            // (ex: depuis "Recents" après que le système a tué le processus).
            if (bundle != null) {
                username.setText(bundle.getString("username"));
                password.setText(bundle.getString("password"));
            }
        }

        public void retour(View view) {
            // finish() plutôt que relancer une nouvelle FirstActivity : sinon chaque
            // aller-retour connexion/retour empilait indéfiniment de nouvelles instances.
            finish();
        }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(getBaseContext(), "onRestart", Toast.LENGTH_SHORT).show();
    }
    }

