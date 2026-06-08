package androidx.room.util;

import android.os.Looper;
import androidx.room.RoomDatabase;
import androidx.room.TransactionElement;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: loaded from: classes.dex */
public abstract class DBUtil {
    public static final void dropFtsSyncTriggers(SQLiteConnection sQLiteConnection) throws Exception {
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (sQLiteStatementPrepare.step()) {
            try {
                listBuilderCreateListBuilder.add(sQLiteStatementPrepare.getText(0));
            } finally {
            }
        }
        sQLiteStatementPrepare.close();
        ListIterator listIterator = listBuilderCreateListBuilder.build().listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                return;
            }
            String str = (String) itr.next();
            if (str.startsWith("room_fts_content_sync_")) {
                SQLite.execSQL(sQLiteConnection, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final CoroutineContext getCoroutineContext(RoomDatabase roomDatabase, ContinuationImpl continuationImpl) {
        TransactionElement transactionElement = (TransactionElement) continuationImpl.getContext().get(TransactionElement.Key);
        CoroutineContext coroutineContext = transactionElement != null ? transactionElement.transactionDispatcher : null;
        if (roomDatabase.inCompatibilityMode()) {
            if (coroutineContext != null) {
                ContextScope contextScope = roomDatabase.coroutineScope;
                return (contextScope != null ? contextScope : null).coroutineContext.plus(coroutineContext);
            }
            ContextScope contextScope2 = roomDatabase.coroutineScope;
            return (contextScope2 != null ? contextScope2 : null).coroutineContext;
        }
        ContextScope contextScope3 = roomDatabase.coroutineScope;
        CoroutineContext coroutineContext2 = (contextScope3 != null ? contextScope3 : null).coroutineContext;
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return coroutineContext2.plus(coroutineContext);
    }

    public static final Object performBlocking(RoomDatabase roomDatabase, boolean z, boolean z2, Function1 function1) {
        if (!roomDatabase.allowMainThreadQueries && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
        if (roomDatabase.inCompatibilityMode() && !roomDatabase.inTransaction()) {
            CoroutineContext coroutineContext = (CoroutineContext) roomDatabase.suspendingTransactionContext.get();
            if ((coroutineContext != null ? (TransactionElement) coroutineContext.get(TransactionElement.Key) : null) != null) {
                throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
            }
        }
        CoroutineContext coroutineContext2 = (CoroutineContext) roomDatabase.suspendingTransactionContext.get();
        if (coroutineContext2 == null) {
            coroutineContext2 = EmptyCoroutineContext.INSTANCE;
        }
        return RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new DBUtil__DBUtil_androidKt$performBlocking$1(coroutineContext2, roomDatabase, z2, z, function1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object performSuspending(com.android.systemui.communal.data.db.CommunalDatabase r12, boolean r13, com.android.systemui.communal.data.db.CommunalWidgetDao_Impl$$ExternalSyntheticLambda0 r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            boolean r0 = r15 instanceof androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$1
            if (r0 == 0) goto L13
            r0 = r15
            androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$1 r0 = (androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$1 r0 = new androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L49
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r15)
            return r15
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            boolean r12 = r0.Z$1
            boolean r13 = r0.Z$0
            java.lang.Object r14 = r0.L$1
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            java.lang.Object r2 = r0.L$0
            androidx.room.RoomDatabase r2 = (androidx.room.RoomDatabase) r2
            kotlin.ResultKt.throwOnFailure(r15)
            r9 = r12
            r8 = r13
            r7 = r14
            r5 = r2
            goto L8e
        L49:
            kotlin.ResultKt.throwOnFailure(r15)
            return r15
        L4d:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r15 = r12.inCompatibilityMode()
            r10 = 0
            if (r15 == 0) goto L76
            boolean r15 = r12.isOpenInternal$room_runtime()
            if (r15 == 0) goto L76
            boolean r15 = r12.inTransaction()
            if (r15 == 0) goto L76
            androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 r6 = new androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1
            r8 = 0
            r7 = r12
            r11 = r13
            r9 = r14
            r6.<init>(r7, r8, r9, r10, r11)
            r0.label = r5
            java.lang.Object r12 = r7.useConnection(r11, r6, r0)
            if (r12 != r1) goto L75
            goto La3
        L75:
            return r12
        L76:
            r7 = r12
            r11 = r13
            r9 = r14
            r0.L$0 = r7
            r0.L$1 = r9
            r0.Z$0 = r11
            r0.Z$1 = r10
            r0.label = r4
            kotlin.coroutines.CoroutineContext r15 = getCoroutineContext(r7, r0)
            if (r15 != r1) goto L8a
            goto La3
        L8a:
            r5 = r7
            r7 = r9
            r9 = r10
            r8 = r11
        L8e:
            kotlin.coroutines.CoroutineContext r15 = (kotlin.coroutines.CoroutineContext) r15
            androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 r4 = new androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1
            r6 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            r12 = 0
            r0.L$0 = r12
            r0.L$1 = r12
            r0.label = r3
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r15, r4, r0)
            if (r12 != r1) goto La4
        La3:
            return r1
        La4:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.DBUtil.performSuspending(com.android.systemui.communal.data.db.CommunalDatabase, boolean, com.android.systemui.communal.data.db.CommunalWidgetDao_Impl$$ExternalSyntheticLambda0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
