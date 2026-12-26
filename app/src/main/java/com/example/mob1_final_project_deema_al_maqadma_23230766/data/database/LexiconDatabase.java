package com.example.mob1_final_project_deema_al_maqadma_23230766.data.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.mob1_final_project_deema_al_maqadma_23230766.R;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.dao.BookDao;
import com.example.mob1_final_project_deema_al_maqadma_23230766.data.entity.BookEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * قاعدة بيانات Room الرئيسية (Singleton) مع تعبئة أولية للكتب عند أول تشغيل.
 */
@Database(entities = {BookEntity.class}, version = 2, exportSchema = false)
public abstract class LexiconDatabase extends RoomDatabase {

    public abstract BookDao bookDao();

    private static volatile LexiconDatabase INSTANCE;

    // خيط خلفي لتنفيذ عمليات القراءة/الكتابة بعيداً عن الـ UI Thread
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static LexiconDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (LexiconDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    LexiconDatabase.class,
                                    "lexicon_shelf_database"
                            )
                            .addCallback(seedDatabaseCallback)
                            .fallbackToDestructiveMigration(true)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    // تعبئة قاعدة البيانات بـ 17 كتاباً مطابقاً للصور الموجودة في drawable عند أول تثبيت
    private static final RoomDatabase.Callback seedDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            databaseWriteExecutor.execute(() -> {
                BookDao dao = INSTANCE.bookDao();

                // Technology
                dao.insertBook(new BookEntity("Clean Code", "Robert C. Martin", "Technology",
                        "A handbook of agile software craftsmanship covering clean naming, functions, and SOLID principles.",
                        "", "Reading", 4.8f, "https://www.goodreads.com/book/show/3735293-clean-code", R.drawable.book_clean_code));
                dao.insertBook(new BookEntity("Designing Data-Intensive Applications", "Martin Kleppmann", "Technology",
                        "The big ideas behind reliable, scalable, and maintainable distributed systems.",
                        "", "To Read", 4.9f, "https://dataintensive.net/", R.drawable.book_ddia));
                dao.insertBook(new BookEntity("Design Patterns", "Erich Gamma et al.", "Technology",
                        "Elements of reusable object-oriented software architecture.",
                        "", "To Read", 4.6f, "https://refactoring.guru/design-patterns", R.drawable.book_design_patterns));
                dao.insertBook(new BookEntity("The Pragmatic Programmer", "Andrew Hunt & David Thomas", "Technology",
                        "Practical journey to mastery in modern software engineering.",
                        "", "Completed", 4.7f, "https://pragprog.com/", R.drawable.book_pragmatic));
                dao.insertBook(new BookEntity("Refactoring", "Martin Fowler", "Technology",
                        "Improving the design of existing code without changing its behavior.",
                        "", "To Read", 4.7f, "https://refactoring.com/", R.drawable.book_refactoring));
                dao.insertBook(new BookEntity("Android Programming", "Big Nerd Ranch", "Technology",
                        "Hands-on guide to building robust Android applications.",
                        "", "Reading", 4.6f, "https://developer.android.com/docs", R.drawable.book_android_programming));

                // Medicine
                dao.insertBook(new BookEntity("Human Anatomy & Physiology", "Elaine N. Marieb", "Medicine",
                        "Comprehensive foundation of human body structure and function.",
                        "", "To Read", 4.5f, "https://www.ncbi.nlm.nih.gov/", R.drawable.book_anatomy));
                dao.insertBook(new BookEntity("Textbook of Medical Physiology", "Guyton and Hall", "Medicine",
                        "Classic reference covering cellular, organ, and systemic physiology.",
                        "", "To Read", 4.8f, "https://www.ncbi.nlm.nih.gov/", R.drawable.book_physiology));

                // Psychology
                dao.insertBook(new BookEntity("Atomic Habits", "James Clear", "Psychology",
                        "An easy and proven way to build good habits and break bad ones.",
                        "", "Completed", 4.8f, "https://jamesclear.com/atomic-habits", R.drawable.book_atomic_habits));
                dao.insertBook(new BookEntity("Thinking, Fast and Slow", "Daniel Kahneman", "Psychology",
                        "Explores the two systems that drive the way we think and decide.",
                        "", "Reading", 4.6f, "https://www.goodreads.com/book/show/11468377-thinking-fast-and-slow", R.drawable.book_thinking_fast));

                // Philosophy
                dao.insertBook(new BookEntity("Meditations", "Marcus Aurelius", "Philosophy",
                        "Private notes on Stoic philosophy, duty, and inner resilience.",
                        "", "Completed", 4.7f, "https://www.goodreads.com/book/show/30659.Meditations", R.drawable.book_meditations));
                dao.insertBook(new BookEntity("Man's Search for Meaning", "Viktor E. Frankl", "Philosophy",
                        "Logotherapy and finding purpose even in the hardest circumstances.",
                        "", "Completed", 4.8f, "https://www.goodreads.com/book/show/4069.Man_s_Search_for_Meaning", R.drawable.book_meaning));

                // Faith
                dao.insertBook(new BookEntity("الرحيق المختوم", "صفي الرحمن المباركفوري", "Faith",
                        "كتاب شامل وموثق في السيرة النبوية الشريفة.",
                        "", "Reading", 4.9f, "https://shamela.ws/", R.drawable.book_rahiq));
                dao.insertBook(new BookEntity("تزكية النفس", "أحمد فريد", "Faith",
                        "دليل عملي لتربية القلب وتزكية النفس وتهذيب السلوك.",
                        "", "To Read", 4.8f, "https://shamela.ws/", R.drawable.book_tazkiyah));

                // Literature
                dao.insertBook(new BookEntity("1984", "George Orwell", "Literature",
                        "Dystopian classic exploring surveillance, truth, and freedom.",
                        "", "Completed", 4.7f, "https://www.goodreads.com/book/show/61439040-1984", R.drawable.book_1984));
                dao.insertBook(new BookEntity("Crime and Punishment", "Fyodor Dostoevsky", "Literature",
                        "Psychological novel about guilt, morality, and redemption.",
                        "", "To Read", 4.8f, "https://www.goodreads.com/book/show/7144.Crime_and_Punishment", R.drawable.book_crime));
                dao.insertBook(new BookEntity("The Brothers Karamazov", "Fyodor Dostoevsky", "Literature",
                        "Philosophical novel examining faith, doubt, and free will.",
                        "", "To Read", 4.9f, "https://www.goodreads.com/book/show/4934.The_Brothers_Karamazov", R.drawable.book_karamazov));
            });
        }
    };
}