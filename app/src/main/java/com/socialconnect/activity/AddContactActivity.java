package com.socialconnect.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.textfield.TextInputEditText;
import com.socialconnect.R;
import com.socialconnect.model.Contact;
import com.socialconnect.viewmodel.ContactViewModel;

/**
 * 添加联系人活动
 */
public class AddContactActivity extends AppCompatActivity {
    private TextInputEditText nameEditText;
    private TextInputEditText phoneEditText;
    private Button saveButton;
    private Button cancelButton;
    private ContactViewModel contactViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        contactViewModel = new ViewModelProvider(this).get(ContactViewModel.class);

        initViews();
        setupToolbar();
        setupListeners();
    }

    private void initViews() {
        nameEditText = findViewById(R.id.nameEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        saveButton = findViewById(R.id.saveButton);
        cancelButton = findViewById(R.id.cancelButton);
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.add_contact);
    }

    private void setupListeners() {
        saveButton.setOnClickListener(v -> saveContact());
        cancelButton.setOnClickListener(v -> finish());
    }

    private void saveContact() {
        String name = nameEditText.getText().toString().trim();
        String phone = phoneEditText.getText().toString().trim();

        if (name.isEmpty()) {
            nameEditText.setError("请输入姓名");
            return;
        }

        if (phone.isEmpty()) {
            phoneEditText.setError("请输入手机号");
            return;
        }

        // 检查联系人是否已存在
        Contact existingContact = contactViewModel.getContactByPhone(phone);
        if (existingContact != null) {
            Toast.makeText(this, R.string.contact_exists, Toast.LENGTH_SHORT).show();
            return;
        }

        Contact contact = new Contact(name, phone, null);
        contactViewModel.insertContact(contact);

        Toast.makeText(this, R.string.contact_added, Toast.LENGTH_SHORT).show();
        finish();
    }
}
