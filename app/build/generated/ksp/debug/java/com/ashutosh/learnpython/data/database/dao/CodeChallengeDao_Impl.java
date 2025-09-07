package com.ashutosh.learnpython.data.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.ashutosh.learnpython.data.database.converters.TypeConverters;
import com.ashutosh.learnpython.data.database.entities.CodeChallenge;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CodeChallengeDao_Impl implements CodeChallengeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CodeChallenge> __insertionAdapterOfCodeChallenge;

  private final TypeConverters __typeConverters = new TypeConverters();

  private final EntityDeletionOrUpdateAdapter<CodeChallenge> __deletionAdapterOfCodeChallenge;

  private final EntityDeletionOrUpdateAdapter<CodeChallenge> __updateAdapterOfCodeChallenge;

  private final SharedSQLiteStatement __preparedStmtOfDeleteChallengesByChapter;

  private final SharedSQLiteStatement __preparedStmtOfUpdateChallengeResult;

  public CodeChallengeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCodeChallenge = new EntityInsertionAdapter<CodeChallenge>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `code_challenges` (`id`,`chapterId`,`title`,`description`,`difficulty`,`starterCode`,`solution`,`hints`,`tags`,`estimatedTime`,`points`,`isCompleted`,`bestScore`,`attempts`,`successRate`,`createdAt`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CodeChallenge entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getChapterId());
        statement.bindString(3, entity.getTitle());
        statement.bindString(4, entity.getDescription());
        statement.bindString(5, entity.getDifficulty());
        statement.bindString(6, entity.getStarterCode());
        statement.bindString(7, entity.getSolution());
        final String _tmp = __typeConverters.fromStringList(entity.getHints());
        statement.bindString(8, _tmp);
        final String _tmp_1 = __typeConverters.fromStringList(entity.getTags());
        statement.bindString(9, _tmp_1);
        statement.bindLong(10, entity.getEstimatedTime());
        statement.bindLong(11, entity.getPoints());
        final int _tmp_2 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(12, _tmp_2);
        statement.bindLong(13, entity.getBestScore());
        statement.bindLong(14, entity.getAttempts());
        statement.bindLong(15, entity.getSuccessRate());
        statement.bindLong(16, entity.getCreatedAt());
        statement.bindLong(17, entity.getUpdatedAt());
      }
    };
    this.__deletionAdapterOfCodeChallenge = new EntityDeletionOrUpdateAdapter<CodeChallenge>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `code_challenges` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CodeChallenge entity) {
        statement.bindString(1, entity.getId());
      }
    };
    this.__updateAdapterOfCodeChallenge = new EntityDeletionOrUpdateAdapter<CodeChallenge>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `code_challenges` SET `id` = ?,`chapterId` = ?,`title` = ?,`description` = ?,`difficulty` = ?,`starterCode` = ?,`solution` = ?,`hints` = ?,`tags` = ?,`estimatedTime` = ?,`points` = ?,`isCompleted` = ?,`bestScore` = ?,`attempts` = ?,`successRate` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CodeChallenge entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getChapterId());
        statement.bindString(3, entity.getTitle());
        statement.bindString(4, entity.getDescription());
        statement.bindString(5, entity.getDifficulty());
        statement.bindString(6, entity.getStarterCode());
        statement.bindString(7, entity.getSolution());
        final String _tmp = __typeConverters.fromStringList(entity.getHints());
        statement.bindString(8, _tmp);
        final String _tmp_1 = __typeConverters.fromStringList(entity.getTags());
        statement.bindString(9, _tmp_1);
        statement.bindLong(10, entity.getEstimatedTime());
        statement.bindLong(11, entity.getPoints());
        final int _tmp_2 = entity.isCompleted() ? 1 : 0;
        statement.bindLong(12, _tmp_2);
        statement.bindLong(13, entity.getBestScore());
        statement.bindLong(14, entity.getAttempts());
        statement.bindLong(15, entity.getSuccessRate());
        statement.bindLong(16, entity.getCreatedAt());
        statement.bindLong(17, entity.getUpdatedAt());
        statement.bindString(18, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteChallengesByChapter = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM code_challenges WHERE chapterId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateChallengeResult = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE code_challenges SET isCompleted = ?, bestScore = ?, attempts = attempts + 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertChallenge(final CodeChallenge challenge,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCodeChallenge.insert(challenge);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertChallenges(final List<CodeChallenge> challenges,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCodeChallenge.insert(challenges);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteChallenge(final CodeChallenge challenge,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCodeChallenge.handle(challenge);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateChallenge(final CodeChallenge challenge,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCodeChallenge.handle(challenge);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteChallengesByChapter(final String chapterId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteChallengesByChapter.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, chapterId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteChallengesByChapter.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateChallengeResult(final String challengeId, final boolean isCompleted,
      final int score, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateChallengeResult.acquire();
        int _argIndex = 1;
        final int _tmp = isCompleted ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, score);
        _argIndex = 3;
        _stmt.bindString(_argIndex, challengeId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfUpdateChallengeResult.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CodeChallenge>> getChallengesByChapter(final String chapterId) {
    final String _sql = "SELECT * FROM code_challenges WHERE chapterId = ? ORDER BY difficulty ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, chapterId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"code_challenges"}, new Callable<List<CodeChallenge>>() {
      @Override
      @NonNull
      public List<CodeChallenge> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChapterId = CursorUtil.getColumnIndexOrThrow(_cursor, "chapterId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfStarterCode = CursorUtil.getColumnIndexOrThrow(_cursor, "starterCode");
          final int _cursorIndexOfSolution = CursorUtil.getColumnIndexOrThrow(_cursor, "solution");
          final int _cursorIndexOfHints = CursorUtil.getColumnIndexOrThrow(_cursor, "hints");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfEstimatedTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedTime");
          final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfBestScore = CursorUtil.getColumnIndexOrThrow(_cursor, "bestScore");
          final int _cursorIndexOfAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "attempts");
          final int _cursorIndexOfSuccessRate = CursorUtil.getColumnIndexOrThrow(_cursor, "successRate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<CodeChallenge> _result = new ArrayList<CodeChallenge>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CodeChallenge _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChapterId;
            _tmpChapterId = _cursor.getString(_cursorIndexOfChapterId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final String _tmpStarterCode;
            _tmpStarterCode = _cursor.getString(_cursorIndexOfStarterCode);
            final String _tmpSolution;
            _tmpSolution = _cursor.getString(_cursorIndexOfSolution);
            final List<String> _tmpHints;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfHints);
            _tmpHints = __typeConverters.toStringList(_tmp);
            final List<String> _tmpTags;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfTags);
            _tmpTags = __typeConverters.toStringList(_tmp_1);
            final int _tmpEstimatedTime;
            _tmpEstimatedTime = _cursor.getInt(_cursorIndexOfEstimatedTime);
            final int _tmpPoints;
            _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpBestScore;
            _tmpBestScore = _cursor.getInt(_cursorIndexOfBestScore);
            final int _tmpAttempts;
            _tmpAttempts = _cursor.getInt(_cursorIndexOfAttempts);
            final int _tmpSuccessRate;
            _tmpSuccessRate = _cursor.getInt(_cursorIndexOfSuccessRate);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new CodeChallenge(_tmpId,_tmpChapterId,_tmpTitle,_tmpDescription,_tmpDifficulty,_tmpStarterCode,_tmpSolution,_tmpHints,_tmpTags,_tmpEstimatedTime,_tmpPoints,_tmpIsCompleted,_tmpBestScore,_tmpAttempts,_tmpSuccessRate,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getChallengeById(final String challengeId,
      final Continuation<? super CodeChallenge> $completion) {
    final String _sql = "SELECT * FROM code_challenges WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, challengeId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CodeChallenge>() {
      @Override
      @Nullable
      public CodeChallenge call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChapterId = CursorUtil.getColumnIndexOrThrow(_cursor, "chapterId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfStarterCode = CursorUtil.getColumnIndexOrThrow(_cursor, "starterCode");
          final int _cursorIndexOfSolution = CursorUtil.getColumnIndexOrThrow(_cursor, "solution");
          final int _cursorIndexOfHints = CursorUtil.getColumnIndexOrThrow(_cursor, "hints");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfEstimatedTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedTime");
          final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfBestScore = CursorUtil.getColumnIndexOrThrow(_cursor, "bestScore");
          final int _cursorIndexOfAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "attempts");
          final int _cursorIndexOfSuccessRate = CursorUtil.getColumnIndexOrThrow(_cursor, "successRate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final CodeChallenge _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChapterId;
            _tmpChapterId = _cursor.getString(_cursorIndexOfChapterId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final String _tmpStarterCode;
            _tmpStarterCode = _cursor.getString(_cursorIndexOfStarterCode);
            final String _tmpSolution;
            _tmpSolution = _cursor.getString(_cursorIndexOfSolution);
            final List<String> _tmpHints;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfHints);
            _tmpHints = __typeConverters.toStringList(_tmp);
            final List<String> _tmpTags;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfTags);
            _tmpTags = __typeConverters.toStringList(_tmp_1);
            final int _tmpEstimatedTime;
            _tmpEstimatedTime = _cursor.getInt(_cursorIndexOfEstimatedTime);
            final int _tmpPoints;
            _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpBestScore;
            _tmpBestScore = _cursor.getInt(_cursorIndexOfBestScore);
            final int _tmpAttempts;
            _tmpAttempts = _cursor.getInt(_cursorIndexOfAttempts);
            final int _tmpSuccessRate;
            _tmpSuccessRate = _cursor.getInt(_cursorIndexOfSuccessRate);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new CodeChallenge(_tmpId,_tmpChapterId,_tmpTitle,_tmpDescription,_tmpDifficulty,_tmpStarterCode,_tmpSolution,_tmpHints,_tmpTags,_tmpEstimatedTime,_tmpPoints,_tmpIsCompleted,_tmpBestScore,_tmpAttempts,_tmpSuccessRate,_tmpCreatedAt,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CodeChallenge>> getChallengesByDifficulty(final String difficulty) {
    final String _sql = "SELECT * FROM code_challenges WHERE difficulty = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, difficulty);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"code_challenges"}, new Callable<List<CodeChallenge>>() {
      @Override
      @NonNull
      public List<CodeChallenge> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChapterId = CursorUtil.getColumnIndexOrThrow(_cursor, "chapterId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfStarterCode = CursorUtil.getColumnIndexOrThrow(_cursor, "starterCode");
          final int _cursorIndexOfSolution = CursorUtil.getColumnIndexOrThrow(_cursor, "solution");
          final int _cursorIndexOfHints = CursorUtil.getColumnIndexOrThrow(_cursor, "hints");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfEstimatedTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedTime");
          final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfBestScore = CursorUtil.getColumnIndexOrThrow(_cursor, "bestScore");
          final int _cursorIndexOfAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "attempts");
          final int _cursorIndexOfSuccessRate = CursorUtil.getColumnIndexOrThrow(_cursor, "successRate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<CodeChallenge> _result = new ArrayList<CodeChallenge>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CodeChallenge _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChapterId;
            _tmpChapterId = _cursor.getString(_cursorIndexOfChapterId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final String _tmpStarterCode;
            _tmpStarterCode = _cursor.getString(_cursorIndexOfStarterCode);
            final String _tmpSolution;
            _tmpSolution = _cursor.getString(_cursorIndexOfSolution);
            final List<String> _tmpHints;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfHints);
            _tmpHints = __typeConverters.toStringList(_tmp);
            final List<String> _tmpTags;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfTags);
            _tmpTags = __typeConverters.toStringList(_tmp_1);
            final int _tmpEstimatedTime;
            _tmpEstimatedTime = _cursor.getInt(_cursorIndexOfEstimatedTime);
            final int _tmpPoints;
            _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpBestScore;
            _tmpBestScore = _cursor.getInt(_cursorIndexOfBestScore);
            final int _tmpAttempts;
            _tmpAttempts = _cursor.getInt(_cursorIndexOfAttempts);
            final int _tmpSuccessRate;
            _tmpSuccessRate = _cursor.getInt(_cursorIndexOfSuccessRate);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new CodeChallenge(_tmpId,_tmpChapterId,_tmpTitle,_tmpDescription,_tmpDifficulty,_tmpStarterCode,_tmpSolution,_tmpHints,_tmpTags,_tmpEstimatedTime,_tmpPoints,_tmpIsCompleted,_tmpBestScore,_tmpAttempts,_tmpSuccessRate,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<CodeChallenge>> getCompletedChallenges() {
    final String _sql = "SELECT * FROM code_challenges WHERE isCompleted = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"code_challenges"}, new Callable<List<CodeChallenge>>() {
      @Override
      @NonNull
      public List<CodeChallenge> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChapterId = CursorUtil.getColumnIndexOrThrow(_cursor, "chapterId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfStarterCode = CursorUtil.getColumnIndexOrThrow(_cursor, "starterCode");
          final int _cursorIndexOfSolution = CursorUtil.getColumnIndexOrThrow(_cursor, "solution");
          final int _cursorIndexOfHints = CursorUtil.getColumnIndexOrThrow(_cursor, "hints");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfEstimatedTime = CursorUtil.getColumnIndexOrThrow(_cursor, "estimatedTime");
          final int _cursorIndexOfPoints = CursorUtil.getColumnIndexOrThrow(_cursor, "points");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfBestScore = CursorUtil.getColumnIndexOrThrow(_cursor, "bestScore");
          final int _cursorIndexOfAttempts = CursorUtil.getColumnIndexOrThrow(_cursor, "attempts");
          final int _cursorIndexOfSuccessRate = CursorUtil.getColumnIndexOrThrow(_cursor, "successRate");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<CodeChallenge> _result = new ArrayList<CodeChallenge>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CodeChallenge _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChapterId;
            _tmpChapterId = _cursor.getString(_cursorIndexOfChapterId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpDifficulty;
            _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            final String _tmpStarterCode;
            _tmpStarterCode = _cursor.getString(_cursorIndexOfStarterCode);
            final String _tmpSolution;
            _tmpSolution = _cursor.getString(_cursorIndexOfSolution);
            final List<String> _tmpHints;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfHints);
            _tmpHints = __typeConverters.toStringList(_tmp);
            final List<String> _tmpTags;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfTags);
            _tmpTags = __typeConverters.toStringList(_tmp_1);
            final int _tmpEstimatedTime;
            _tmpEstimatedTime = _cursor.getInt(_cursorIndexOfEstimatedTime);
            final int _tmpPoints;
            _tmpPoints = _cursor.getInt(_cursorIndexOfPoints);
            final boolean _tmpIsCompleted;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp_2 != 0;
            final int _tmpBestScore;
            _tmpBestScore = _cursor.getInt(_cursorIndexOfBestScore);
            final int _tmpAttempts;
            _tmpAttempts = _cursor.getInt(_cursorIndexOfAttempts);
            final int _tmpSuccessRate;
            _tmpSuccessRate = _cursor.getInt(_cursorIndexOfSuccessRate);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new CodeChallenge(_tmpId,_tmpChapterId,_tmpTitle,_tmpDescription,_tmpDifficulty,_tmpStarterCode,_tmpSolution,_tmpHints,_tmpTags,_tmpEstimatedTime,_tmpPoints,_tmpIsCompleted,_tmpBestScore,_tmpAttempts,_tmpSuccessRate,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getChallengeCountByChapter(final String chapterId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM code_challenges WHERE chapterId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, chapterId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getCompletedChallengeCountByChapter(final String chapterId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM code_challenges WHERE chapterId = ? AND isCompleted = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, chapterId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
