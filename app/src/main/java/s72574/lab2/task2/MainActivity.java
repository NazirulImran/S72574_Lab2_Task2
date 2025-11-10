package s72574.lab2.task2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    // Declare UI elements
    private ImageView imgLogo, imgGender, imgCountry;
    private EditText edtName;
    private RadioGroup rgGender;
    private RadioButton rbMale, rbFemale;
    private CheckBox cbNewsletter;
    private Switch switchNotify;
    private Spinner spnCountry;
    private Button btnSubmit;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        imgLogo = findViewById(R.id.imgLogo); // top app logo (never changes)
        imgGender = findViewById(R.id.imgGender); // changes with gender
        imgCountry = findViewById(R.id.imgCountry); // shows country flag
        edtName = findViewById(R.id.edtName);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        cbNewsletter = findViewById(R.id.cbNewsletter);
        switchNotify = findViewById(R.id.switchNotify);
        spnCountry = findViewById(R.id.spnCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        txtResult = findViewById(R.id.txtResult);

        // Setup spinner adapter for countries
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.countries,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnCountry.setAdapter(adapter);
        spnCountry.setVisibility(View.GONE); // hide by default

        // Disable submit until name >= 3 characters
        btnSubmit.setEnabled(false);
        edtName.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                btnSubmit.setEnabled(s.length() >= 3);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Set default gender to Male
        rbMale.setChecked(true);
        imgGender.setImageResource(R.drawable.ic_male);

        // Change gender image based on selection
        rgGender.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbMale) imgGender.setImageResource(R.drawable.ic_male);
            else if (checkedId == R.id.rbFemale) imgGender.setImageResource(R.drawable.ic_female);
        });

        // Show spinner only if newsletter is checked
        cbNewsletter.setOnCheckedChangeListener((buttonView, isChecked) -> {
            spnCountry.setVisibility(isChecked ? View.VISIBLE : View.GONE);
        });

        // Update country flag when spinner selection changes
        spnCountry.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String country = parent.getItemAtPosition(position).toString();
                switch (country) {
                    case "Malaysia": imgCountry.setImageResource(R.drawable.flag_malaysia); break;
                    case "Indonesia": imgCountry.setImageResource(R.drawable.flag_indonesia); break;
                    case "Singapore": imgCountry.setImageResource(R.drawable.flag_singapore); break;
                    case "Thailand": imgCountry.setImageResource(R.drawable.flag_thailand); break;
                    case "Brunei": imgCountry.setImageResource(R.drawable.flag_brunei); break;
                    default: imgCountry.setImageResource(R.drawable.ic_placeholder);
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Submit button click
        btnSubmit.setOnClickListener(v -> handleSubmit());
    }

    // Handle Submit click
    private void handleSubmit() {
        String name = edtName.getText().toString().trim();

        // Show toast if no gender selected
        int selectedId = rgGender.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select your gender!", Toast.LENGTH_SHORT).show();
            return;
        }

        String gender = (selectedId == R.id.rbMale) ? "Male" : "Female";
        boolean newsletter = cbNewsletter.isChecked();
        boolean notify = switchNotify.isChecked();
        String country = newsletter ? spnCountry.getSelectedItem().toString() : "Not selected";

        // Summary displayed in TextView
        String summary = "Name: " + name +
                "\nGender: " + gender +
                "\nCountry: " + country +
                "\nNewsletter: " + (newsletter ? "Yes" : "No") +
                "\nNotifications: " + (notify ? "On" : "Off");

        txtResult.setText(summary);
        Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show();
    }
}
