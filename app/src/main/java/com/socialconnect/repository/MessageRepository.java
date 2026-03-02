package com.socialconnect.repository;

import androidx.lifecycle.LiveData;
import com.socialconnect.dao.ContactDao;
import com.socialconnect.dao.MessageDao;
import com.socialconnect.model.Message;
import java.util.List;

/**
 * 消息仓库
 */
public class MessageRepository {
    private MessageDao messageDao;
    private ContactDao contactDao;
    private LiveData<List<Message>> messages;

    public MessageRepository(MessageDao messageDao, ContactDao contactDao) {
        this.messageDao = messageDao;
        this.contactDao = contactDao;
    }

    public LiveData<List<Message>> getMessagesByContactId(long contactId) {
        return messageDao.getMessagesByContactId(contactId);
    }

    public List<Message> getMessagesByContactIdSync(long contactId) {
        return messageDao.getMessagesByContactIdSync(contactId);
    }

    public long insert(Message message) {
        return messageDao.insert(message);
    }

    public void update(Message message) {
        messageDao.update(message);
    }

    public void delete(Message message) {
        messageDao.delete(message);
    }

    public void updateMessageStatus(long messageId, int status) {
        messageDao.updateMessageStatus(messageId, status);
    }

    public void updateContactLastMessage(long contactId, String message) {
        contactDao.updateLastMessage(contactId, System.currentTimeMillis(), message);
    }

    public void clearUnreadCount(long contactId) {
        contactDao.clearUnreadCount(contactId);
    }
}
