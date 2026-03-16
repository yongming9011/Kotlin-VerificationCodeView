package com.zhangym.verificationcodeview

import android.os.Bundle
import android.text.TextUtils
import android.view.Window
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.zhangym.customview.VerificationCodeView
import java.util.Random

class MainActivity : AppCompatActivity() {

    private lateinit var mCodeView: VerificationCodeView
    private val mRandom = Random()
    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var etVerification: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE)
        setContentView(R.layout.activity_main)

        initViews()
        login()

        mCodeView.setOnClickListener {
            val code = buildString {
                repeat(4) {
                    append(mRandom.nextInt(10))
                }
            }
            mCodeView.verificationText = code
        }

        btnLogin.setOnClickListener {
            login()
        }
    }

    private fun login() {
        val userName = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val verification = etVerification.text.toString().trim()

        if (TextUtils.isEmpty(userName) || TextUtils.isEmpty(password) || TextUtils.isEmpty(verification)) {
            Toast.makeText(this, "请输入完整信息！", Toast.LENGTH_SHORT).show()
        } else if (userName != "zhangym") {
            Toast.makeText(this, "用户名错误", Toast.LENGTH_SHORT).show()
        } else if (password != "123") {
            Toast.makeText(this, "密码错误", Toast.LENGTH_SHORT).show()
        } else if (mCodeView.verificationText != verification) {
            Toast.makeText(this, "验证码错误", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "登录成功！", Toast.LENGTH_SHORT).show()
        }
    }

    private fun initViews() {
        mCodeView = findViewById(R.id.verificationCodeView)
        etUsername = findViewById(R.id.et_username)
        etPassword = findViewById(R.id.et_password)
        etVerification = findViewById(R.id.et_verification)
        btnLogin = findViewById(R.id.btn_login)
    }
}
