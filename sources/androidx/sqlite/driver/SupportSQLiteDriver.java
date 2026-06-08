package androidx.sqlite.driver;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SupportSQLiteDriver implements SQLiteDriver {
    public SupportSQLiteOpenHelper openHelper;

    @Override // androidx.sqlite.SQLiteDriver
    public final boolean hasConnectionPool() {
        return true;
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final SQLiteConnection open(String str) {
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.openHelper;
        String databaseName = supportSQLiteOpenHelper.getDatabaseName();
        if (databaseName == null) {
            if (!Intrinsics.areEqual(str, ":memory:")) {
                throw new IllegalArgumentException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested.").toString());
            }
        } else if (!databaseName.equals(str) && !Intrinsics.areEqual(StringsKt.substringAfterLast('/', databaseName, databaseName), StringsKt.substringAfterLast('/', str, str))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + supportSQLiteOpenHelper.getDatabaseName() + "' but '" + str + "' was requested.").toString());
        }
        return new SupportSQLiteConnection(supportSQLiteOpenHelper.getWritableDatabase());
    }
}
