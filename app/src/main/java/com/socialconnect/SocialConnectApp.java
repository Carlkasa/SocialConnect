package com.socialconnect;

import android.app.Application;
import com.socialconnect.database.AppDatabase;
import com.socialconnect.model.Contact;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;

/**
 * 应用主类
 */
public class SocialConnectApp extends Application {
    private AppDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        database = AppDatabase.getInstance(this);
        initializeSampleData();
    }

    public AppDatabase getDatabase() {
        return database;
    }

    /**
     * 初始化示例数据
     */
    private void initializeSampleData() {
        Executors.newSingleThreadExecutor().execute(() -> {
            if (database.contactDao().getAllContactsSync().isEmpty()) {
                List<Contact> sampleContacts = Arrays.asList(
                    new Contact("张三", "13800138001", "avatar1"),
                    new Contact("李四", "13800138002", "avatar2"),
                    new Contact("王五", "13800138003", "avatar3"),
                    new Contact("赵六", "13800138004", "avatar4")
                );

                for (Contact contact : sampleContacts) {
                    database.contactDao().insert(contact);
                }
            }
        });
    }
}
