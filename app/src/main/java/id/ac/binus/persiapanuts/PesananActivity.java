package id.ac.binus.persiapanuts;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import id.ac.binus.persiapanuts.model.Pesanan;

public class PesananActivity extends AppCompatActivity {

    DatabaseHelper db = new DatabaseHelper(this);

    EditText etNameItem, etQuantity;
    TextView tvPrice, listPesanan;
    Button btnPurchase;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pesanan);

        btnPurchase = findViewById(R.id.btnPurchase);
        btnPurchase.setOnClickListener(this::purchaseItem);

        listPesanan = findViewById(R.id.listPesanan);

        refreshPesananList();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void refreshPesananList() {
        PesananDao pesananDao = new PesananDao(db);
        String allPesanan = pesananDao.getAllPesanan();
        if (listPesanan != null) {
            listPesanan.setText(allPesanan);
        }
    }

    public void purchaseItem(View view) {
        etNameItem = findViewById(R.id.etNamaItem);
        etQuantity = findViewById(R.id.etQty);

        if (etNameItem.getText().toString().isEmpty() || etQuantity.getText().toString().isEmpty()) {
            Toast.makeText(this, "Please enter name and quantity", Toast.LENGTH_SHORT).show();
            return;
        }
        int quantity;
        try {
            quantity = Integer.parseInt(etQuantity.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Quantity must be a number", Toast.LENGTH_SHORT).show();
            return;
        }

        int totalPrice = quantity * 10000;
        tvPrice = findViewById(R.id.tvHarga);
        tvPrice.setText(String.valueOf(totalPrice));

        Pesanan pesanan = new Pesanan();
        pesanan.nameItem = etNameItem.getText().toString();
        pesanan.quantity = quantity;

        PesananDao pesananDao = new PesananDao(db);
        pesananDao.addPesanan(etNameItem.getText().toString(), quantity, String.valueOf(totalPrice));

        // refresh list immediately after adding
        refreshPesananList();

        etNameItem.setText("");
        etQuantity.setText("");
    }
}