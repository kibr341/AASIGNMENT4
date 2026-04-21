package com.example.myassignment4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Scaffold(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Blue)
            ) { innerPadding ->

                NoteInput(
                    modifier = Modifier.padding(innerPadding),

                    onSave = { id, title, description ->


                        println("=== NOTE SAVED ===")
                        println("ID: $id")
                        println("Title: $title")
                        println("Description: $description")
                    },

                    onCancel = {


                        println("=== CANCEL CLICKED ===")
                    }
                )
            }
        }
            }
        }


