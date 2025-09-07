package com.ashutosh.learnpython.presentation.ui.chapter

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ChapterDetailFragmentArgs(
  public val chapterId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("chapterId", this.chapterId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("chapterId", this.chapterId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ChapterDetailFragmentArgs {
      bundle.setClassLoader(ChapterDetailFragmentArgs::class.java.classLoader)
      val __chapterId : String?
      if (bundle.containsKey("chapterId")) {
        __chapterId = bundle.getString("chapterId")
        if (__chapterId == null) {
          throw IllegalArgumentException("Argument \"chapterId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"chapterId\" is missing and does not have an android:defaultValue")
      }
      return ChapterDetailFragmentArgs(__chapterId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ChapterDetailFragmentArgs {
      val __chapterId : String?
      if (savedStateHandle.contains("chapterId")) {
        __chapterId = savedStateHandle["chapterId"]
        if (__chapterId == null) {
          throw IllegalArgumentException("Argument \"chapterId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"chapterId\" is missing and does not have an android:defaultValue")
      }
      return ChapterDetailFragmentArgs(__chapterId)
    }
  }
}
