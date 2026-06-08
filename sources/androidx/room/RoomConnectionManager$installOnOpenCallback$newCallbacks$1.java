package androidx.room;

import androidx.room.RoomDatabase;
import androidx.sqlite.db.framework.FrameworkSQLiteDatabase;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoomConnectionManager$installOnOpenCallback$newCallbacks$1 extends RoomDatabase.Callback {
    public /* synthetic */ RoomConnectionManager$$ExternalSyntheticLambda0 $onOpen;

    @Override // androidx.room.RoomDatabase.Callback
    public final void onOpen(FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        this.$onOpen.invoke(frameworkSQLiteDatabase);
    }
}
