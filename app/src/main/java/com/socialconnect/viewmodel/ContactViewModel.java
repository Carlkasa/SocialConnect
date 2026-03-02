package com.socialconnect.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.socialconnect.SocialConnectApp;
import com.socialconnect.model.Contact;
import com.socialconnect.repository.ContactRepository;
import java.util.List;

/**
 * 联系人 ViewModel
 */
public class ContactViewModel extends AndroidViewModel {
    private ContactRepository repository;
    private LiveData<List<Contact>> allContacts;

    public ContactViewModel(@NonNull Application application) {
        super(application);
        SocialConnectApp app = (SocialConnectApp) application;
        repository = new ContactRepository(app.getDatabase().contactDao());
        allContacts = repository.getAllContacts();
    }

    public LiveData<List<Contact>> getAllContacts() {
        return allContacts;
    }

    public void insertContact(Contact contact) {
        new Thread(() -> {
            long id = repository.insert(contact);
            contact.setId(id);
        }).start();
    }

    public void updateContact(Contact contact) {
        new Thread(() -> repository.update(contact)).start();
    }

    public void deleteContact(Contact contact) {
        new Thread(() -> repository.delete(contact)).start();
    }

    public Contact getContactByPhone(String phone) {
        return repository.getContactByPhone(phone);
    }

    public Contact getContactById(long id) {
        return repository.getContactById(id);
    }
}
