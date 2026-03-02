package com.socialconnect.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 联系人实体类
 */
@Entity(tableName = "contacts")
public class Contact {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String name;
    private String phone;
    private String avatar;
    private long lastChatTime;
    private String lastMessage;
    private int unreadCount;

    public Contact() {
        this.lastChatTime = System.currentTimeMillis();
        this.unreadCount = 0;
    }

    public Contact(String name, String phone, String avatar) {
        this.name = name;
        this.phone = phone;
        this.avatar = avatar;
        this.lastChatTime = System.currentTimeMillis();
        this.unreadCount = 0;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }

    public long getLastChatTime() { return lastChatTime; }
    public void setLastChatTime(long lastChatTime) { this.lastChatTime = lastChatTime; }

    public String getLastMessage() { return lastMessage; }
    public void setLastMessage(String lastMessage) { this.lastMessage = lastMessage; }

    public int getUnreadCount() { return unreadCount; }
    public void setUnreadCount(int unreadCount) { this.unreadCount = unreadCount; }
}
