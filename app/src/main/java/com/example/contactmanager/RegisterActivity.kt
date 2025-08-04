package com.example.contactmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactmanager.databinding.ActivityRegisterBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class RegisterActivity : AppCompatActivity() {
    private lateinit var registerBinding: ActivityRegisterBinding
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // Moved before binding
        registerBinding = ActivityRegisterBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(registerBinding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        registerBinding.button.setOnClickListener {
            val name = registerBinding.etName.text.toString().trim()
            val email = registerBinding.etEmail.text.toString().trim()
            val uniqueId = registerBinding.etUniqueId.text.toString().trim()

//            // Input validation
//            if (name.isEmpty() || email.isEmpty() || uniqueId.isEmpty()) {
//                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener
//            }
//
//            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
//                Toast.makeText(this, "Invalid email format", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener
//            }
//
//            // Sanitize uniqueId (basic example, extend as needed)
//            if (uniqueId.contains("[/.#$\\[\\]]".toRegex())) {
//                Toast.makeText(this, "Unique ID contains invalid characters", Toast.LENGTH_SHORT).show()
//                return@setOnClickListener
//            }

            val user = User(name, email, uniqueId)
            databaseReference = FirebaseDatabase.getInstance("https://contactmanager-68a49-default-rtdb.firebaseio.com/").getReference("Users")
            databaseReference.child(uniqueId).setValue(user)
                .addOnSuccessListener {
                   val intent= Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Your data was not stored successfully", Toast.LENGTH_SHORT).show()
                }
        }

        registerBinding.tvLogin.setOnClickListener {
            val intent=Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}