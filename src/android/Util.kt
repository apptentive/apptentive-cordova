package com.apptentive.cordova

import android.content.Context
import android.content.pm.PackageManager

object Util {
  /**
   * Helper method for resolving manifest metadata [String] value
   */
  fun getManifestMetadataString(context: Context, key: String): String? {
    try {
      val metaData = context.packageManager.getApplicationInfo(context.packageName, PackageManager.GET_META_DATA).metaData
      return metaData?.getString(key)?.trim()
    } catch (e: Exception) {
      android.util.Log.e("Apptentive", "[CORDOVA] Unexpected error while reading application or package info.")
    }
    return null
  }

  fun getManifestMetadataBoolean(context: Context, key: String, default: Boolean): Boolean {
    try {
      val metaData = context.packageManager.getApplicationInfo(context.packageName, PackageManager.GET_META_DATA).metaData
      return metaData?.getBoolean(key) == true
    } catch (e: Exception) {
      android.util.Log.e("Apptentive", "[CORDOVA] Unexpected error while reading application or package info.", e)
    }
    return default
  }

  fun getManifestMetadataInt(context: Context, key: String): Int? {
    try {
      val metaData = context.packageManager.getApplicationInfo(context.packageName, PackageManager.GET_META_DATA).metaData
      return metaData?.getInt(key)
    } catch (e: Exception) {
      android.util.Log.e("Apptentive", "[CORDOVA] Unexpected error while reading application or package info.", e)
    }
    return null
  }
}