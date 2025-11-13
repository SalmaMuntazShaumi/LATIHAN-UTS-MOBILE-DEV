package id.ac.binus.persiapanuts;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import id.ac.binus.persiapanuts.model.Product;

public class PakayanActivity extends AppCompatActivity {

    ListViewAdapter adapter;
    ListView listView;

    ArrayList<Product> products = new ArrayList<>();

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pakayan);

        listView = findViewById(R.id.listPakaian);

        prepareDummyData();

        adapter = new ListViewAdapter(this, products);

        listView.setAdapter(adapter);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.listPakaian), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    private void prepareDummyData() {
        // Ganti ini dengan cara Anda mendapatkan data asli (misal dari database atau API)
        products.add(new Product(R.drawable.baju1, "Kemeja Flanel", "150000"));
        products.add(new Product(R.drawable.baju2, "Celana Chino", "250000"));
        products.add(new Product(R.drawable.baju3, "Kaos Polos", "80000"));
    }
}