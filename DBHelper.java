package com.shree.library;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "library.db";
    private static final int DB_VER = 1;
    public DBHelper(Context c) { super(c, DB_NAME, null, DB_VER); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE members(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, seat TEXT, batch TEXT, entry_time TEXT, exit_time TEXT, fees_paid INTEGER)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) { db.execSQL("DROP TABLE IF EXISTS members"); onCreate(db); }
}
