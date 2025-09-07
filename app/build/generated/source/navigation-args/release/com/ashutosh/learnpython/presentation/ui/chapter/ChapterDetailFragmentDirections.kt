package com.ashutosh.learnpython.presentation.ui.chapter

import android.os.Bundle
import androidx.navigation.NavDirections
import com.ashutosh.learnpython.R
import kotlin.Int
import kotlin.String

public class ChapterDetailFragmentDirections private constructor() {
  private data class ActionChapterDetailToLesson(
    public val lessonId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_chapter_detail_to_lesson

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("lessonId", this.lessonId)
        return result
      }
  }

  private data class ActionChapterDetailToQuiz(
    public val quizId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_chapter_detail_to_quiz

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("quizId", this.quizId)
        return result
      }
  }

  public companion object {
    public fun actionChapterDetailToLesson(lessonId: String): NavDirections =
        ActionChapterDetailToLesson(lessonId)

    public fun actionChapterDetailToQuiz(quizId: String): NavDirections =
        ActionChapterDetailToQuiz(quizId)
  }
}
