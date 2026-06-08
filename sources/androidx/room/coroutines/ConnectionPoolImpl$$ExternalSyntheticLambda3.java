package androidx.room.coroutines;

import android.database.SQLException;
import androidx.sqlite.SQLite;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ConnectionPoolImpl$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ ConnectionPoolImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ConnectionPoolImpl connectionPoolImpl = this.f$0;
        boolean z = this.f$1;
        connectionPoolImpl.getClass();
        String str = z ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append("\n\nWriter pool:\n");
        connectionPoolImpl.writers.dump(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        connectionPoolImpl.readers.dump(sb);
        try {
            SQLite.throwSQLiteException(5, sb.toString());
            throw null;
        } catch (SQLException e) {
            int i = connectionPoolImpl.onTimeout;
            if (i == 1) {
                throw e;
            }
            if (i == 2) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }
}
