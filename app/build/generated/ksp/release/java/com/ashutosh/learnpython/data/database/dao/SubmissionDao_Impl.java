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
import com.ashutosh.learnpython.data.database.entities.Submission;
import java.lang.Class;
import java.lang.Double;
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
public final class SubmissionDao_Impl implements SubmissionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Submission> __insertionAdapterOfSubmission;

  private final EntityDeletionOrUpdateAdapter<Submission> __deletionAdapterOfSubmission;

  private final EntityDeletionOrUpdateAdapter<Submission> __updateAdapterOfSubmission;

  private final SharedSQLiteStatement __preparedStmtOfDeleteSubmissionsByChallenge;

  private final SharedSQLiteStatement __preparedStmtOfDeleteSubmissionsByUser;

  public SubmissionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSubmission = new EntityInsertionAdapter<Submission>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `submissions` (`id`,`challengeId`,`userId`,`code`,`status`,`output`,`errorMessage`,`executionTime`,`testCasesPassed`,`totalTestCases`,`score`,`submittedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Submission entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getChallengeId());
        statement.bindString(3, entity.getUserId());
        statement.bindString(4, entity.getCode());
        statement.bindString(5, entity.getStatus());
        if (entity.getOutput() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getOutput());
        }
        if (entity.getErrorMessage() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getErrorMessage());
        }
        statement.bindLong(8, entity.getExecutionTime());
        statement.bindLong(9, entity.getTestCasesPassed());
        statement.bindLong(10, entity.getTotalTestCases());
        statement.bindLong(11, entity.getScore());
        statement.bindLong(12, entity.getSubmittedAt());
      }
    };
    this.__deletionAdapterOfSubmission = new EntityDeletionOrUpdateAdapter<Submission>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `submissions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Submission entity) {
        statement.bindString(1, entity.getId());
      }
    };
    this.__updateAdapterOfSubmission = new EntityDeletionOrUpdateAdapter<Submission>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `submissions` SET `id` = ?,`challengeId` = ?,`userId` = ?,`code` = ?,`status` = ?,`output` = ?,`errorMessage` = ?,`executionTime` = ?,`testCasesPassed` = ?,`totalTestCases` = ?,`score` = ?,`submittedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Submission entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getChallengeId());
        statement.bindString(3, entity.getUserId());
        statement.bindString(4, entity.getCode());
        statement.bindString(5, entity.getStatus());
        if (entity.getOutput() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getOutput());
        }
        if (entity.getErrorMessage() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getErrorMessage());
        }
        statement.bindLong(8, entity.getExecutionTime());
        statement.bindLong(9, entity.getTestCasesPassed());
        statement.bindLong(10, entity.getTotalTestCases());
        statement.bindLong(11, entity.getScore());
        statement.bindLong(12, entity.getSubmittedAt());
        statement.bindString(13, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteSubmissionsByChallenge = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM submissions WHERE challengeId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteSubmissionsByUser = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM submissions WHERE userId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertSubmission(final Submission submission,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSubmission.insert(submission);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertSubmissions(final List<Submission> submissions,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSubmission.insert(submissions);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSubmission(final Submission submission,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfSubmission.handle(submission);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateSubmission(final Submission submission,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSubmission.handle(submission);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSubmissionsByChallenge(final String challengeId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteSubmissionsByChallenge.acquire();
        int _argIndex = 1;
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
          __preparedStmtOfDeleteSubmissionsByChallenge.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteSubmissionsByUser(final String userId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteSubmissionsByUser.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, userId);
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
          __preparedStmtOfDeleteSubmissionsByUser.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Submission>> getSubmissionsByChallenge(final String challengeId) {
    final String _sql = "SELECT * FROM submissions WHERE challengeId = ? ORDER BY submittedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, challengeId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"submissions"}, new Callable<List<Submission>>() {
      @Override
      @NonNull
      public List<Submission> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOutput = CursorUtil.getColumnIndexOrThrow(_cursor, "output");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfExecutionTime = CursorUtil.getColumnIndexOrThrow(_cursor, "executionTime");
          final int _cursorIndexOfTestCasesPassed = CursorUtil.getColumnIndexOrThrow(_cursor, "testCasesPassed");
          final int _cursorIndexOfTotalTestCases = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTestCases");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfSubmittedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "submittedAt");
          final List<Submission> _result = new ArrayList<Submission>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Submission _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChallengeId;
            _tmpChallengeId = _cursor.getString(_cursorIndexOfChallengeId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOutput;
            if (_cursor.isNull(_cursorIndexOfOutput)) {
              _tmpOutput = null;
            } else {
              _tmpOutput = _cursor.getString(_cursorIndexOfOutput);
            }
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final long _tmpExecutionTime;
            _tmpExecutionTime = _cursor.getLong(_cursorIndexOfExecutionTime);
            final int _tmpTestCasesPassed;
            _tmpTestCasesPassed = _cursor.getInt(_cursorIndexOfTestCasesPassed);
            final int _tmpTotalTestCases;
            _tmpTotalTestCases = _cursor.getInt(_cursorIndexOfTotalTestCases);
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final long _tmpSubmittedAt;
            _tmpSubmittedAt = _cursor.getLong(_cursorIndexOfSubmittedAt);
            _item = new Submission(_tmpId,_tmpChallengeId,_tmpUserId,_tmpCode,_tmpStatus,_tmpOutput,_tmpErrorMessage,_tmpExecutionTime,_tmpTestCasesPassed,_tmpTotalTestCases,_tmpScore,_tmpSubmittedAt);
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
  public Object getSubmissionById(final String submissionId,
      final Continuation<? super Submission> $completion) {
    final String _sql = "SELECT * FROM submissions WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, submissionId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Submission>() {
      @Override
      @Nullable
      public Submission call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOutput = CursorUtil.getColumnIndexOrThrow(_cursor, "output");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfExecutionTime = CursorUtil.getColumnIndexOrThrow(_cursor, "executionTime");
          final int _cursorIndexOfTestCasesPassed = CursorUtil.getColumnIndexOrThrow(_cursor, "testCasesPassed");
          final int _cursorIndexOfTotalTestCases = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTestCases");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfSubmittedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "submittedAt");
          final Submission _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChallengeId;
            _tmpChallengeId = _cursor.getString(_cursorIndexOfChallengeId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOutput;
            if (_cursor.isNull(_cursorIndexOfOutput)) {
              _tmpOutput = null;
            } else {
              _tmpOutput = _cursor.getString(_cursorIndexOfOutput);
            }
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final long _tmpExecutionTime;
            _tmpExecutionTime = _cursor.getLong(_cursorIndexOfExecutionTime);
            final int _tmpTestCasesPassed;
            _tmpTestCasesPassed = _cursor.getInt(_cursorIndexOfTestCasesPassed);
            final int _tmpTotalTestCases;
            _tmpTotalTestCases = _cursor.getInt(_cursorIndexOfTotalTestCases);
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final long _tmpSubmittedAt;
            _tmpSubmittedAt = _cursor.getLong(_cursorIndexOfSubmittedAt);
            _result = new Submission(_tmpId,_tmpChallengeId,_tmpUserId,_tmpCode,_tmpStatus,_tmpOutput,_tmpErrorMessage,_tmpExecutionTime,_tmpTestCasesPassed,_tmpTotalTestCases,_tmpScore,_tmpSubmittedAt);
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
  public Flow<List<Submission>> getSubmissionsByUser(final String userId) {
    final String _sql = "SELECT * FROM submissions WHERE userId = ? ORDER BY submittedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"submissions"}, new Callable<List<Submission>>() {
      @Override
      @NonNull
      public List<Submission> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOutput = CursorUtil.getColumnIndexOrThrow(_cursor, "output");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfExecutionTime = CursorUtil.getColumnIndexOrThrow(_cursor, "executionTime");
          final int _cursorIndexOfTestCasesPassed = CursorUtil.getColumnIndexOrThrow(_cursor, "testCasesPassed");
          final int _cursorIndexOfTotalTestCases = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTestCases");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfSubmittedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "submittedAt");
          final List<Submission> _result = new ArrayList<Submission>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Submission _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChallengeId;
            _tmpChallengeId = _cursor.getString(_cursorIndexOfChallengeId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOutput;
            if (_cursor.isNull(_cursorIndexOfOutput)) {
              _tmpOutput = null;
            } else {
              _tmpOutput = _cursor.getString(_cursorIndexOfOutput);
            }
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final long _tmpExecutionTime;
            _tmpExecutionTime = _cursor.getLong(_cursorIndexOfExecutionTime);
            final int _tmpTestCasesPassed;
            _tmpTestCasesPassed = _cursor.getInt(_cursorIndexOfTestCasesPassed);
            final int _tmpTotalTestCases;
            _tmpTotalTestCases = _cursor.getInt(_cursorIndexOfTotalTestCases);
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final long _tmpSubmittedAt;
            _tmpSubmittedAt = _cursor.getLong(_cursorIndexOfSubmittedAt);
            _item = new Submission(_tmpId,_tmpChallengeId,_tmpUserId,_tmpCode,_tmpStatus,_tmpOutput,_tmpErrorMessage,_tmpExecutionTime,_tmpTestCasesPassed,_tmpTotalTestCases,_tmpScore,_tmpSubmittedAt);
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
  public Flow<List<Submission>> getSubmissionsByStatus(final String status) {
    final String _sql = "SELECT * FROM submissions WHERE status = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, status);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"submissions"}, new Callable<List<Submission>>() {
      @Override
      @NonNull
      public List<Submission> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOutput = CursorUtil.getColumnIndexOrThrow(_cursor, "output");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfExecutionTime = CursorUtil.getColumnIndexOrThrow(_cursor, "executionTime");
          final int _cursorIndexOfTestCasesPassed = CursorUtil.getColumnIndexOrThrow(_cursor, "testCasesPassed");
          final int _cursorIndexOfTotalTestCases = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTestCases");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfSubmittedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "submittedAt");
          final List<Submission> _result = new ArrayList<Submission>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Submission _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChallengeId;
            _tmpChallengeId = _cursor.getString(_cursorIndexOfChallengeId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOutput;
            if (_cursor.isNull(_cursorIndexOfOutput)) {
              _tmpOutput = null;
            } else {
              _tmpOutput = _cursor.getString(_cursorIndexOfOutput);
            }
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final long _tmpExecutionTime;
            _tmpExecutionTime = _cursor.getLong(_cursorIndexOfExecutionTime);
            final int _tmpTestCasesPassed;
            _tmpTestCasesPassed = _cursor.getInt(_cursorIndexOfTestCasesPassed);
            final int _tmpTotalTestCases;
            _tmpTotalTestCases = _cursor.getInt(_cursorIndexOfTotalTestCases);
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final long _tmpSubmittedAt;
            _tmpSubmittedAt = _cursor.getLong(_cursorIndexOfSubmittedAt);
            _item = new Submission(_tmpId,_tmpChallengeId,_tmpUserId,_tmpCode,_tmpStatus,_tmpOutput,_tmpErrorMessage,_tmpExecutionTime,_tmpTestCasesPassed,_tmpTotalTestCases,_tmpScore,_tmpSubmittedAt);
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
  public Object getBestSubmissionForChallenge(final String challengeId,
      final Continuation<? super Submission> $completion) {
    final String _sql = "SELECT * FROM submissions WHERE challengeId = ? AND status = 'PASSED' ORDER BY score DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, challengeId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Submission>() {
      @Override
      @Nullable
      public Submission call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfCode = CursorUtil.getColumnIndexOrThrow(_cursor, "code");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOutput = CursorUtil.getColumnIndexOrThrow(_cursor, "output");
          final int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
          final int _cursorIndexOfExecutionTime = CursorUtil.getColumnIndexOrThrow(_cursor, "executionTime");
          final int _cursorIndexOfTestCasesPassed = CursorUtil.getColumnIndexOrThrow(_cursor, "testCasesPassed");
          final int _cursorIndexOfTotalTestCases = CursorUtil.getColumnIndexOrThrow(_cursor, "totalTestCases");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfSubmittedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "submittedAt");
          final Submission _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpChallengeId;
            _tmpChallengeId = _cursor.getString(_cursorIndexOfChallengeId);
            final String _tmpUserId;
            _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            final String _tmpCode;
            _tmpCode = _cursor.getString(_cursorIndexOfCode);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOutput;
            if (_cursor.isNull(_cursorIndexOfOutput)) {
              _tmpOutput = null;
            } else {
              _tmpOutput = _cursor.getString(_cursorIndexOfOutput);
            }
            final String _tmpErrorMessage;
            if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
              _tmpErrorMessage = null;
            } else {
              _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
            }
            final long _tmpExecutionTime;
            _tmpExecutionTime = _cursor.getLong(_cursorIndexOfExecutionTime);
            final int _tmpTestCasesPassed;
            _tmpTestCasesPassed = _cursor.getInt(_cursorIndexOfTestCasesPassed);
            final int _tmpTotalTestCases;
            _tmpTotalTestCases = _cursor.getInt(_cursorIndexOfTotalTestCases);
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final long _tmpSubmittedAt;
            _tmpSubmittedAt = _cursor.getLong(_cursorIndexOfSubmittedAt);
            _result = new Submission(_tmpId,_tmpChallengeId,_tmpUserId,_tmpCode,_tmpStatus,_tmpOutput,_tmpErrorMessage,_tmpExecutionTime,_tmpTestCasesPassed,_tmpTotalTestCases,_tmpScore,_tmpSubmittedAt);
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
  public Object getPassedSubmissionCount(final String userId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM submissions WHERE userId = ? AND status = 'PASSED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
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
  public Object getSubmissionCountForChallenge(final String challengeId, final String userId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM submissions WHERE challengeId = ? AND userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, challengeId);
    _argIndex = 2;
    _statement.bindString(_argIndex, userId);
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
  public Object getAverageExecutionTime(final String userId,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT AVG(executionTime) FROM submissions WHERE status = 'PASSED' AND userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Double>() {
      @Override
      @NonNull
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final double _tmp;
            _tmp = _cursor.getDouble(0);
            _result = _tmp;
          } else {
            _result = 0.0;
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
