package com.medcine.madicinemanagementsystem;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.medcine.madicinemanagementsystem.database.DatabaseHelper;
import com.medcine.madicinemanagementsystem.model.Medicine;

public class AddEditMedicineActivity extends AppCompatActivity {

    private TextInputEditText etName, etDosage, etQuantity, etExpiry, etCategory;
    private MaterialButton btnSave;
    private DatabaseHelper dbHelper;
    private long medicineId = -1;
    private String remoteId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_medicine);

        dbHelper = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etDosage = findViewById(R.id.etDosage);
        etQuantity = findViewById(R.id.etQuantity);
        etExpiry = findViewById(R.id.etExpiry);
        etCategory = findViewById(R.id.etCategory);
        btnSave = findViewById(R.id.btnSave);

        if (getIntent().hasExtra("medicine")) {
            Medicine medicine = (Medicine) getIntent().getSerializableExtra("medicine");
            if (medicine != null) {
                medicineId = medicine.getId();
                remoteId = medicine.getRemoteId();
                etName.setText(medicine.getName());
                etDosage.setText(medicine.getDosage());
                etQuantity.setText(String.valueOf(medicine.getQuantity()));
                etExpiry.setText(medicine.getExpiryDate());
                etCategory.setText(medicine.getCategory());
                setTitle("Edit Medicine");
            }
        } else {
            setTitle("Add Medicine");
        }

        btnSave.setOnClickListener(v -> saveMedicine());
    }

    private void saveMedicine() {
        String name = etName.getText() != null ? etName.getText().toString().trim() : "";
        String dosage = etDosage.getText() != null ? etDosage.getText().toString().trim() : "";
        String qtyStr = etQuantity.getText() != null ? etQuantity.getText().toString().trim() : "";
        String expiry = etExpiry.getText() != null ? etExpiry.getText().toString().trim() : "";
        String category = etCategory.getText() != null ? etCategory.getText().toString().trim() : "";

        if (name.isEmpty()) {
            etName.setError("Name is required");
            return;
        }

        int quantity = 0;
        try {
            if (!qtyStr.isEmpty()) {
                quantity = Integer.parseInt(qtyStr);
            }
        } catch (NumberFormatException e) {
            quantity = 0;
        }

        if (medicineId == -1) {
            Medicine newMedicine = new Medicine(name, dosage, quantity, expiry, category);
            dbHelper.addMedicine(newMedicine);
            Toast.makeText(this, "Medicine Added", Toast.LENGTH_SHORT).show();
        } else {
            Medicine updatedMedicine = new Medicine(medicineId, name, dosage, quantity, expiry, category, remoteId, 0); // sync status 0 = pending
            dbHelper.updateMedicine(updatedMedicine);
            Toast.makeText(this, "Medicine Updated", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
