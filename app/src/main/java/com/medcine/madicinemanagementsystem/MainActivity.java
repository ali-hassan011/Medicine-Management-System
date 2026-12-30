package com.medcine.madicinemanagementsystem;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.medcine.madicinemanagementsystem.adapter.MedicineAdapter;
import com.medcine.madicinemanagementsystem.api.MedicineApiModel;
import com.medcine.madicinemanagementsystem.api.MedicineApiService;
import com.medcine.madicinemanagementsystem.api.RetrofitClient;
import com.medcine.madicinemanagementsystem.database.DatabaseHelper;
import com.medcine.madicinemanagementsystem.model.Medicine;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity implements MedicineAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private TextView tvEmptyState, tvTotalCount;
    private EditText etSearch;
    private Button btnSync, btnBrowser;
    private FloatingActionButton fabAddMedicine;
    private DatabaseHelper dbHelper;
    private SharedPreferencesHelper prefsHelper;
    private MedicineAdapter adapter;
    private List<Medicine> medicineList;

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

        dbHelper = new DatabaseHelper(this);
        prefsHelper = new SharedPreferencesHelper(this);

        recyclerView = findViewById(R.id.recyclerViewMedicines);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        tvTotalCount = findViewById(R.id.tvTotalCount);
        etSearch = findViewById(R.id.etSearch);
        btnSync = findViewById(R.id.btnSync);
        btnBrowser = findViewById(R.id.btnBrowser);
        fabAddMedicine = findViewById(R.id.fabAddMedicine);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabAddMedicine.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditMedicineActivity.class);
            startActivity(intent);
        });

        btnBrowser.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, WebBrowserActivity.class);
            startActivity(intent);
        });

        btnSync.setOnClickListener(v -> synchronizeWithApi());

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMedicines(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMedicines();
    }

    private void loadMedicines() {
        medicineList = dbHelper.getAllMedicines();
        updateUI(medicineList);
    }

    private void updateUI(List<Medicine> list) {
        tvTotalCount.setText("Total Medicines: " + list.size());
        if (list.isEmpty()) {
            tvEmptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            tvEmptyState.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            if (adapter == null) {
                adapter = new MedicineAdapter(list, this);
                recyclerView.setAdapter(adapter);
            } else {
                adapter.updateList(list);
            }
        }
    }

    private void filterMedicines(String query) {
        List<Medicine> filtered = new ArrayList<>();
        for (Medicine m : medicineList) {
            if (m.getName().toLowerCase().contains(query.toLowerCase()) ||
                    m.getCategory().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(m);
            }
        }
        if (adapter != null) {
            adapter.updateList(filtered);
        }
    }

    private void synchronizeWithApi() {
        String baseUrl = prefsHelper.getApiBaseUrl("https://65a01234567890abcdef.mockapi.io/api/");
        MedicineApiService apiService = RetrofitClient.getApiService(baseUrl);

        Toast.makeText(this, "Syncing with API...", Toast.LENGTH_SHORT).show();

        apiService.getMedicines().enqueue(new Callback<List<MedicineApiModel>>() {
            @Override
            public void onResponse(Call<List<MedicineApiModel>> call, Response<List<MedicineApiModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Medicine> unsynced = dbHelper.getUnsyncedMedicines();
                    for (Medicine localMed : unsynced) {
                        MedicineApiModel apiModel = new MedicineApiModel(
                                localMed.getName(),
                                localMed.getDosage(),
                                localMed.getQuantity(),
                                localMed.getExpiryDate(),
                                localMed.getCategory()
                        );
                        apiService.addMedicine(apiModel).enqueue(new Callback<MedicineApiModel>() {
                            @Override
                            public void onResponse(Call<MedicineApiModel> call2, Response<MedicineApiModel> res2) {
                                if (res2.isSuccessful() && res2.body() != null) {
                                    dbHelper.updateSyncStatus(localMed.getId(), res2.body().getId(), 1);
                                    loadMedicines();
                                }
                            }

                            @Override
                            public void onFailure(Call<MedicineApiModel> call2, Throwable t2) {}
                        });
                    }
                    Toast.makeText(MainActivity.this, "Sync completed successfully!", Toast.LENGTH_SHORT).show();
                    loadMedicines();
                } else {
                    Toast.makeText(MainActivity.this, "Sync failed: Server response error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<MedicineApiModel>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Sync failed: No internet or invalid API URL", Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Configure API URL");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 1) {
            showApiConfigDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showApiConfigDialog() {
        EditText input = new EditText(this);
        input.setText(prefsHelper.getApiBaseUrl("https://65a01234567890abcdef.mockapi.io/api/"));
        new AlertDialog.Builder(this)
                .setTitle("Configure MockAPI URL")
                .setMessage("Enter your MockAPI base URL (e.g. https://...mockapi.io/api/)")
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {
                    String url = input.getText().toString().trim();
                    prefsHelper.setApiBaseUrl(url);
                    Toast.makeText(this, "API URL saved", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onItemClick(Medicine medicine) {
        CharSequence[] options = {"Edit", "Delete"};
        new AlertDialog.Builder(this)
                .setTitle(medicine.getName())
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        Intent intent = new Intent(MainActivity.this, AddEditMedicineActivity.class);
                        intent.putExtra("medicine", medicine);
                        startActivity(intent);
                    } else if (which == 1) {
                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("Delete Medicine")
                                .setMessage("Are you sure you want to delete " + medicine.getName() + "?")
                                .setPositiveButton("Yes", (d, w) -> {
                                    if (medicine.getRemoteId() != null) {
                                        String baseUrl = prefsHelper.getApiBaseUrl("https://65a01234567890abcdef.mockapi.io/api/");
                                        RetrofitClient.getApiService(baseUrl).deleteMedicine(medicine.getRemoteId()).enqueue(new Callback<Void>() {
                                            @Override
                                            public void onResponse(Call<Void> call, Response<Void> response) {}
                                            @Override
                                            public void onFailure(Call<Void> call, Throwable t) {}
                                        });
                                    }
                                    dbHelper.deleteMedicine(medicine.getId());
                                    loadMedicines();
                                })
                                .setNegativeButton("No", null)
                                .show();
                    }
                })
                .show();
    }
}
