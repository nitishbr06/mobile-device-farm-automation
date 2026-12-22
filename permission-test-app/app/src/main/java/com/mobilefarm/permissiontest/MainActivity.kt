
package com.mobilefarm.permissiontest

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.view.inputmethod.EditorInfo

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }

        layout.addView(TextView(this).apply {
            text = "Mobile Device Farm - Permission Tests"
            textSize = 22f
        })

        addPermissionButton(layout, "Request Camera Permission",
            Manifest.permission.CAMERA, 101)

        addPermissionButton(layout, "Request Microphone Permission",
            Manifest.permission.RECORD_AUDIO, 102)

        addPermissionButton(layout, "Request Location Permission",
            Manifest.permission.ACCESS_FINE_LOCATION, 103)

        layout.addView(TextView(this).apply {
            text = "Keyboard Interaction Tests"
            textSize = 22f
        })

        val firstInput = EditText(this).apply {
            hint = "Enter test text"
            contentDescription = "keyboard_test_input"
            isSingleLine = true
            textSize = 16f
            imeOptions = EditorInfo.IME_ACTION_NEXT
        }

        val secondInput = EditText(this).apply {
            hint = "Enter second test text"
            contentDescription = "keyboard_test_input_second"
            isSingleLine = true
            textSize = 16f
            imeOptions = EditorInfo.IME_ACTION_DONE
        }

        layout.addView(firstInput)
        layout.addView(secondInput)

        firstInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                secondInput.requestFocus()
                true
            } else {
                false
            }
        }

        secondInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE)
                        as InputMethodManager
                imm.hideSoftInputFromWindow(secondInput.windowToken, 0)
                true
            } else {
                false
            }
        }

        layout.addView(Button(this).apply {
            text = "Submit Text"
            setOnClickListener {
                val enteredText = firstInput.text.toString()

                Toast.makeText(
                    this@MainActivity,
                    "Submitted: $enteredText",
                    Toast.LENGTH_SHORT
                ).show()

                val imm = getSystemService(
                    Context.INPUT_METHOD_SERVICE
                ) as InputMethodManager

                imm.hideSoftInputFromWindow(firstInput.windowToken, 0)
            }
        })

        setContentView(layout)
    }

    private fun addPermissionButton(
        layout: LinearLayout,
        label: String,
        permission: String,
        requestCode: Int
    ) {
        layout.addView(Button(this).apply {
            text = label
            setOnClickListener {
                if (checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED) {
                    Toast.makeText(
                        this@MainActivity,
                        "$label already granted",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    requestPermissions(arrayOf(permission), requestCode)
                }
            }
        })
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        val result = if (grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) "GRANTED" else "DENIED"

        Toast.makeText(this, "Permission result: $result", Toast.LENGTH_LONG).show()
    }
}
