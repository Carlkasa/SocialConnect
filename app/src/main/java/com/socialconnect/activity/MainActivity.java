package com.socialconnect.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.socialconnect.R;
import com.socialconnect.adapter.ContactAdapter;
import com.socialconnect.model.Contact;
import com.socialconnect.viewmodel.ContactViewModel;
import java.util.ArrayList;
import java.util.List;

/**
 * 主活动 - 联系人列表
 */
public class MainActivity extends AppCompatActivity {
    private RecyclerView contactRecyclerView;
    private ContactAdapter contactAdapter;
    private ContactViewModel contactViewModel;
    private EditText searchEditText;
    private FloatingActionButton addContactFab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupViewModel();
        setupListeners();
    }

    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        searchEditText = findViewById(R.id.searchEditText);
        contactRecyclerView = findViewById(R.id.contactRecyclerView);
        addContactFab = findViewById(R.id.addContactFab);
    }

    private void setupRecyclerView() {
        contactRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        contactAdapter = new ContactAdapter(new ArrayList<>(), contact -> {
            // 点击联系人，打开聊天界面
            Intent intent = new Intent(MainActivity.this, ChatActivity.class);
            intent.putExtra("contact_id", contact.getId());
            intent.putExtra("contact_name", contact.getName());
            startActivity(intent);
        });
        contactRecyclerView.setAdapter(contactAdapter);
    }

    private void setupViewModel() {
        contactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);
        contactViewModel.getAllContacts().observe(this, contacts -> {
            contactAdapter.setData(contacts);
        });
    }

    private void setupListeners() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                contactAdapter.filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        addContactFab.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddContactActivity.class);
            startActivity(intent);
        });
    }
}
