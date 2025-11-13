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

public class SepatuActivity extends AppCompatActivity {

    ListViewAdapter adapter;
    ArrayList<Product> products = new ArrayList<>();
    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sepatu);

        listView = findViewById(R.id.listSepatu);

        prepareData();

        adapter = new ListViewAdapter(this, products);
        listView.setAdapter(adapter);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.listSepatu), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void prepareData() {
        products.add(new Product(R.drawable.sepatu1, "Sneakers Putih", "500000"));
        products.add(new Product(R.drawable.sepatu2, "Boot Kulit", "750000"));
        products.add(new Product(R.drawable.sepatu3, "Sepatu Lari", "300000"));
    }
}