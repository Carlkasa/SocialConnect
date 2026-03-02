package com.socialconnect.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.socialconnect.R;
import com.socialconnect.adapter.MessageAdapter;
import com.socialconnect.model.Message;
import com.socialconnect.viewmodel.ChatViewModel;
import java.util.ArrayList;

/**
 * 聊天活动
 */
public class ChatActivity extends AppCompatActivity {
    private RecyclerView messageRecyclerView;
    private EditText messageEditText;
    private ImageButton sendButton;
    private TextView emptyMessageTextView;
    private MessageAdapter messageAdapter;
    private ChatViewModel chatViewModel;
    private long contactId;
    private String contactName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        contactId = getIntent().getLongExtra("contact_id", -1);
        contactName = getIntent().getStringExtra("contact_name");

        initViews();
        setupToolbar();
        setupRecyclerView();
        setupViewModel();
        setupListeners();
    }

    private void initViews() {
        messageRecyclerView = findViewById(R.id.messageRecyclerView);
        messageEditText = findViewById(R.id.messageEditText);
        sendButton = findViewById(R.id.sendButton);
        emptyMessageTextView = findViewById(R.id.emptyMessageTextView);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(contactName);
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        messageRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        messageAdapter = new MessageAdapter(new ArrayList<>());
        messageRecyclerView.setAdapter(messageAdapter);
    }

    private void setupViewModel() {
        chatViewModel = new ViewModelProvider(this).get(ChatViewModel.class);
        chatViewModel.setContactId(contactId);

        chatViewModel.getMessages().observe(this, messages -> {
            messageAdapter.setData(messages);

            if (messages.isEmpty()) {
                emptyMessageTextView.setVisibility(View.VISIBLE);
                messageRecyclerView.setVisibility(View.GONE);
            } else {
                emptyMessageTextView.setVisibility(View.GONE);
                messageRecyclerView.setVisibility(View.VISIBLE);
                messageRecyclerView.scrollToPosition(messages.size() - 1);
            }
        });
    }

    private void setupListeners() {
        sendButton.setOnClickListener(v -> sendMessage());

        messageEditText.setOnEditorActionListener((v, actionId, event) -> {
            sendMessage();
            return true;
        });
    }

    private void sendMessage() {
        String content = messageEditText.getText().toString().trim();
        if (content.isEmpty()) {
            return;
        }

        Message message = new Message(contactId, content, true);
        chatViewModel.insertMessage(message);

        messageEditText.setText("");

        // 模拟自动回复
        simulateReply();
    }

    private void simulateReply() {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            String[] replies = {
                "好的，收到了！",
                "嗯嗯，明白了~",
                "好的，稍后回复你",
                "哈哈哈哈",
                "真的吗？",
                "我也这么觉得！",
                "有意思~",
                "在忙，晚点说"
            };
            String reply = replies[(int) (Math.random() * replies.length)];
            Message replyMessage = new Message(contactId, reply, false);
            chatViewModel.insertMessage(replyMessage);
        }, 1000 + (int) (Math.random() * 2000));
    }
}
