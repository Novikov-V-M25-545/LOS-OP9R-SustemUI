package androidx.room;

import androidx.sqlite.SQLiteDriver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BaseRoomConnectionManager$DriverWrapper implements SQLiteDriver {
    public final SQLiteDriver actual;
    public final /* synthetic */ RoomConnectionManager this$0;

    public BaseRoomConnectionManager$DriverWrapper(RoomConnectionManager roomConnectionManager, SQLiteDriver sQLiteDriver) {
        this.this$0 = roomConnectionManager;
        this.actual = sQLiteDriver;
    }

    @Override // androidx.sqlite.SQLiteDriver
    public final boolean hasConnectionPool() {
        return this.actual.hasConnectionPool();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007b A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #4 {all -> 0x00c9, blocks: (B:32:0x0077, B:34:0x007b, B:37:0x008a, B:41:0x0091, B:43:0x0099, B:45:0x00a4, B:44:0x009f, B:39:0x008e, B:40:0x0090, B:57:0x00c1, B:58:0x00c8, B:36:0x0085), top: B:88:0x0077, outer: #6, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1 A[Catch: all -> 0x00c9, TRY_ENTER, TryCatch #4 {all -> 0x00c9, blocks: (B:32:0x0077, B:34:0x007b, B:37:0x008a, B:41:0x0091, B:43:0x0099, B:45:0x00a4, B:44:0x009f, B:39:0x008e, B:40:0x0090, B:57:0x00c1, B:58:0x00c8, B:36:0x0085), top: B:88:0x0077, outer: #6, inners: #7 }] */
    @Override // androidx.sqlite.SQLiteDriver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.sqlite.SQLiteConnection open(java.lang.String r9) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.BaseRoomConnectionManager$DriverWrapper.open(java.lang.String):androidx.sqlite.SQLiteConnection");
    }
}
