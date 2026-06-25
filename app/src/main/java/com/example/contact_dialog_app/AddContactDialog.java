package com.example.contact_dialog_app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class AddContactDialog extends Dialog {

    EditText etName, etPhone;

    OnContactAddedListener listener;

    public interface OnContactAddedListener {
        void onContactAdded(String name, String phone);
    }

    public AddContactDialog(Context context,
                            OnContactAddedListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_contact);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);

        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();

            listener.onContactAdded(name, phone);
            dismiss();
        });

        btnCancel.setOnClickListener(v -> dismiss());
    }
}
