package com.socialconnect.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * 消息实体类
 */
@Entity(tableName = "messages")
public class Message {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private long contactId;
    private String content;
    private boolean isSentByMe;
    private long timestamp;
    private int status; // 0: 发送中，1: 已发送，2: 已读

    public Message() {
        this.timestamp = System.currentTimeMillis();
        this.status = 1;
    }

    public Message(long contactId, String content, boolean isSentByMe) {
        this.contactId = contactId;
        this.content = content;
        this.isSentByMe = isSentByMe;
        this.timestamp = System.currentTimeMillis();
        this.status = 1;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getContactId() { return contactId; }
    public void setContactId(long contactId) { this.contactId = contactId; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public boolean isSentByMe() { return isSentByMe; }
    public void setSentByMe(boolean sentByMe) { isSentByMe = sentByMe; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}
