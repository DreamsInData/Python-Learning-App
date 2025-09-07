package com.ashutosh.learnpython.presentation.ui.home

import android.os.Bundle
import androidx.navigation.NavDirections
import com.ashutosh.learnpython.R
import kotlin.Int
import kotlin.String

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeToChapterDetail(
    public val chapterId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_chapter_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("chapterId", this.chapterId)
        return result
      }
  }

  private data class ActionHomeToPractice(
    public val challengeId: String? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_practice

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("challengeId", this.challengeId)
        return result
      }
  }

  private data class ActionHomeToInterview(
    public val categoryId: String? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_interview

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("categoryId", this.categoryId)
        return result
      }
  }

  public companion object {
    public fun actionHomeToChapterDetail(chapterId: String): NavDirections =
        ActionHomeToChapterDetail(chapterId)

    public fun actionHomeToPractice(challengeId: String? = null): NavDirections =
        ActionHomeToPractice(challengeId)

    public fun actionHomeToInterview(categoryId: String? = null): NavDirections =
        ActionHomeToInterview(categoryId)
  }
}
