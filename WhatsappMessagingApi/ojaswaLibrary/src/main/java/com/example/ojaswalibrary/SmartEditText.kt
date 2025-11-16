package com.example.ojaswalibrary

import android.content.Context
import android.text.InputType
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.example.ojaswalibrary.databinding.SmartEditTextBinding

class SmartEditText @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding = SmartEditTextBinding.inflate(LayoutInflater.from(context), this, true)

    private var validationType: ValidationType = ValidationType.NONE
    private var required: Boolean = false

    fun setupField(
        hint: String,
        inputType: InputTypeType,
        validation: ValidationType = ValidationType.NONE,
        isRequired: Boolean = false
    ) {
        binding.editText.hint = hint
        required = isRequired
        validationType = validation

        binding.editText.inputType = when (inputType) {
            InputTypeType.TEXT -> InputType.TYPE_CLASS_TEXT
            InputTypeType.EMAIL -> InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            InputTypeType.NUMBER -> InputType.TYPE_CLASS_NUMBER
            InputTypeType.PHONE -> InputType.TYPE_CLASS_PHONE
            InputTypeType.PASSWORD -> InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
    }

    fun getText(): String {
        return binding.editText.text?.toString()?.trim().orEmpty()
    }

    fun validate(): Boolean {
        val value = getText()

        // Required Check
        if (required && value.isEmpty()) {
            binding.tvError.error = "This field is required"
            return false
        }

        // Validation Check
        when (validationType) {
            ValidationType.EMAIL -> {
                if (!value.matches(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))) {
                    binding.tvError.error = "Invalid email address"
                    return false
                }
            }

            ValidationType.PHONE -> {
                if (value.length !in 10..12) {
                    binding.tvError.error = "Invalid phone number"
                    return false
                }
            }

            ValidationType.PASSWORD -> {
                if (value.length < 6) {
                    binding.tvError.error = "Password must be at least 6 characters"
                    return false
                }
            }

            ValidationType.NONE -> { /* No check */ }
        }

        binding.tvError.error = null
        return true
    }
}

enum class InputTypeType {
    TEXT, EMAIL, NUMBER, PHONE, PASSWORD
}

enum class ValidationType {
    NONE, EMAIL, PHONE, PASSWORD
}