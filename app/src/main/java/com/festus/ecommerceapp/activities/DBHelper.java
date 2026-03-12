package com.festus.ecommerceapp.activities;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;

import com.festus.ecommerceapp.models.AddressModel;
import com.festus.ecommerceapp.models.CategoryModel;
import com.festus.ecommerceapp.models.MyCartModel;
import com.festus.ecommerceapp.models.NewProductsModel;
import com.festus.ecommerceapp.models.OrderModel;
import com.festus.ecommerceapp.models.PopularProductsModel;
import com.festus.ecommerceapp.models.ShowAllModel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Ecommerceapp.db";
    private static final int DATABASE_VERSION = 45;

    private static DBHelper instance;

    public static synchronized DBHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DBHelper(context.getApplicationContext());
        }
        return instance;
    }

    public DBHelper(@NonNull Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // TABLES
    private static final String USERS = "users";
    private static final String PRODUCTS = "NewProducts";
    private static final String POPULAR = "PopularProducts";
    private static final String CATEGORIES = "categories";
    private static final String SHOW_ALL = "ShowAllProducts";
    private static final String CART = "Cart";
    private static final String ADDRESSES = "addresses";

    private static final String ORDERS = "orders";



    // SHOW ALL COLUMNS
    private static final String SHOW_ID = "id";
    private static final String SHOW_NAME = "name";
    private static final String SHOW_PRICE = "price";
    private static final String SHOW_IMAGE = "img_url";
    private static final String SHOW_DESC = "description";
    private static final String SHOW_RATING = "rating";
    private static final String SHOW_TYPE = "type";

    // USER COLUMNS
    private static final String NAME = "name";
    private static final String EMAIL = "email";
    private static final String PASSWORD = "password";

    // PRODUCT COLUMNS
    private static final String ID = "id";
    private static final String PRODUCT_NAME = "name";
    private static final String PRODUCT_PRICE = "price";
    private static final String PRODUCT_IMAGE = "img_url";
    private static final String PRODUCT_DESC = "description";
    private static final String PRODUCT_RATING = "rating";
    private static final String PRODUCT_TYPE = "type";

    // POPULAR PRODUCT COLUMNS
    private static final String POPULAR_ID = "id";
    private static final String POPULAR_NAME = "name";
    private static final String POPULAR_PRICE = "price";
    private static final String POPULAR_IMAGE = "img_url";
    private static final String POPULAR_DESC = "description";
    private static final String POPULAR_RATING = "rating";
    private static final String POPULAR_TYPE = "type"; // <-- new

    // CATEGORY COLUMNS
    private static final String CATEGORY_ID = "id";
    private static final String CATEGORY_NAME = "category_name";
     private static final String CATEGORY_IMAGE = "category_image";

  //cart
    private static final String CART_ID = "id";
    private static final String CART_PRODUCT_NAME = "productName";
    private static final String CART_PRODUCT_PRICE = "productPrice";
    private static final String CART_DATE = "currentDate";
    private static final String CART_TIME = "currentTime";
    private static final String CART_QUANTITY = "totalQuantity";
    private static final String CART_TOTAL_PRICE = "totalPrice";

    //address
    private static final String ADDRESS_ID = "id";
    private static final String ADDRESS_NAME = "name";
    private static final String ADDRESS_ADDRESS = "address";
    private static final String ADDRESS_CITY = "city";
    private static final String ADDRESS_POSTAL_CODE = "postalCode";
    private static final String ADDRESS_PHONE = "phoneNumber";
    private static final String ADDRESS_FULL = "fullAddress";

    //orders
    private static final String ORDER_ID = "id";
    private static final String ORDER_USER_ID = "user_id";
    private static final String ORDER_ADDRESS = "address";
    private static final String ORDER_PHONE = "phone";
    private static final String ORDER_TOTAL = "total_amount";
    private static final String ORDER_DATE = "date";
    private static final String ORDER_STATUS = "status";

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE " + USERS + " (" +
                EMAIL + " TEXT PRIMARY KEY, " +
                NAME + " TEXT, " +
                PASSWORD + " TEXT)");

        db.execSQL("CREATE TABLE " + PRODUCTS + " (" +
                ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                PRODUCT_NAME + " TEXT, " +
                PRODUCT_PRICE + " REAL, " +
                PRODUCT_IMAGE + " TEXT, " +
                PRODUCT_DESC + " TEXT, " +
                PRODUCT_RATING + " TEXT, " +
                PRODUCT_TYPE + " TEXT)");

        db.execSQL("CREATE TABLE " + CATEGORIES + " (" +
                CATEGORY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CATEGORY_NAME + " TEXT, " +
                CATEGORY_IMAGE + " TEXT, " +
                SHOW_TYPE + " TEXT)");

        db.execSQL("CREATE TABLE " + POPULAR + " (" +
                POPULAR_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                POPULAR_NAME + " TEXT, " +
                POPULAR_PRICE + " REAL, " +
                POPULAR_IMAGE + " TEXT, " +
                POPULAR_DESC + " TEXT, " +
                POPULAR_RATING + " TEXT, " +
                POPULAR_TYPE + " TEXT)");

        db.execSQL("CREATE TABLE " + SHOW_ALL + " (" +
                SHOW_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                SHOW_NAME + " TEXT, " +
                SHOW_PRICE + " REAL, " +
                SHOW_IMAGE + " TEXT, " +
                SHOW_DESC + " TEXT, " +
                SHOW_RATING + " TEXT, " +
                SHOW_TYPE + " TEXT)");
        db.execSQL("CREATE TABLE " + CART + " (" +
                CART_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                CART_PRODUCT_NAME + " TEXT, " +
                CART_PRODUCT_PRICE + " REAL, " +
                CART_DATE + " TEXT, " +
                CART_TIME + " TEXT, " +
                CART_QUANTITY + " INTEGER, " +
                CART_TOTAL_PRICE + " REAL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS " + ADDRESSES + " (" +
                ADDRESS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                ADDRESS_NAME + " TEXT, " +
                ADDRESS_ADDRESS + " TEXT, " +
                ADDRESS_CITY + " TEXT, " +
                ADDRESS_POSTAL_CODE + " TEXT, " +
                ADDRESS_PHONE + " TEXT, " +
                ADDRESS_FULL + " TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS " + ORDERS + " (" +
                ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                ORDER_USER_ID + " TEXT NOT NULL, " +
                ORDER_ADDRESS + " TEXT, " +
                ORDER_PHONE + " TEXT, " +
                ORDER_TOTAL + " REAL NOT NULL, " +
                ORDER_DATE + " TEXT NOT NULL, " +
                ORDER_STATUS + " TEXT NOT NULL)");
        insertInitialCategories(db);
        insertInitialProducts(db);
        insertInitialPopularProducts(db);
        insertInitialShowAllProducts(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + USERS);
        db.execSQL("DROP TABLE IF EXISTS " + PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + CATEGORIES);
        db.execSQL("DROP TABLE IF EXISTS " + POPULAR);
        db.execSQL("DROP TABLE IF EXISTS " + SHOW_ALL);
        db.execSQL("DROP TABLE IF EXISTS " + CART);
        db.execSQL("DROP TABLE IF EXISTS " + ADDRESSES);
        db.execSQL("DROP TABLE IF EXISTS " + ORDERS);
        onCreate(db);
    }
    //User
    public boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put(NAME, name);
        v.put(EMAIL, email);
        v.put(PASSWORD, password);
        long res = db.insert(USERS, null, v);
        db.close();
        return res != -1;
    }

    public boolean checkEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor user = db.rawQuery("SELECT 1 FROM " + USERS +
                " WHERE " + EMAIL + "=?", new String[]{email});
        boolean exists = user.moveToFirst();
        user.close();
        db.close();
        return exists;
    }
    public boolean checkEmailPassword(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor user = db.rawQuery("SELECT 1 FROM " + USERS +
                        " WHERE " + EMAIL + "=? AND " + PASSWORD + "=?",
                new String[]{email, password});
        boolean ok = user.moveToFirst();
        user.close();
        db.close();
        return ok;
    }
    public String getUserName(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String userName = null;

        Cursor user = db.query(USERS,
                new String[]{NAME},
                EMAIL + "=?",
                new String[]{email},
                null, null, null);

        if (user != null) {
            if (user.moveToFirst()) {
                userName = user.getString(user.getColumnIndexOrThrow(NAME));
            }
            user.close();
        }
        return userName;
    }
    //Address
    public long insertAddress(String name, String address, String city,
                              String postalCode, String phoneNumber, String fullAddress) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(ADDRESS_NAME, name);
        values.put(ADDRESS_ADDRESS, address);
        values.put(ADDRESS_CITY, city);
        values.put(ADDRESS_POSTAL_CODE, postalCode);
        values.put(ADDRESS_PHONE, phoneNumber);
        values.put(ADDRESS_FULL, fullAddress);

        long result = db.insert(ADDRESSES, null, values);
        db.close();
        return result;
    }
    public List<AddressModel> getAllAddresses() {
        List<AddressModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + ADDRESSES, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(ADDRESS_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(ADDRESS_NAME));
                String address = cursor.getString(cursor.getColumnIndexOrThrow(ADDRESS_ADDRESS));
                String city = cursor.getString(cursor.getColumnIndexOrThrow(ADDRESS_CITY));
                String postalCode = cursor.getString(cursor.getColumnIndexOrThrow(ADDRESS_POSTAL_CODE));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow(ADDRESS_PHONE));
                String fullAddress = cursor.getString(cursor.getColumnIndexOrThrow(ADDRESS_FULL));
                AddressModel model = new AddressModel(id, name, address, city, postalCode, phone, fullAddress);
                list.add(model);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }
    public boolean updateAddress(int id, String name, String address, String city,
                                 String postalCode, String phone, String fullAddress) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues Address = new ContentValues();
        Address.put(ADDRESS_NAME, name);
        Address.put(ADDRESS_ADDRESS, address);
        Address.put(ADDRESS_CITY, city);
        Address.put(ADDRESS_POSTAL_CODE, postalCode);
        Address.put(ADDRESS_PHONE, phone);
        Address.put(ADDRESS_FULL, fullAddress);

        int rows = db.update(ADDRESSES, Address,
                ADDRESS_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }
    public boolean deleteAddress(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(ADDRESSES,
                ADDRESS_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }
    public boolean insertProduct(String name, double price, String img_url, String description, String rating, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues product = new ContentValues();
        product.put(PRODUCT_NAME, name);
        product.put(PRODUCT_PRICE, price);
        product.put(PRODUCT_IMAGE, img_url);
        product.put(PRODUCT_DESC, description);
        product.put(PRODUCT_RATING, rating);
        product.put(PRODUCT_TYPE, type);
        long res = db.insert(PRODUCTS, null, product);
        db.close();
        return res != -1;
    }

    public List<NewProductsModel> getAllNewProducts() {
        List<NewProductsModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor newproduct= db.rawQuery("SELECT * FROM " + PRODUCTS, null);

        if (newproduct.moveToFirst()) {
            do {
                list.add(new NewProductsModel(
                        newproduct.getString(newproduct.getColumnIndexOrThrow(PRODUCT_DESC)),
                        newproduct.getString(newproduct.getColumnIndexOrThrow(PRODUCT_NAME)),
                        newproduct.getString(newproduct.getColumnIndexOrThrow(PRODUCT_RATING)),
                        (int) newproduct.getDouble(newproduct.getColumnIndexOrThrow(PRODUCT_PRICE)),
                        newproduct.getString(newproduct.getColumnIndexOrThrow(PRODUCT_IMAGE)),
                        newproduct.getString(newproduct.getColumnIndexOrThrow(PRODUCT_TYPE))
                ));
            } while (newproduct.moveToNext());
        }

        newproduct.close();
        db.close();
        return list;
    }

    public boolean insertPopularProduct(String name, double price, String img_url, String description, String rating, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues popular = new ContentValues();
        popular.put(POPULAR_NAME, name);
        popular.put(POPULAR_PRICE, price);
        popular.put(POPULAR_IMAGE, img_url);
        popular.put(POPULAR_DESC, description);
        popular.put(POPULAR_RATING, rating);
        popular.put(POPULAR_TYPE, type);
        long res = db.insert(POPULAR, null, popular);
        db.close();
        return res != -1;
    }
    public List<PopularProductsModel> getAllPopularProducts() {
        List<PopularProductsModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor popular = db.rawQuery("SELECT * FROM " + POPULAR, null);

        if (popular.moveToFirst()) {
            do {
                list.add(new PopularProductsModel(
                        popular.getString(popular.getColumnIndexOrThrow(POPULAR_DESC)),
                        popular.getString(popular.getColumnIndexOrThrow(POPULAR_NAME)),
                        popular.getString(popular.getColumnIndexOrThrow(POPULAR_RATING)),
                        (int) popular.getDouble(popular.getColumnIndexOrThrow(POPULAR_PRICE)),
                        popular.getString(popular.getColumnIndexOrThrow(POPULAR_IMAGE)),
                        popular.getString(popular.getColumnIndexOrThrow(POPULAR_TYPE)) // <-- type
                ));
            } while (popular.moveToNext());
        }
        popular.close();
        db.close();
        return list;
    }
    public List<CategoryModel> getAllCategories() {
        List<CategoryModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor Category = db.rawQuery("SELECT * FROM " + CATEGORIES, null);

        if (Category.moveToFirst()) {
            do {
                list.add(new CategoryModel(
                        Category.getInt(Category.getColumnIndexOrThrow(CATEGORY_ID)),
                        Category.getString(Category.getColumnIndexOrThrow(CATEGORY_NAME)),
                        Category.getString(Category.getColumnIndexOrThrow(CATEGORY_IMAGE)),
                        Category.getString(Category.getColumnIndexOrThrow(SHOW_TYPE)) // type
                ));
            } while (Category.moveToNext());
        }

        Category.close();
        db.close();
        return list;
    }
    public boolean insertShowAll(String name, double price, String img_url, String description, String rating, String type) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues all = new ContentValues();
        all.put(SHOW_NAME, name);
        all.put(SHOW_PRICE, price);
        all.put(SHOW_IMAGE, img_url);
        all.put(SHOW_DESC, description);
        all.put(SHOW_RATING, rating);
        all.put(SHOW_TYPE, type);
        long res = db.insert(SHOW_ALL, null, all);
        db.close();
        return res != -1;
    }
    public List<ShowAllModel> getAllProducts() {
        List<ShowAllModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor all = db.rawQuery("SELECT * FROM " + PRODUCTS, null);
        if (all.moveToFirst()) {
            do {
                list.add(new ShowAllModel(
                        all.getString(all.getColumnIndexOrThrow(PRODUCT_DESC)),
                        all.getString(all.getColumnIndexOrThrow(PRODUCT_NAME)),
                        all.getString(all.getColumnIndexOrThrow(PRODUCT_RATING)),
                        all.getDouble(all.getColumnIndexOrThrow(PRODUCT_PRICE)),
                        all.getString(all.getColumnIndexOrThrow(PRODUCT_IMAGE)),
                        all.getString(all.getColumnIndexOrThrow(PRODUCT_TYPE))
                ));
            } while (all.moveToNext());
        }
        all.close();
        Cursor allmodel = db.rawQuery("SELECT * FROM " + POPULAR, null);
        if (allmodel.moveToFirst()) {
            do {
                list.add(new ShowAllModel(
                        allmodel .getString(allmodel .getColumnIndexOrThrow(POPULAR_DESC)),
                        allmodel .getString(allmodel .getColumnIndexOrThrow(POPULAR_NAME)),
                        allmodel .getString(allmodel .getColumnIndexOrThrow(POPULAR_RATING)),
                        allmodel .getDouble(allmodel .getColumnIndexOrThrow(POPULAR_PRICE)),
                        allmodel .getString(allmodel .getColumnIndexOrThrow(POPULAR_IMAGE)),
                        allmodel .getString(allmodel .getColumnIndexOrThrow(POPULAR_TYPE))
                ));
            } while (allmodel .moveToNext());
        }
        allmodel.close();
        Cursor showall = db.rawQuery("SELECT * FROM " + SHOW_ALL, null);
        if ( showall.moveToFirst()) {
            do {
                list.add(new ShowAllModel(
                        showall.getString( showall.getColumnIndexOrThrow(SHOW_DESC)),
                        showall.getString( showall.getColumnIndexOrThrow(SHOW_NAME)),
                        showall.getString( showall.getColumnIndexOrThrow(SHOW_RATING)),
                        showall.getDouble( showall.getColumnIndexOrThrow(SHOW_PRICE)),
                        showall.getString( showall.getColumnIndexOrThrow(SHOW_IMAGE)),
                        showall.getString( showall.getColumnIndexOrThrow(SHOW_TYPE))
                ));
            } while ( showall.moveToNext());
        }
        showall.close();

        db.close();
        return list;
    }
    public List<ShowAllModel> getProductsByType(String type) {
        List<ShowAllModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor producttype = db.rawQuery(
                "SELECT * FROM " + PRODUCTS +
                        " WHERE " + PRODUCT_TYPE + "=?",
                new String[]{type}
        );

        if (producttype.moveToFirst()) {
            do {
                list.add(new ShowAllModel(
                        producttype.getString(producttype.getColumnIndexOrThrow(PRODUCT_DESC)),
                        producttype.getString(producttype.getColumnIndexOrThrow(PRODUCT_NAME)),
                        producttype.getString(producttype.getColumnIndexOrThrow(PRODUCT_RATING)),
                        producttype.getDouble(producttype.getColumnIndexOrThrow(PRODUCT_PRICE)),
                        producttype.getString(producttype.getColumnIndexOrThrow(PRODUCT_IMAGE)),
                        "new"
                ));
            } while (producttype.moveToNext());
        }
        producttype.close();

        Cursor populartype = db.rawQuery(
                "SELECT * FROM " + POPULAR +
                        " WHERE " + POPULAR_TYPE + "=?",
                new String[]{type}
        );
        if (populartype .moveToFirst()) {
            do {
                list.add(new ShowAllModel(
                        populartype .getString(populartype .getColumnIndexOrThrow(POPULAR_DESC)),
                        populartype .getString(populartype .getColumnIndexOrThrow(POPULAR_NAME)),
                        populartype .getString(populartype .getColumnIndexOrThrow(POPULAR_RATING)),
                        populartype .getDouble(populartype .getColumnIndexOrThrow(POPULAR_PRICE)),
                        populartype .getString(populartype .getColumnIndexOrThrow(POPULAR_IMAGE)),
                        "popular"
                ));
            } while (populartype .moveToNext());
        }
        populartype .close();
        Cursor showalltype= db.rawQuery(
                "SELECT * FROM " + SHOW_ALL +
                        " WHERE " + SHOW_TYPE + "=?",
                new String[]{type}
        );

        if (showalltype.moveToFirst()) {
            do {
                list.add(new ShowAllModel(
                        showalltype.getString(showalltype.getColumnIndexOrThrow(SHOW_DESC)),
                        showalltype.getString(showalltype.getColumnIndexOrThrow(SHOW_NAME)),
                        showalltype.getString(showalltype.getColumnIndexOrThrow(SHOW_RATING)),
                        showalltype.getDouble(showalltype.getColumnIndexOrThrow(SHOW_PRICE)),
                        showalltype.getString(showalltype.getColumnIndexOrThrow(SHOW_IMAGE)),
                        "general"
                ));
            } while (showalltype.moveToNext());
        }
        showalltype.close();
        db.close();
        return list;
    }
    private void insertInitialCategories(SQLiteDatabase db) {
        if (isTableEmpty(db, CATEGORIES)) {

            insertCategoryDirect(db, "Electronics",
                    "https://images.pexels.com/photos/3945655/pexels-photo-3945655.jpeg?w=600",
                    "gadgets");

            insertCategoryDirect(db, "Kitchen",
                    "https://images.pexels.com/photos/3952047/pexels-photo-3952047.jpeg?w=600",
                    "home");

            insertCategoryDirect(db, "Clothes",
                    "https://images.pexels.com/photos/2983464/pexels-photo-2983464.jpeg?w=600",
                    "fashion");

            insertCategoryDirect(db, "Books",
                    "https://images.pexels.com/photos/261909/pexels-photo-261909.jpeg?w=600",
                    "education");

            insertCategoryDirect(db, "Sports",
                    "https://images.pexels.com/photos/47730/the-ball-stadion-football-the-pitch-47730.jpeg?w=600",
                    "fitness");

            insertCategoryDirect(db, "Beauty",
                    "https://images.pexels.com/photos/415829/pexels-photo-415829.jpeg?w=600",
                    "personal care");

            insertCategoryDirect(db, "Furniture",
                    "https://images.pexels.com/photos/1571460/pexels-photo-1571460.jpeg?w=600",
                    "home decor");

            insertCategoryDirect(db, "Toys",
                    "https://images.pexels.com/photos/168866/pexels-photo-168866.jpeg?w=600",
                    "kids");
        }
    }
    private void insertCategoryDirect(SQLiteDatabase db, String name, String image, String type) {
        ContentValues category = new ContentValues();
        category .put(CATEGORY_NAME, name);
        category .put(CATEGORY_IMAGE, image);
        category .put(SHOW_TYPE, type);
        db.insert(CATEGORIES, null, category );
    }
    private void insertInitialProducts(SQLiteDatabase db) {
        if (isTableEmpty(db, PRODUCTS)) {
            insertProductDirect(db, "Nike Air Max", 1,
                    "https://images.pexels.com/photos/2529148/pexels-photo-2529148.jpeg?w=600",
                    "High-quality running shoes", "4.5", "fashion");

            insertProductDirect(db, "Samsung S22", 9,
                    "https://images.pexels.com/photos/3945655/pexels-photo-3945655.jpeg?w=600",
                    "AMOLED flagship phone", "4.7", "gadgets");

            insertProductDirect(db, "Jacket", 1,
                    "https://images.pexels.com/photos/2983464/pexels-photo-2983464.jpeg?w=600",
                    "Genuine leather jacket", "4.6", "fashion");

            insertProductDirect(db, "Football", 2,
                    "https://images.pexels.com/photos/47730/the-ball-stadion-football-the-pitch-47730.jpeg?w=600",
                    "Professional football", "4.3", "sports");
            insertProductDirect(db, "Cooking Pan", 5,
                    "https://images.pexels.com/photos/3952047/pexels-photo-3952047.jpeg?w=600",
                    "Non-stick kitchen pan", "4.4", "home");

            insertProductDirect(db, "Wooden Bookshelf", 2,
                    "https://images.pexels.com/photos/1571460/pexels-photo-1571460.jpeg?w=600",
                    "Durable oak bookshelf", "4.6", "home decor");

            insertProductDirect(db, "Lipstick Set", 35,
                    "https://images.pexels.com/photos/415829/pexels-photo-415829.jpeg?w=600",
                    "Premium matte lipstick collection", "4.5", "personal care");

            insertProductDirect(db, "Children’s Toy Car", 60,
                    "https://images.pexels.com/photos/168866/pexels-photo-168866.jpeg?w=600",
                    "Remote-controlled toy car", "4.2", "kids");

            insertProductDirect(db, "Yoga Mat", 30,
                    "https://images.pexels.com/photos/3823039/pexels-photo-3823039.jpeg?w=600",
                    "Eco-friendly yoga mat", "4.7", "fitness");
        }
    }
    private void insertProductDirect(SQLiteDatabase db, String name, double price, String img_url, String description, String rating, String type) {
        ContentValues product = new ContentValues();
        product.put(PRODUCT_NAME, name);
        product.put(PRODUCT_PRICE, price);
        product.put(PRODUCT_IMAGE, img_url);
        product.put(PRODUCT_DESC, description);
        product.put(PRODUCT_RATING, rating);
        product.put(PRODUCT_TYPE, type);
        db.insert(PRODUCTS, null, product);
    }
    private void insertInitialPopularProducts(SQLiteDatabase db) {
        if (isTableEmpty(db, POPULAR)) {
            insertPopularProductDirect(db, "Adidas Sneakers", 110,
                    "https://images.pexels.com/photos/2529148/pexels-photo-2529148.jpeg?w=600",
                    "Comfortable sneakers", "4.6", "fashion");

            insertPopularProductDirect(db, "iPhone 14", 1200,
                    "https://images.pexels.com/photos/3945655/pexels-photo-3945655.jpeg?w=600",
                    "Apple flagship smartphone", "4.8", "gadgets");

            insertPopularProductDirect(db, "Casual T-shirt", 30,
                    "https://images.pexels.com/photos/2983464/pexels-photo-2983464.jpeg?w=600",
                    "Soft cotton T-shirt", "4.5", "fashion");
            insertPopularProductDirect(db, "Sony WH-1000XM5 Headphones", 399,
                    "https://images.pexels.com/photos/3394658/pexels-photo-3394658.jpeg?w=600",
                    "Noise-cancelling wireless headphones", "4.7", "gadgets");

            insertPopularProductDirect(db, "Leather Handbag", 180,
                    "https://images.pexels.com/photos/322207/pexels-photo-322207.jpeg?w=600",
                    "Stylish premium leather handbag", "4.6", "fashion");

            insertPopularProductDirect(db, "Gaming Laptop", 1500,
                    "https://images.pexels.com/photos/18105/pexels-photo.jpg?w=600",
                    "High-performance gaming laptop", "4.8", "gadgets");

            insertPopularProductDirect(db, "Smartwatch", 250,
                    "https://images.pexels.com/photos/267394/pexels-photo-267394.jpeg?w=600",
                    "Fitness tracking smartwatch", "4.5", "gadgets");

            insertPopularProductDirect(db, "Kitchen Blender", 95,
                    "https://images.pexels.com/photos/4045691/pexels-photo-4045691.jpeg?w=600",
                    "Multi-speed kitchen blender", "4.4", "home");
        }
    }
    private void insertPopularProductDirect(SQLiteDatabase db, String name, double price, String img_url, String description, String rating, String type) {
        ContentValues popular = new ContentValues();
        popular.put(POPULAR_NAME, name);
        popular.put(POPULAR_PRICE, price);
        popular.put(POPULAR_IMAGE, img_url);
        popular.put(POPULAR_DESC, description);
        popular.put(POPULAR_RATING, rating);
        popular.put(POPULAR_TYPE, type);
        db.insert(POPULAR, null, popular);
    }
    private void insertInitialShowAllProducts(SQLiteDatabase db) {
        if (isTableEmpty(db, SHOW_ALL)) {
            insertShowAllDirect(db, "Apple Watch", 399,
                    "https://images.pexels.com/photos/267394/pexels-photo-267394.jpeg?w=600",
                    "Smart fitness watch", "4.8", "gadgets");

            insertShowAllDirect(db, "Gaming Laptop", 1299,
                    "https://images.pexels.com/photos/18105/pexels-photo.jpg?w=600",
                    "High-performance laptop", "4.7", "gadgets");
            insertShowAllDirect(db, "Nike Running Shoes", 120,
                    "https://images.pexels.com/photos/2529148/pexels-photo-2529148.jpeg?w=600",
                    "Lightweight running shoes", "4.5", "fashion");

            insertShowAllDirect(db, "Leather Jacket", 199,
                    "https://images.pexels.com/photos/2983464/pexels-photo-2983464.jpeg?w=600",
                    "Stylish leather jacket", "4.6", "fashion");

            insertShowAllDirect(db, "Kitchen Blender", 95,
                    "https://images.pexels.com/photos/4045691/pexels-photo-4045691.jpeg?w=600",
                    "Multi-speed kitchen blender", "4.4", "home");

            insertShowAllDirect(db, "Children’s Toy Car", 60,
                    "https://images.pexels.com/photos/168866/pexels-photo-168866.jpeg?w=600",
                    "Remote-controlled toy car", "4.2", "kids");

            insertShowAllDirect(db, "Yoga Mat", 30,
                    "https://images.pexels.com/photos/3823039/pexels-photo-3823039.jpeg?w=600",
                    "Eco-friendly yoga mat", "4.7", "fitness");
        }
    }
    private void insertShowAllDirect(SQLiteDatabase db, String name, double price, String img_url, String description, String rating, String type) {
        ContentValues showall = new ContentValues();
        showall .put(SHOW_NAME, name);
        showall .put(SHOW_PRICE, price);
        showall .put(SHOW_IMAGE, img_url);
        showall .put(SHOW_DESC, description);
        showall .put(SHOW_RATING, rating);
        showall .put(SHOW_TYPE, type);
        db.insert(SHOW_ALL, null, showall );
    }
    //cart
    public void addToCart(HashMap<String, Object> cartMap) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues addcart = new ContentValues();
        addcart.put(CART_PRODUCT_NAME, (String) cartMap.get("productName"));
        addcart.put(CART_PRODUCT_PRICE, Double.parseDouble(cartMap.get("productPrice").toString()));
        addcart.put(CART_DATE, (String) cartMap.get("currentDate"));
        addcart.put(CART_TIME, (String) cartMap.get("currentTime"));
        addcart.put(CART_QUANTITY, Integer.parseInt(cartMap.get("totalQuantity").toString()));
        addcart.put(CART_TOTAL_PRICE, Double.parseDouble(cartMap.get("totalPrice").toString()));
        db.insert(CART, null, addcart);
        db.close();
    }
    public List<MyCartModel> getAllCartItems() {
        List<MyCartModel> cartList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor allcart = db.rawQuery("SELECT * FROM " + CART, null);

        if (allcart.moveToFirst()) {
            do {
                MyCartModel model = new MyCartModel();
                model.setId(allcart.getInt(allcart.getColumnIndexOrThrow(CART_ID)));
                model.setProductName(allcart.getString(allcart.getColumnIndexOrThrow(CART_PRODUCT_NAME)));
                model.setProductPrice(allcart.getInt(allcart.getColumnIndexOrThrow(CART_PRODUCT_PRICE)));
                model.setCurrentDate(allcart.getString(allcart.getColumnIndexOrThrow(CART_DATE)));
                model.setCurrentTime(allcart.getString(allcart.getColumnIndexOrThrow(CART_TIME)));
                model.setTotalQuantity(allcart.getInt(allcart.getColumnIndexOrThrow(CART_QUANTITY)));
                model.setTotalPrice(allcart.getInt(allcart.getColumnIndexOrThrow(CART_TOTAL_PRICE)));

                cartList.add(model);
            } while (allcart.moveToNext());
        }
        allcart.close();
        db.close();
        return cartList;
    }
    public boolean deleteCartItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(CART, CART_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows > 0;
    }
    public int getCartCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + CART, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return count;
    }
    public void clearCart() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(CART, null, null); // deletes all rows
        db.close();
    }
    //Order
    public boolean insertOrder(String userId, String address, String phone,
                               double amount, String date, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues order = new ContentValues();
        order.put(ORDER_USER_ID, userId);
        order.put(ORDER_ADDRESS, address);
        order.put(ORDER_PHONE, phone);
        order.put(ORDER_TOTAL, amount);
        order.put(ORDER_DATE, date);
        order.put(ORDER_STATUS, status);
        long result = db.insert(ORDERS, null, order);
        return result != -1;
    }
    public List<OrderModel> getAllOrders() {
        List<OrderModel> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor allorder = db.rawQuery("SELECT * FROM " + ORDERS, null);
        if (allorder .moveToFirst()) {
            do {
                int id = allorder .getInt(allorder .getColumnIndexOrThrow(ORDER_ID));
                String userId = allorder .getString(allorder .getColumnIndexOrThrow(ORDER_USER_ID));
                String address = allorder .getString(allorder .getColumnIndexOrThrow(ORDER_ADDRESS));
                String phone = allorder .getString(allorder .getColumnIndexOrThrow(ORDER_PHONE));
                double totalAmount = allorder .getDouble(allorder .getColumnIndexOrThrow(ORDER_TOTAL));
                String date = allorder .getString(allorder .getColumnIndexOrThrow(ORDER_DATE));
                String status = allorder .getString(allorder .getColumnIndexOrThrow(ORDER_STATUS));
                orders.add(new OrderModel(id, userId, address, phone, totalAmount, date, status));
            } while (allorder .moveToNext());
        }
        allorder .close();
        db.close();
        return orders;
    }
    private boolean isTableEmpty(SQLiteDatabase db, String tableName) {
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + tableName, null);
        c.moveToFirst();
        int count = c.getInt(0);
        c.close();
        return count == 0;
    }
}
