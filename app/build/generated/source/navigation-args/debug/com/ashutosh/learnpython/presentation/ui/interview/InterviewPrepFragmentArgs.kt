package com.ashutosh.learnpython.presentation.ui.interview

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import kotlin.String
import kotlin.jvm.JvmStatic

public data class InterviewPrepFragmentArgs(
  public val categoryId: String? = null,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("categoryId", this.categoryId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("categoryId", this.categoryId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): InterviewPrepFragmentArgs {
      bundle.setClassLoader(InterviewPrepFragmentArgs::class.java.classLoader)
      val __categoryId : String?
      if (bundle.containsKey("categoryId")) {
        __categoryId = bundle.getString("categoryId")
      } else {
        __categoryId = null
      }
      return InterviewPrepFragmentArgs(__categoryId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): InterviewPrepFragmentArgs {
      val __categoryId : String?
      if (savedStateHandle.contains("categoryId")) {
        __categoryId = savedStateHandle["categoryId"]
      } else {
        __categoryId = null
      }
      return InterviewPrepFragmentArgs(__categoryId)
    }
  }
}
