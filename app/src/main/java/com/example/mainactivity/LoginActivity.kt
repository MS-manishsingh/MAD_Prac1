package com.example.MainActivity

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    val TAG = "LoginActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        display(msg="onCreate Method is called: ")
    }

    override fun onStart() {
        display(msg = "onStart method is called")
        super.onStart()
    }

    override fun onRestart() {
        display(msg="onRestart method is called")
        super.onRestart()
    }



    override fun onResume() {
        display(msg = "onresume methods is called")
        super.onResume()
    }
    override fun onPause() {
        display("onpause methode is called")
        super.onPause()
    }

    override fun onStop() {
        display(msg = "onstop methods is called")
        super.onStop()

    }


    override fun onDestroy() {
        display(msg="ondestroy methods is called")
        super.onDestroy()
    }


    fun display(msg:String){
        Log.i(TAG, msg)
        Toast.makeText( this, msg, Toast.LENGTH_SHORT).show()
    }
}