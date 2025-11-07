package com.shree.library;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;

public class FeesActivity extends AppCompatActivity {
    private final String ADMIN_CODE = "Shree@Nitesh";
    @Override protected void onCreate(Bundle s) {
        super.onCreate(s);
        setContentView(R.layout.activity_fees);
        Toast.makeText(this, "Admin code: " + ADMIN_CODE, Toast.LENGTH_LONG).show();
    }
}
