package com.socialconnect.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.socialconnect.model.Contact;
import java.util.List;

/**
 * 联系人数据访问对象
 */
@Dao
public interface ContactDao {
    @Query("SELECT * FROM contacts ORDER BY lastChatTime DESC")
    LiveData<List<Contact>> getAllContacts();

    @Query("SELECT * FROM contacts ORDER BY lastChatTime DESC")
    List<Contact> getAllContactsSync();

    @Query("SELECT * FROM contacts WHERE id = :id")
    Contact getContactById(long id);

    @Query("SELECT * FROM contacts WHERE phone = :phone")
    Contact getContactByPhone(String phone);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Contact contact);

    @Update
    void update(Contact contact);

    @Delete
    void delete(Contact contact);

    @Query("UPDATE contacts SET lastChatTime = :timestamp, lastMessage = :message WHERE id = :contactId")
    void updateLastMessage(long contactId, long timestamp, String message);

    @Query("UPDATE contacts SET unreadCount = unreadCount + 1 WHERE id = :contactId")
    void incrementUnreadCount(long contactId);

    @Query("UPDATE contacts SET unreadCount = 0 WHERE id = :contactId")
    void clearUnreadCount(long contactId);

    @Query("SELECT * FROM contacts WHERE name LIKE :query OR phone LIKE :query")
    List<Contact> searchContacts(String query);
}
