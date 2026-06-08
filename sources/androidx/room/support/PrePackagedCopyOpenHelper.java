package androidx.room.support;

import androidx.room.DatabaseConfiguration;
import androidx.room.DelegatingOpenHelper;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PrePackagedCopyOpenHelper implements SupportSQLiteOpenHelper, DelegatingOpenHelper {
    public DatabaseConfiguration databaseConfiguration;
}
