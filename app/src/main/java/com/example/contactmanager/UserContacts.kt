package com.example.contactmanager

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivityUserContactsBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class UserContacts : AppCompatActivity() {
    lateinit var userContactsBinding: ActivityUserContactsBinding
    lateinit var databaseReference: DatabaseReference
    lateinit var dialog: Dialog
    override fun onCreate(savedInstanceState: Bundle?) {
        userContactsBinding= ActivityUserContactsBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(userContactsBinding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        dialog= Dialog(this)
        dialog.setContentView(R.layout.customize_layout)
        dialog.window?.setBackgroundDrawable(getDrawable(R.drawable.style_layout))

        userContactsBinding.btnAdd.setOnClickListener {
            val name=userContactsBinding.edName.text.toString()
            val email=userContactsBinding.edEmail.text.toString()
            val phone=userContactsBinding.edPhone.text.toString()
            dialog.show()

            val userData= UserData(name,email,phone)
            databaseReference= FirebaseDatabase.getInstance().getReference("Contacts")
            databaseReference.child(phone).setValue(userData).addOnSuccessListener {

            }.addOnFailureListener {
                Toast.makeText(this," Not Added Succefully", Toast.LENGTH_SHORT).show()

            }

        }
    }
}