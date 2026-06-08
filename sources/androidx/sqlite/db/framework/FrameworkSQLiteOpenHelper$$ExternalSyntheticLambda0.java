package androidx.sqlite.db.framework;

import android.content.Context;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FrameworkSQLiteOpenHelper$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FrameworkSQLiteOpenHelper f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FrameworkSQLiteOpenHelper frameworkSQLiteOpenHelper = this.f$0;
        Context context = frameworkSQLiteOpenHelper.context;
        String str = frameworkSQLiteOpenHelper.name;
        FrameworkSQLiteOpenHelper.DBRefHolder dBRefHolder = new FrameworkSQLiteOpenHelper.DBRefHolder();
        dBRefHolder.db = null;
        FrameworkSQLiteOpenHelper.OpenHelper openHelper = new FrameworkSQLiteOpenHelper.OpenHelper(context, str, dBRefHolder, frameworkSQLiteOpenHelper.callback);
        openHelper.setWriteAheadLoggingEnabled(frameworkSQLiteOpenHelper.writeAheadLoggingEnabled);
        return openHelper;
    }
}
