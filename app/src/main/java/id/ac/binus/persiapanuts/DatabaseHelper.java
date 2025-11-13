package id.ac.binus.persiapanuts;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {
    static final String DBNAME = "MyDb.db";
    static final int DBVERSION = 4;

    public DatabaseHelper(@Nullable Context context)
    {
        super(context, DBNAME, null, DBVERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(PesananDao.CREATE_TABLE_PESANAN);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + PesananDao.TABLE_PESANAN);
        onCreate(db);
    }
}
