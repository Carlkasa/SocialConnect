package com.socialconnect.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.socialconnect.model.Message;
import java.util.List;

/**
 * 消息数据访问对象
 */
@Dao
public interface MessageDao {
    @Query("SELECT * FROM messages WHERE contactId = :contactId ORDER BY timestamp ASC")
    LiveData<List<Message>> getMessagesByContactId(long contactId);

    @Query("SELECT * FROM messages WHERE contactId = :contactId ORDER BY timestamp ASC")
    List<Message> getMessagesByContactIdSync(long contactId);

    @Query("SELECT * FROM messages ORDER BY timestamp DESC LIMIT 1")
    Message getLastMessage();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Message message);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    List<Long> insertAll(List<Message> messages);

    @Update
    void update(Message message);

    @Delete
    void delete(Message message);

    @Query("UPDATE messages SET status = :status WHERE id = :messageId")
    void updateMessageStatus(long messageId, int status);

    @Query("DELETE FROM messages WHERE contactId = :contactId")
    void deleteMessagesByContactId(long contactId);

    @Query("SELECT COUNT(*) FROM messages WHERE contactId = :contactId")
    int getMessageCount(long contactId);
}
