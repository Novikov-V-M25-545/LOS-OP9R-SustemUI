package androidx.sqlite.db.framework;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import androidx.room.RoomConnectionManager;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FrameworkSQLiteOpenHelper$OpenHelper$$ExternalSyntheticLambda0 implements DatabaseErrorHandler {
    public /* synthetic */ RoomConnectionManager.SupportOpenHelperCallback f$0;
    public /* synthetic */ FrameworkSQLiteOpenHelper.DBRefHolder f$1;

    @Override // android.database.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        RoomConnectionManager.SupportOpenHelperCallback supportOpenHelperCallback = this.f$0;
        FrameworkSQLiteOpenHelper.DBRefHolder dBRefHolder = this.f$1;
        int i = FrameworkSQLiteOpenHelper.OpenHelper.$r8$clinit;
        sQLiteDatabase.getClass();
        FrameworkSQLiteDatabase frameworkSQLiteDatabase = dBRefHolder.db;
        if (frameworkSQLiteDatabase == null || !Intrinsics.areEqual(frameworkSQLiteDatabase.delegate, sQLiteDatabase)) {
            frameworkSQLiteDatabase = new FrameworkSQLiteDatabase();
            frameworkSQLiteDatabase.delegate = sQLiteDatabase;
            VarHandle.storeStoreFence();
            dBRefHolder.db = frameworkSQLiteDatabase;
        }
        supportOpenHelperCallback.getClass();
        Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + frameworkSQLiteDatabase + ".path");
        if (!frameworkSQLiteDatabase.delegate.isOpen()) {
            String path = frameworkSQLiteDatabase.delegate.getPath();
            if (path != null) {
                RoomConnectionManager.SupportOpenHelperCallback.deleteDatabaseFile(path);
                return;
            }
            return;
        }
        List<Pair<String, String>> attachedDbs = null;
        try {
            try {
                attachedDbs = frameworkSQLiteDatabase.delegate.getAttachedDbs();
            } finally {
                if (attachedDbs != null) {
                    Iterator<T> it = attachedDbs.iterator();
                    while (it.hasNext()) {
                        RoomConnectionManager.SupportOpenHelperCallback.deleteDatabaseFile((String) ((Pair) it.next()).second);
                    }
                } else {
                    String path2 = frameworkSQLiteDatabase.delegate.getPath();
                    if (path2 != null) {
                        RoomConnectionManager.SupportOpenHelperCallback.deleteDatabaseFile(path2);
                    }
                }
            }
        } catch (SQLiteException unused) {
        }
        try {
            frameworkSQLiteDatabase.close();
        } catch (IOException unused2) {
        }
        if (attachedDbs != null) {
            return;
        }
    }
}
