package ma.enset.hajarberchil.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FirstActivity extends AppCompatActivity{
        EditText username, password;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.first_activity);
            username = findViewById(R.id.usernameTextView);
            password = findViewById(R.id.passwordTextView);

            // Astuce non documentée dans l'UI : appui long sur le logo pour rejouer
            // la démo Click/LongClick de l'Activité n°1 du support de cours.
            findViewById(R.id.imageView).setOnLongClickListener(v -> {
                startActivity(new Intent(this, ClickLongClickActivity.class));
                return true;
            });
        }

        public void envoyer(View view) {
            Intent intent = new Intent(this, SecondActivity.class);
            String usernameString = username.getText().toString().trim();
            String passwordString = password.getText().toString().trim();
            if (usernameString.isEmpty() || passwordString.isEmpty()) {
                Toast.makeText(this, getResources().getString(R.string.fillin), Toast.LENGTH_LONG).show();
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("username", usernameString);
                bundle.putString("password", passwordString);
                intent.putExtras(bundle);

                // Pas de finish() ici : on garde FirstActivity dans la pile pour que
                // le bouton "Retour" de SecondActivity y revienne naturellement au
                // lieu de recréer une nouvelle instance à chaque aller-retour.
                startActivity(intent);
            }
        }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(getBaseContext(), "onRestart", Toast.LENGTH_SHORT).show();
    }
    }

