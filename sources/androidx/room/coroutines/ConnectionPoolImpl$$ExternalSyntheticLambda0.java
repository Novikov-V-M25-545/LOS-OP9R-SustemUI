package androidx.room.coroutines;

import androidx.room.BaseRoomConnectionManager$DriverWrapper;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ConnectionPoolImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseRoomConnectionManager$DriverWrapper f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ ConnectionPoolImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        switch (this.$r8$classId) {
            case 0:
                SQLiteConnection sQLiteConnectionOpen = this.f$0.open(this.f$1);
                SQLite.execSQL(sQLiteConnectionOpen, "PRAGMA query_only = 1");
                return sQLiteConnectionOpen;
            default:
                return this.f$0.open(this.f$1);
        }
    }
}
