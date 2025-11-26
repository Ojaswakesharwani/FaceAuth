package com.example.faceauth.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

object ImageUtils {

    private const val STORED_FACE_NAME = "aadhaar_face.jpg"

    /** Convert URI → Bitmap */
    fun uriToBitmap(context: Context, uri: Uri): Bitmap? {
        return try {
            context.contentResolver.openInputStream(uri).use { input ->
                BitmapFactory.decodeStream(input)
            }
        } catch (e: Exception) {
            Log.e("ImageUtils", "Failed to convert URI to Bitmap: $e")
            null
        }
    }

    /** Store extracted face in internal storage */
    fun storeBitmap(context: Context, bitmap: Bitmap): Boolean {
        return try {
            val file = File(context.filesDir, STORED_FACE_NAME)
            val stream = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, stream)

            FileOutputStream(file).use { fos ->
                fos.write(stream.toByteArray())
            }
            Log.d("ImageUtils", "Face saved successfully: ${file.absolutePath}")
            true
        } catch (e: Exception) {
            Log.e("ImageUtils", "Face store failed: $e")
            false
        }
    }

    /** Retrieve saved face image */
    fun getStoredBitmap(context: Context): Bitmap? {
        return try {
            val file = File(context.filesDir, STORED_FACE_NAME)
            if (!file.exists()) return null
            BitmapFactory.decodeFile(file.absolutePath)
        } catch (e: Exception) {
            Log.e("ImageUtils", "Load stored face failed: $e")
            null
        }
    }
}
