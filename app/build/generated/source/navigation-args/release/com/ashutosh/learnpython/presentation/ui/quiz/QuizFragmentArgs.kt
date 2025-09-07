package com.ashutosh.learnpython.presentation.ui.quiz

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class QuizFragmentArgs(
  public val quizId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("quizId", this.quizId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("quizId", this.quizId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): QuizFragmentArgs {
      bundle.setClassLoader(QuizFragmentArgs::class.java.classLoader)
      val __quizId : String?
      if (bundle.containsKey("quizId")) {
        __quizId = bundle.getString("quizId")
        if (__quizId == null) {
          throw IllegalArgumentException("Argument \"quizId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"quizId\" is missing and does not have an android:defaultValue")
      }
      return QuizFragmentArgs(__quizId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): QuizFragmentArgs {
      val __quizId : String?
      if (savedStateHandle.contains("quizId")) {
        __quizId = savedStateHandle["quizId"]
        if (__quizId == null) {
          throw IllegalArgumentException("Argument \"quizId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"quizId\" is missing and does not have an android:defaultValue")
      }
      return QuizFragmentArgs(__quizId)
    }
  }
}
