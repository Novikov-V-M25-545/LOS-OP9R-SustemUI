package androidx.sqlite.driver;

import android.database.Cursor;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import androidx.sqlite.db.framework.FrameworkSQLiteStatement;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SupportSQLiteStatement implements SQLiteStatement {
    public final FrameworkSQLiteDatabase db;
    public boolean isClosed;
    public final String sql;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OtherSQLiteStatement extends SupportSQLiteStatement {
        public final /* synthetic */ int $r8$classId;
        public Object delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OtherSQLiteStatement(FrameworkSQLiteDatabase frameworkSQLiteDatabase, String str, int i) {
            super(frameworkSQLiteDatabase, str);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    super(frameworkSQLiteDatabase, str);
                    break;
                default:
                    frameworkSQLiteDatabase.getClass();
                    android.database.sqlite.SQLiteStatement sQLiteStatementCompileStatement = frameworkSQLiteDatabase.delegate.compileStatement(str);
                    FrameworkSQLiteStatement frameworkSQLiteStatement = new FrameworkSQLiteStatement(sQLiteStatementCompileStatement);
                    frameworkSQLiteStatement.delegate = sQLiteStatementCompileStatement;
                    VarHandle.storeStoreFence();
                    this.delegate = frameworkSQLiteStatement;
                    break;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    ((FrameworkSQLiteStatement) this.delegate).bindLong(i, j);
                    return;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(25, "column index out of range");
                    throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    ((FrameworkSQLiteStatement) this.delegate).bindNull(i);
                    return;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(25, "column index out of range");
                    throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindText(int i, String str) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    ((FrameworkSQLiteStatement) this.delegate).bindString(i, str);
                    return;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(25, "column index out of range");
                    throw null;
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws IOException {
            switch (this.$r8$classId) {
                case 0:
                    ((FrameworkSQLiteStatement) this.delegate).close();
                    this.isClosed = true;
                    break;
                default:
                    this.isClosed = true;
                    break;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    break;
                default:
                    throwIfClosed();
                    break;
            }
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getText(int i) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
                default:
                    throwIfClosed();
                    SQLite.throwSQLiteException(21, "no row");
                    throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() throws IllegalAccessException, InvocationTargetException {
            switch (this.$r8$classId) {
                case 0:
                    throwIfClosed();
                    ((FrameworkSQLiteStatement) this.delegate).delegate.execute();
                    return false;
                default:
                    int iOrdinal = ((SupportSQLiteStatement$Companion$TransactionOperation) this.delegate).ordinal();
                    if (iOrdinal == 0) {
                        this.db.delegate.setTransactionSuccessful();
                        this.db.endTransaction();
                        return false;
                    }
                    if (iOrdinal == 1) {
                        this.db.endTransaction();
                        return false;
                    }
                    if (iOrdinal == 2) {
                        this.db.beginTransaction();
                        return false;
                    }
                    if (iOrdinal == 3) {
                        this.db.delegate.beginTransactionNonExclusive();
                        return false;
                    }
                    if (iOrdinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FrameworkSQLiteDatabase frameworkSQLiteDatabase = this.db;
                    frameworkSQLiteDatabase.getClass();
                    Lazy lazy = FrameworkSQLiteDatabase.beginTransactionMethod$delegate;
                    if (((Method) lazy.getValue()) != null) {
                        Lazy lazy2 = FrameworkSQLiteDatabase.getThreadSessionMethod$delegate;
                        if (((Method) lazy2.getValue()) != null) {
                            Method method = (Method) lazy.getValue();
                            method.getClass();
                            Method method2 = (Method) lazy2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(frameworkSQLiteDatabase.delegate, null);
                            if (objInvoke == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            method.invoke(objInvoke, 0, null, 0, null);
                            return false;
                        }
                    }
                    frameworkSQLiteDatabase.beginTransaction();
                    return false;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RowSQLiteStatement extends SupportSQLiteStatement {
        public int[] bindingTypes;
        public byte[][] blobBindings;
        public Cursor cursor;
        public double[] doubleBindings;
        public long[] longBindings;
        public String[] stringBindings;

        public static void throwIfInvalidColumn(Cursor cursor, int i) {
            if (i < 0 || i >= cursor.getColumnCount()) {
                SQLite.throwSQLiteException(25, "column index out of range");
                throw null;
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindLong(int i, long j) {
            throwIfClosed();
            ensureCapacity(1, i);
            this.bindingTypes[i] = 1;
            this.longBindings[i] = j;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindNull(int i) {
            throwIfClosed();
            ensureCapacity(5, i);
            this.bindingTypes[i] = 5;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final void bindText(int i, String str) {
            throwIfClosed();
            ensureCapacity(3, i);
            this.bindingTypes[i] = 3;
            this.stringBindings[i] = str;
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            if (!this.isClosed) {
                throwIfClosed();
                this.bindingTypes = new int[0];
                this.longBindings = new long[0];
                this.doubleBindings = new double[0];
                this.stringBindings = new String[0];
                this.blobBindings = new byte[0][];
                reset();
            }
            this.isClosed = true;
        }

        public final void ensureCapacity(int i, int i2) {
            int i3 = i2 + 1;
            int[] iArr = this.bindingTypes;
            if (iArr.length < i3) {
                this.bindingTypes = Arrays.copyOf(iArr, i3);
            }
            if (i == 1) {
                long[] jArr = this.longBindings;
                if (jArr.length < i3) {
                    this.longBindings = Arrays.copyOf(jArr, i3);
                    return;
                }
                return;
            }
            if (i == 2) {
                double[] dArr = this.doubleBindings;
                if (dArr.length < i3) {
                    this.doubleBindings = Arrays.copyOf(dArr, i3);
                    return;
                }
                return;
            }
            if (i == 3) {
                String[] strArr = this.stringBindings;
                if (strArr.length < i3) {
                    this.stringBindings = (String[]) Arrays.copyOf(strArr, i3);
                    return;
                }
                return;
            }
            if (i != 4) {
                return;
            }
            byte[][] bArr = this.blobBindings;
            if (bArr.length < i3) {
                this.blobBindings = (byte[][]) Arrays.copyOf(bArr, i3);
            }
        }

        public final void ensureCursor() {
            if (this.cursor == null) {
                FrameworkSQLiteDatabase frameworkSQLiteDatabase = this.db;
                SupportSQLiteStatement$RowSQLiteStatement$ensureCursor$1 supportSQLiteStatement$RowSQLiteStatement$ensureCursor$1 = new SupportSQLiteStatement$RowSQLiteStatement$ensureCursor$1();
                supportSQLiteStatement$RowSQLiteStatement$ensureCursor$1.this$0 = this;
                VarHandle.storeStoreFence();
                this.cursor = frameworkSQLiteDatabase.query(supportSQLiteStatement$RowSQLiteStatement$ensureCursor$1);
            }
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final int getColumnCount() {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getColumnName(int i) {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            throwIfInvalidColumn(cursor, i);
            return cursor.getColumnName(i);
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final long getLong(int i) {
            throwIfClosed();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                throwIfInvalidColumn(cursor, i);
                return cursor.getLong(i);
            }
            SQLite.throwSQLiteException(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final String getText(int i) {
            throwIfClosed();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                throwIfInvalidColumn(cursor, i);
                return cursor.getString(i);
            }
            SQLite.throwSQLiteException(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean isNull(int i) {
            throwIfClosed();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                throwIfInvalidColumn(cursor, i);
                return cursor.isNull(i);
            }
            SQLite.throwSQLiteException(21, "no row");
            throw null;
        }

        @Override // androidx.sqlite.driver.SupportSQLiteStatement, androidx.sqlite.SQLiteStatement
        public final void reset() {
            throwIfClosed();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                cursor.close();
            }
            this.cursor = null;
        }

        @Override // androidx.sqlite.SQLiteStatement
        public final boolean step() {
            throwIfClosed();
            ensureCursor();
            Cursor cursor = this.cursor;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    public SupportSQLiteStatement(FrameworkSQLiteDatabase frameworkSQLiteDatabase, String str) {
        this.db = frameworkSQLiteDatabase;
        this.sql = str;
    }

    @Override // androidx.sqlite.SQLiteStatement
    public void reset() {
        throwIfClosed();
    }

    public final void throwIfClosed() {
        if (this.isClosed) {
            SQLite.throwSQLiteException(21, "statement is closed");
            throw null;
        }
    }
}
