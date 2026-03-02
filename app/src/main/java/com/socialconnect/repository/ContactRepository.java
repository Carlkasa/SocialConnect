package com.socialconnect.repository;

import androidx.lifecycle.LiveData;
import com.socialconnect.dao.ContactDao;
import com.socialconnect.model.Contact;
import java.util.List;

/**
 * 联系人仓库
 */
public class ContactRepository {
    private ContactDao contactDao;
    private LiveData<List<Contact>> allContacts;

    public ContactRepository(ContactDao contactDao) {
        this.contactDao = contactDao;
        this.allContacts = contactDao.getAllContacts();
    }

    public LiveData<List<Contact>> getAllContacts() {
        return allContacts;
    }

    public List<Contact> getAllContactsSync() {
        return contactDao.getAllContactsSync();
    }

    public Contact getContactById(long id) {
        return contactDao.getContactById(id);
    }

    public Contact getContactByPhone(String phone) {
        return contactDao.getContactByPhone(phone);
    }

    public long insert(Contact contact) {
        return contactDao.insert(contact);
    }

    public void update(Contact contact) {
        contactDao.update(contact);
    }

    public void delete(Contact contact) {
        contactDao.delete(contact);
    }

    public void updateLastMessage(long contactId, long timestamp, String message) {
        contactDao.updateLastMessage(contactId, timestamp, message);
    }

    public void clearUnreadCount(long contactId) {
        contactDao.clearUnreadCount(contactId);
    }
}
