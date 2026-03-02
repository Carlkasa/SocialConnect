package com.socialconnect.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.socialconnect.SocialConnectApp;
import com.socialconnect.model.Message;
import com.socialconnect.repository.MessageRepository;
import java.util.List;

/**
 * 聊天 ViewModel
 */
public class ChatViewModel extends AndroidViewModel {
    private MessageRepository repository;
    private LiveData<List<Message>> messages;
    private long contactId;

    public ChatViewModel(@NonNull Application application) {
        super(application);
        SocialConnectApp app = (SocialConnectApp) application;
        repository = new MessageRepository(app.getDatabase().messageDao(), app.getDatabase().contactDao());
    }

    public void setContactId(long contactId) {
        this.contactId = contactId;
        messages = repository.getMessagesByContactId(contactId);
    }

    public LiveData<List<Message>> getMessages() {
        return messages;
    }

    public void insertMessage(Message message) {
        new Thread(() -> {
            long id = repository.insert(message);
            message.setId(id);

            // 更新联系人的最后消息
            repository.updateContactLastMessage(contactId, message.getContent());
        }).start();
    }

    public void updateMessage(Message message) {
        new Thread(() -> repository.update(message)).start();
    }

    public void deleteMessage(Message message) {
        new Thread(() -> repository.delete(message)).start();
    }
}
