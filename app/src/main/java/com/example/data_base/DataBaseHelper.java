package com.example.data_base;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.health.SystemHealthManager;
import android.view.View;

public class DataBaseHelper extends SQLiteOpenHelper
{
    private static final int SCHEMA = 1;//версия БД
    private static final String DB_NAME = "app.db";

    public DataBaseHelper(Context context)
    {
        super(context,DB_NAME,null, SCHEMA);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, age INTEGER)");
        db.execSQL("INSERT INTO users(name, age)VALUES('Jonh', 23)");
        //сюда перенести то что ниже
        /*
        3 товара один рользователь и заказ
        в mainAc вывести товары

        CREATE DATABASE IF NOT EXISTS app;
USE app;
CREATE TABLE IF NOT EXIST products
{
    id TEXT PRIMARY KEY AUTO_INCREMENT,
    pol TEXT NULL,
    season TEXT,
    type TEXT,
    color TEXT,
    size TEXT REAL,
    picture TEXT DEFAULT('/assets/default.png')

};

CREATE TABLE IF NOT EXIST orders
{
    id TEXT PRIMARY KEY AUTO_INCREMENT,
    users_id TEXT PRIMARY KEY AUTO_INCREMENT,
    when TEXT,
    status TEXT
};

CREATE TABLE IF NOT EXIST roles
{
    role_name TEXT,
    roles_id TEXT
};

CREATE TABLE IF NOT EXIST users
{
    users_id TEXT PRIMARY KEY AUTO_INCREMENT,
    phone TEXT NULL,
    avatar TEXT DEFAULT('/assets/default.png'),
    email TEXT UNIQUE,
    password TEXT,
    status TEXT,

};


CREATE TABLE IF NOT EXIST orders_products
{

    orders_id TEXT PRIMARY KEY AUTO_INCREMENT,
    products_id TEXT PRIMARY KEY AUTO_INCREMENT,
    quantity INTEGER
};



/*
SELECT * FROM products;

SELECT * FROM orders;
UPDATE orders;
SET status = 'admin';
WHEN id = 1;
*/

        */






    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE users");
        onCreate(db);
    }
}
