package id.ac.binus.persiapanuts;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

import id.ac.binus.persiapanuts.model.Product;

public class ListViewAdapter extends ArrayAdapter<Product> {
    private Context context;
    private int resource;
    public ListViewAdapter(Context context, ArrayList<Product> items) {
        super(context, R.layout.item, items);
        this.context = context;
        this.resource = resource;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View listItemView = convertView;
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(
                    R.layout.item,
                    parent,
                    false);
        }
        Product currentProduct = getItem(position);
        ImageView imgProduct = listItemView.findViewById(R.id.imgItem);
        TextView tvProductName = listItemView.findViewById(R.id.txtName);
        TextView tvProductPrice = listItemView.findViewById(R.id.txtPrice);

        if (currentProduct != null) {
            imgProduct.setImageResource(currentProduct.getImage());
            tvProductName.setText(currentProduct.getNama());
            tvProductPrice.setText(String.valueOf(currentProduct.getHarga()));
        }
        return listItemView;
    }
}
