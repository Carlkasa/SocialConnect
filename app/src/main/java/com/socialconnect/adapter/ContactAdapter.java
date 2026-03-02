package com.socialconnect.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.socialconnect.R;
import com.socialconnect.model.Contact;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * 联系人列表适配器
 */
public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {
    private List<Contact> contacts = new ArrayList<>();
    private List<Contact> filteredContacts = new ArrayList<>();
    private OnContactClickListener listener;
    private SimpleDateFormat timeFormat;
    private SimpleDateFormat dateFormat;

    public interface OnContactClickListener {
        void onContactClick(Contact contact);
    }

    public ContactAdapter(List<Contact> contacts, OnContactClickListener listener) {
        this.contacts = contacts;
        this.filteredContacts = new ArrayList<>(contacts);
        this.listener = listener;
        this.timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        this.dateFormat = new SimpleDateFormat("MM/dd", Locale.getDefault());
    }

    public void setData(List<Contact> contacts) {
        this.contacts = contacts;
        this.filteredContacts = new ArrayList<>(contacts);
        notifyDataSetChanged();
    }

    public void filter(String query) {
        if (query.isEmpty()) {
            filteredContacts = new ArrayList<>(contacts);
        } else {
            filteredContacts = contacts.stream()
                    .filter(c -> c.getName().toLowerCase().contains(query.toLowerCase()) ||
                            c.getPhone().contains(query))
                    .collect(Collectors.toList());
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = filteredContacts.get(position);
        holder.bind(contact);
    }

    @Override
    public int getItemCount() {
        return filteredContacts.size();
    }

    class ContactViewHolder extends RecyclerView.ViewHolder {
        ImageView avatarImageView;
        TextView nameTextView;
        TextView lastMessageTextView;
        TextView timeTextView;
        TextView unreadCountTextView;

        ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            avatarImageView = itemView.findViewById(R.id.avatarImageView);
            nameTextView = itemView.findViewById(R.id.nameTextView);
            lastMessageTextView = itemView.findViewById(R.id.lastMessageTextView);
            timeTextView = itemView.findViewById(R.id.timeTextView);
            unreadCountTextView = itemView.findViewById(R.id.unreadCountTextView);
        }

        void bind(Contact contact) {
            nameTextView.setText(contact.getName());

            if (contact.getLastMessage() != null && !contact.getLastMessage().isEmpty()) {
                lastMessageTextView.setText(contact.getLastMessage());
                lastMessageTextView.setVisibility(View.VISIBLE);
            } else {
                lastMessageTextView.setVisibility(View.GONE);
            }

            timeTextView.setText(formatTime(contact.getLastChatTime()));

            if (contact.getUnreadCount() > 0) {
                unreadCountTextView.setText(String.valueOf(contact.getUnreadCount()));
                unreadCountTextView.setVisibility(View.VISIBLE);
            } else {
                unreadCountTextView.setVisibility(View.GONE);
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onContactClick(contact);
                }
            });
        }

        private String formatTime(long timestamp) {
            long now = System.currentTimeMillis();
            long diff = now - timestamp;

            if (diff < 60 * 60 * 1000) { // 1 小时内
                return timeFormat.format(new Date(timestamp));
            } else if (diff < 24 * 60 * 60 * 1000) { // 24 小时内
                return timeFormat.format(new Date(timestamp));
            } else {
                return dateFormat.format(new Date(timestamp));
            }
        }
    }
}
