package com.example.mob1_final_project_deema_al_maqadma_23230766.data.local;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// تعريف قاعدة بيانات Room للجدول Book
@Database(entities = {Book.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract BookDao bookDao();

    private static volatile AppDatabase INSTANCE;
    // مسار خلفي لتنفيذ عمليات الحفظ في قاعدة البيانات بعيداً عن الشاشة الرئيسية
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "book_vault_database")
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    // تعبئة بيانات افتتاحية تمثل التخصصات المختلفة عند أول تشغيل للتطبيق (7 قيم مطابقة للـ Model)
    private static final RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            databaseWriteExecutor.execute(() -> {
                BookDao dao = INSTANCE.bookDao();

                // استخدام أيقونة التطبيق الافتراضية R.mipmap.ic_launcher كغلاف مؤقت للكتب
                dao.insert(new Book("Clean Code", "Robert C. Martin", "Technology",
                        "A Handbook of Agile Software Craftsmanship.", "Focus on meaningful names and functions.",
                        "https://www.oreilly.com", R.mipmap.ic_launcher));

                dao.insert(new Book("Human Anatomy & Physiology", "Elaine N. Marieb", "Medicine",
                        "Comprehensive visual guide to human body systems.", "Review cardiovascular chapters.",
                        "https://www.nih.gov", R.mipmap.ic_launcher));

                dao.insert(new Book("Atomic Habits", "James Clear", "Psychology",
                        "Tiny Changes, Remarkable Results.", "Make good habits obvious and attractive.",
                        "https://jamesclear.com", R.mipmap.ic_launcher));

                dao.insert(new Book("Meditations", "Marcus Aurelius", "Philosophy",
                        "Private notes on Stoic philosophy and duty.", "You have power over your mind, not outside events.",
                        "https://plato.stanford.edu", R.mipmap.ic_launcher));

                dao.insert(new Book("The Brothers Karamazov", "Fyodor Dostoevsky", "Literature",
                        "A passionate philosophical novel of spiritual drama.", "Explores faith, doubt, and free will.",
                        "https://gutenberg.org", R.mipmap.ic_launcher));
            });
        }
    };
}