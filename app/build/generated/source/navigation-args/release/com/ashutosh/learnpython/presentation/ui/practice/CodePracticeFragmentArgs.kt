package com.ashutosh.learnpython.presentation.ui.practice

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import kotlin.String
import kotlin.jvm.JvmStatic

public data class CodePracticeFragmentArgs(
  public val challengeId: String? = null,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("challengeId", this.challengeId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("challengeId", this.challengeId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): CodePracticeFragmentArgs {
      bundle.setClassLoader(CodePracticeFragmentArgs::class.java.classLoader)
      val __challengeId : String?
      if (bundle.containsKey("challengeId")) {
        __challengeId = bundle.getString("challengeId")
      } else {
        __challengeId = null
      }
      return CodePracticeFragmentArgs(__challengeId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): CodePracticeFragmentArgs {
      val __challengeId : String?
      if (savedStateHandle.contains("challengeId")) {
        __challengeId = savedStateHandle["challengeId"]
      } else {
        __challengeId = null
      }
      return CodePracticeFragmentArgs(__challengeId)
    }
  }
}
