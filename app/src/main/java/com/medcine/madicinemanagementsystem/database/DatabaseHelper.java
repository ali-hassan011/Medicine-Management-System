package com.medcine.madicinemanagementsystem.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.medcine.madicinemanagementsystem.model.Medicine;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "medicine_manager.db";
    private static final int DATABASE_VERSION = 2;

    private static final String TABLE_MEDICINES = "medicines";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_DOSAGE = "dosage";
    private static final String COLUMN_QUANTITY = "quantity";
    private static final String COLUMN_EXPIRY = "expiry_date";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_REMOTE_ID = "remote_id";
    private static final String COLUMN_SYNC_STATUS = "sync_status";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_MEDICINES + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NAME + " TEXT NOT NULL, "
                + COLUMN_DOSAGE + " TEXT, "
                + COLUMN_QUANTITY + " INTEGER, "
                + COLUMN_EXPIRY + " TEXT, "
                + COLUMN_CATEGORY + " TEXT, "
                + COLUMN_REMOTE_ID + " TEXT, "
                + COLUMN_SYNC_STATUS + " INTEGER DEFAULT 0" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEDICINES);
        onCreate(db);
    }

    public long addMedicine(Medicine medicine) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, medicine.getName());
        values.put(COLUMN_DOSAGE, medicine.getDosage());
        values.put(COLUMN_QUANTITY, medicine.getQuantity());
        values.put(COLUMN_EXPIRY, medicine.getExpiryDate());
        values.put(COLUMN_CATEGORY, medicine.getCategory());
        values.put(COLUMN_REMOTE_ID, medicine.getRemoteId());
        values.put(COLUMN_SYNC_STATUS, medicine.getSyncStatus());
        long id = db.insert(TABLE_MEDICINES, null, values);
        db.close();
        return id;
    }

    public int updateMedicine(Medicine medicine) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, medicine.getName());
        values.put(COLUMN_DOSAGE, medicine.getDosage());
        values.put(COLUMN_QUANTITY, medicine.getQuantity());
        values.put(COLUMN_EXPIRY, medicine.getExpiryDate());
        values.put(COLUMN_CATEGORY, medicine.getCategory());
        values.put(COLUMN_REMOTE_ID, medicine.getRemoteId());
        values.put(COLUMN_SYNC_STATUS, medicine.getSyncStatus());
        int rows = db.update(TABLE_MEDICINES, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(medicine.getId())});
        db.close();
        return rows;
    }

    public void deleteMedicine(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_MEDICINES, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<Medicine> getAllMedicines() {
        List<Medicine> medicineList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_MEDICINES + " ORDER BY " + COLUMN_NAME + " ASC";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                String dosage = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DOSAGE));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY));
                String expiry = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EXPIRY));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String remoteId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_REMOTE_ID));
                int syncStatus = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SYNC_STATUS));

                Medicine medicine = new Medicine(id, name, dosage, quantity, expiry, category, remoteId, syncStatus);
                medicineList.add(medicine);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return medicineList;
    }

    public List<Medicine> getUnsyncedMedicines() {
        List<Medicine> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MEDICINES + " WHERE " + COLUMN_SYNC_STATUS + " = 0", null);
        if (cursor.moveToFirst()) {
            do {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NAME));
                String dosage = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DOSAGE));
                int quantity = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTITY));
                String expiry = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EXPIRY));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY));
                String remoteId = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_REMOTE_ID));
                int syncStatus = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SYNC_STATUS));
                list.add(new Medicine(id, name, dosage, quantity, expiry, category, remoteId, syncStatus));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    public void updateSyncStatus(long localId, String remoteId, int status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_REMOTE_ID, remoteId);
        values.put(COLUMN_SYNC_STATUS, status);
        db.update(TABLE_MEDICINES, values, COLUMN_ID + " = ?", new String[]{String.valueOf(localId)});
        db.close();
    }
}
