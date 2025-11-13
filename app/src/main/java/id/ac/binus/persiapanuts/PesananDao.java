package id.ac.binus.persiapanuts;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

import id.ac.binus.persiapanuts.model.Pesanan;

public class PesananDao {

    static final String TABLE_PESANAN = "pesanan";
    static final String COLUMN_ID = "id";
    static final String COLUMN_NAME_ITEM = "nameItem";
    static final String COLUMN_QUANTITY = "quantity";
    static final String COLUMN_PRICE = "price";

    static final String CREATE_TABLE_PESANAN = "CREATE TABLE " + TABLE_PESANAN + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NAME_ITEM + " TEXT, " +
            COLUMN_QUANTITY + " INTEGER, " +
            COLUMN_PRICE + " TEXT" +
            ");";

    DatabaseHelper dbHelper;
    public PesananDao(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public void addPesanan(String nameItem, int quantity, String price){
        SQLiteDatabase db = this.dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_NAME_ITEM, nameItem);
        cv.put(COLUMN_QUANTITY, quantity);
        cv.put(COLUMN_PRICE, price);

        db.insert(TABLE_PESANAN, null, cv);
        db.close();
        return;
    }

    public String getAllPesanan() {
        ArrayList<Pesanan> pesanans = new ArrayList<>();
        Cursor cursor = null;
        SQLiteDatabase db = this.dbHelper.getReadableDatabase();
        cursor = db.query(TABLE_PESANAN, null, null, null, null, null, null);
        while (cursor.moveToNext()) {
            Pesanan pesanan = new Pesanan();
            pesanan.nameItem = cursor.getString(1);
            pesanan.quantity = cursor.getInt(2);
            pesanan.price = cursor.getString(3);
            pesanans.add(pesanan);
        }
        return null;
    }
}
