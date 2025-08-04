package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivityLoginBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class LoginActivity : AppCompatActivity() {
    lateinit var loginBinding: ActivityLoginBinding
    lateinit var databaseReference: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        loginBinding= ActivityLoginBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(loginBinding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        loginBinding.btnLogin.setOnClickListener {
            val uniqueId=loginBinding.edUniqueId.text.toString()

            if (uniqueId.isNotEmpty()){
                databaseReference= FirebaseDatabase.getInstance("https://contactmanager-68a49-default-rtdb.firebaseio.com/").getReference("Users")
                databaseReference.child(uniqueId).get().addOnSuccessListener {
                    val intent= Intent(this, UserContacts::class.java)
                    startActivity(intent)

                }
                } else
            {
                Toast.makeText(this,"Failled to get id", Toast.LENGTH_SHORT).show()

            }




        }
    }
}