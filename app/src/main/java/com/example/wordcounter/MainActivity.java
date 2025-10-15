package com.example.wordcounter;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Wires UI and calls the counter class
public class MainActivity extends AppCompatActivity {

    private EditText edtInput;     // text input
    private Spinner spnMetric;     // metric selector
    private Button btnCount;       // action button
    private TextView txtResult;    // result label

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find views
        edtInput = findViewById(R.id.edtInput);
        spnMetric = findViewById(R.id.spnMetric);
        btnCount = findViewById(R.id.btnCount);
        txtResult = findViewById(R.id.txtResult);

        // Fill spinner from string-array
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.metric_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnMetric.setAdapter(adapter);

        // Handle button click
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String input = edtInput.getText() == null ? "" : edtInput.getText().toString();

                // Validate input
                if (input.trim().isEmpty()) {
                    Toast.makeText(MainActivity.this, getString(R.string.msg_empty_input), Toast.LENGTH_SHORT).show();
                    return;
                }

                // Determine metric from spinner label
                String selectedLabel = spnMetric.getSelectedItem().toString();
                MetricType type = MetricType.fromDisplayName(MainActivity.this, selectedLabel);
                if (type == null) {
                    Toast.makeText(MainActivity.this, getString(R.string.msg_unknown_metric), Toast.LENGTH_SHORT).show();
                    return;
                }

                // Count and show result
                int count = TextMetricsCounter.count(input, type);
                txtResult.setText(getString(R.string.fmt_result, selectedLabel, count));
            }
        });
    }
}
