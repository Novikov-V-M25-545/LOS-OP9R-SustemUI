package androidx.sqlite.db.framework;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FrameworkSQLiteDatabase implements Closeable {
    public static final Companion Companion = null;
    public static final String[] EMPTY_STRING_ARRAY = new String[0];
    public static final Lazy beginTransactionMethod$delegate;
    public static final Lazy getThreadSessionMethod$delegate;
    public SQLiteDatabase delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        getThreadSessionMethod$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Class<?> returnType;
                switch (i) {
                    case 0:
                        try {
                            Class[] clsArr = new Class[0];
                            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                            declaredMethod.setAccessible(true);
                            return declaredMethod;
                        } catch (Throwable unused) {
                            return null;
                        }
                    default:
                        try {
                            Method method = (Method) FrameworkSQLiteDatabase.getThreadSessionMethod$delegate.getValue();
                            if (method != null && (returnType = method.getReturnType()) != null) {
                                Class<?> cls = Integer.TYPE;
                                return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                            }
                        } catch (Throwable unused2) {
                        }
                        return null;
                }
            }
        });
        final int i2 = 1;
        beginTransactionMethod$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: androidx.sqlite.db.framework.FrameworkSQLiteDatabase$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Class<?> returnType;
                switch (i2) {
                    case 0:
                        try {
                            Class[] clsArr = new Class[0];
                            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                            declaredMethod.setAccessible(true);
                            return declaredMethod;
                        } catch (Throwable unused) {
                            return null;
                        }
                    default:
                        try {
                            Method method = (Method) FrameworkSQLiteDatabase.getThreadSessionMethod$delegate.getValue();
                            if (method != null && (returnType = method.getReturnType()) != null) {
                                Class<?> cls = Integer.TYPE;
                                return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                            }
                        } catch (Throwable unused2) {
                        }
                        return null;
                }
            }
        });
    }

    public final void beginTransaction() {
        this.delegate.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.delegate.close();
    }

    public final void endTransaction() {
        this.delegate.endTransaction();
    }

    public final void execSQL(String str) {
        this.delegate.execSQL(str);
    }

    public final boolean inTransaction() {
        return this.delegate.inTransaction();
    }

    public final boolean isOpen() {
        return this.delegate.isOpen();
    }

    public final Cursor query(String str) {
        SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery();
        simpleSQLiteQuery.query = str;
        VarHandle.storeStoreFence();
        return query(simpleSQLiteQuery);
    }

    public final Cursor query(SupportSQLiteQuery supportSQLiteQuery) {
        FrameworkSQLiteDatabase$$ExternalSyntheticLambda0 frameworkSQLiteDatabase$$ExternalSyntheticLambda0 = new FrameworkSQLiteDatabase$$ExternalSyntheticLambda0();
        frameworkSQLiteDatabase$$ExternalSyntheticLambda0.f$0 = supportSQLiteQuery;
        VarHandle.storeStoreFence();
        SQLiteDatabase sQLiteDatabase = this.delegate;
        FrameworkSQLiteDatabase$$ExternalSyntheticLambda1 frameworkSQLiteDatabase$$ExternalSyntheticLambda1 = new FrameworkSQLiteDatabase$$ExternalSyntheticLambda1();
        frameworkSQLiteDatabase$$ExternalSyntheticLambda1.f$0 = frameworkSQLiteDatabase$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return sQLiteDatabase.rawQueryWithFactory(frameworkSQLiteDatabase$$ExternalSyntheticLambda1, supportSQLiteQuery.getSql(), EMPTY_STRING_ARRAY, null);
    }
}
