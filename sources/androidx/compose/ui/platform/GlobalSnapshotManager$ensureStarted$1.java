package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class GlobalSnapshotManager$ensureStarted$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Channel $channel;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalSnapshotManager$ensureStarted$1(Channel channel, Continuation continuation) {
        super(2, continuation);
        this.$channel = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlobalSnapshotManager$ensureStarted$1(this.$channel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GlobalSnapshotManager$ensureStarted$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003e A[Catch: all -> 0x0015, TryCatch #1 {all -> 0x0015, blocks: (B:6:0x0011, B:17:0x0036, B:19:0x003e, B:20:0x004c, B:26:0x005a, B:14:0x0029, B:28:0x005d, B:30:0x0062, B:31:0x0063, B:13:0x0024, B:21:0x004d, B:23:0x0053), top: B:40:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0033 -> B:17:0x0036). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            java.lang.Object r1 = r6.L$1
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            java.lang.Object r3 = r6.L$0
            kotlinx.coroutines.channels.Channel r3 = (kotlinx.coroutines.channels.Channel) r3
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L15
            goto L36
        L15:
            r6 = move-exception
            goto L6b
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.Channel r3 = r6.$channel
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r7 = r3.iterator()     // Catch: java.lang.Throwable -> L15
            r1 = r7
        L29:
            r6.L$0 = r3     // Catch: java.lang.Throwable -> L15
            r6.L$1 = r1     // Catch: java.lang.Throwable -> L15
            r6.label = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = r1.hasNext(r6)     // Catch: java.lang.Throwable -> L15
            if (r7 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L15
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L15
            if (r7 == 0) goto L64
            java.lang.Object r7 = r1.next()     // Catch: java.lang.Throwable -> L15
            kotlin.Unit r7 = (kotlin.Unit) r7     // Catch: java.lang.Throwable -> L15
            java.util.concurrent.atomic.AtomicBoolean r7 = androidx.compose.ui.platform.GlobalSnapshotManager.sent     // Catch: java.lang.Throwable -> L15
            r4 = 0
            r7.set(r4)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = androidx.compose.runtime.snapshots.SnapshotKt.lock     // Catch: java.lang.Throwable -> L15
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L15
            androidx.compose.runtime.snapshots.GlobalSnapshot r5 = androidx.compose.runtime.snapshots.SnapshotKt.globalSnapshot     // Catch: java.lang.Throwable -> L61
            androidx.collection.MutableScatterSet r5 = r5.modified     // Catch: java.lang.Throwable -> L61
            if (r5 == 0) goto L5a
            boolean r5 = r5.isNotEmpty()     // Catch: java.lang.Throwable -> L61
            if (r5 != r2) goto L5a
            r4 = r2
        L5a:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L15
            if (r4 == 0) goto L29
            androidx.compose.runtime.snapshots.SnapshotKt.access$advanceGlobalSnapshot()     // Catch: java.lang.Throwable -> L15
            goto L29
        L61:
            r6 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L15
            throw r6     // Catch: java.lang.Throwable -> L15
        L64:
            r6 = 0
            r3.cancel(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6b:
            throw r6     // Catch: java.lang.Throwable -> L6c
        L6c:
            r7 = move-exception
            kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r3, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
