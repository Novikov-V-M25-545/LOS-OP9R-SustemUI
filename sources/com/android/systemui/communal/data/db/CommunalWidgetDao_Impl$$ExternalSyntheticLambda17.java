package com.android.systemui.communal.data.db;

import androidx.room.util.SQLiteConnectionUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalWidgetDao_Impl$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i = this.f$0;
        String str = this.f$1;
        long j = this.f$2;
        int i2 = this.f$3;
        int i3 = this.f$4;
        int i4 = this.f$5;
        SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("INSERT INTO communal_widget_table(widget_id, component_name, item_id, user_serial_number, span_y, span_y_new) VALUES(?, ?, ?, ?, ?, ?)");
        try {
            sQLiteStatementPrepare.bindLong(1, i);
            if (str == null) {
                sQLiteStatementPrepare.bindNull(2);
            } else {
                sQLiteStatementPrepare.bindText(2, str);
            }
            sQLiteStatementPrepare.bindLong(3, j);
            sQLiteStatementPrepare.bindLong(4, i2);
            sQLiteStatementPrepare.bindLong(5, i3);
            sQLiteStatementPrepare.bindLong(6, i4);
            sQLiteStatementPrepare.step();
            Long lValueOf = Long.valueOf(SQLiteConnectionUtil.getLastInsertedRowId(sQLiteConnection));
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }
}
