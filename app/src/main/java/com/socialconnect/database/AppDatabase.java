package com.socialconnect.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.socialconnect.dao.ContactDao;
import com.socialconnect.dao.MessageDao;
import com.socialconnect.model.Contact;
import com.socialconnect.model.Message;

/**
 * 应用数据库
 */
@Database(entities = {Contact.class, Message.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    public abstract ContactDao contactDao();
    public abstract MessageDao messageDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "socialconnect_database"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
