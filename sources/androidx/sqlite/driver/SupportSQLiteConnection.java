package androidx.sqlite.driver;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;
import java.io.IOException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SupportSQLiteConnection implements SQLiteConnection {
    public final FrameworkSQLiteDatabase db;

    public SupportSQLiteConnection(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        this.db = frameworkSQLiteDatabase;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.db.close();
    }

    @Override // androidx.sqlite.SQLiteConnection
    public final boolean inTransaction() {
        return this.db.inTransaction();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    @Override // androidx.sqlite.SQLiteConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.sqlite.SQLiteStatement prepare(java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.sqlite.driver.SupportSQLiteConnection.prepare(java.lang.String):androidx.sqlite.SQLiteStatement");
    }
}
