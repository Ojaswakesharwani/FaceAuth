package com.example.customlib


import android.content.Context
import android.text.InputType
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.example.customlib.databinding.SmartEditTextBinding

/**
 * A custom reusable EditText component with:
 * - Predefined UI
 * - Flexible input types
 * - Optional validation rules
 * - Required field support
 *
 * Usage:
 * smartEditText.setupField("Email", InputTypeType.EMAIL, ValidationType.EMAIL, true)
 */
class SmartEditText @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    // Bind to the custom view XML layout using ViewBinding
    private val binding = SmartEditTextBinding.inflate(LayoutInflater.from(context), this, true)

    // Store selected validation type (default NONE)
    private var validationType: ValidationType = ValidationType.NONE

    // Determines if this field must be filled before submission
    private var required: Boolean = false


    /**
     * Configures the input field with hint, input type, validation rules and required state
     *
     * @param hint Text shown inside the field as placeholder/label
     * @param inputType Determines what keyboard & data type the user enters
     * @param validation Optional validation logic (Default: NONE)
     * @param isRequired If true, field cannot be left empty
     */
    fun setupField(
        hint: String,
        inputType: InputTypeType,
        validation: ValidationType = ValidationType.NONE,
        isRequired: Boolean = false
    ) {
        binding.editText.hint = hint
        required = isRequired
        validationType = validation

        // Set keyboard/input type based on InputTypeType enum
        binding.editText.inputType = when (inputType) {
            InputTypeType.TEXT -> InputType.TYPE_CLASS_TEXT
            InputTypeType.EMAIL -> InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            InputTypeType.NUMBER -> InputType.TYPE_CLASS_NUMBER
            InputTypeType.PHONE -> InputType.TYPE_CLASS_PHONE
            InputTypeType.PASSWORD -> InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
    }


    /**
     * Returns trimmed text input value
     * @return String value entered by the user
     */
    fun getText(): String {
        return binding.editText.text?.toString()?.trim().orEmpty()
    }


    /**
     * Validates the input field based on:
     * - Required check
     * - Validation rule (email, phone, password)
     *
     * @return true if input is valid, otherwise false
     */
    fun validate(): Boolean {
        val value = getText()

        // Check if required but empty
        if (required && value.isEmpty()) {
            binding.tvError.error = "This field is required"
            return false
        }

        // Apply selected validation rule
        when (validationType) {
            ValidationType.EMAIL -> {
                val emailPattern = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
                if (!value.matches(emailPattern)) {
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

            ValidationType.NONE -> {
                // No validation applied
            }
        }

        // Clear error if all checks pass
        binding.tvError.error = null
        return true
    }
}


/**
 * Defines the supported input type variations for the SmartEditText component.
 */
enum class InputTypeType {
    TEXT, EMAIL, NUMBER, PHONE, PASSWORD
}


/**
 * Defines validation rules that can be applied to the input value.
 */
enum class ValidationType {
    NONE, EMAIL, PHONE, PASSWORD
}
