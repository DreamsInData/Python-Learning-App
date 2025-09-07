package com.ashutosh.learnpython.presentation.ui.lesson

import android.os.Bundle
import androidx.navigation.NavDirections
import com.ashutosh.learnpython.R
import kotlin.Int
import kotlin.String

public class LessonFragmentDirections private constructor() {
  private data class ActionLessonToLesson(
    public val lessonId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_lesson_to_lesson

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("lessonId", this.lessonId)
        return result
      }
  }

  private data class ActionLessonToPractice(
    public val challengeId: String? = null,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_lesson_to_practice

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("challengeId", this.challengeId)
        return result
      }
  }

  public companion object {
    public fun actionLessonToLesson(lessonId: String): NavDirections =
        ActionLessonToLesson(lessonId)

    public fun actionLessonToPractice(challengeId: String? = null): NavDirections =
        ActionLessonToPractice(challengeId)
  }
}
