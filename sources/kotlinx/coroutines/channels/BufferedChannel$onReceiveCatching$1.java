package kotlinx.coroutines.channels;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class BufferedChannel$onReceiveCatching$1 extends FunctionReferenceImpl implements Function3 {
    public static final BufferedChannel$onReceiveCatching$1 INSTANCE = new BufferedChannel$onReceiveCatching$1();

    public BufferedChannel$onReceiveCatching$1() {
        super(3, BufferedChannel.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            r6 = this;
            r0 = r7
            kotlinx.coroutines.channels.BufferedChannel r0 = (kotlinx.coroutines.channels.BufferedChannel) r0
            r5 = r8
            kotlinx.coroutines.selects.SelectImplementation r5 = (kotlinx.coroutines.selects.SelectImplementation) r5
            kotlinx.atomicfu.AtomicRef r6 = r0.receiveSegment
            java.lang.Object r6 = r6.value
            kotlinx.coroutines.channels.ChannelSegment r6 = (kotlinx.coroutines.channels.ChannelSegment) r6
        Lc:
            boolean r7 = r0.isClosedForReceive()
            if (r7 == 0) goto L17
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.channels.BufferedChannelKt.CHANNEL_CLOSED
            r5.internalResult = r6
            goto L6a
        L17:
            kotlinx.atomicfu.AtomicLong r7 = r0.receivers
            r7.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = kotlinx.atomicfu.AtomicLong.FU
            long r3 = r8.getAndIncrement(r7)
            int r7 = kotlinx.coroutines.channels.BufferedChannelKt.SEGMENT_SIZE
            long r7 = (long) r7
            long r1 = r3 / r7
            long r7 = r3 % r7
            int r7 = (int) r7
            long r8 = r6.id
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 == 0) goto L3a
            kotlinx.coroutines.channels.ChannelSegment r8 = r0.findSegmentReceive(r1, r6)
            if (r8 != 0) goto L37
            goto Lc
        L37:
            r1 = r8
        L38:
            r2 = r7
            goto L3c
        L3a:
            r1 = r6
            goto L38
        L3c:
            java.lang.Object r6 = r0.updateCellReceive(r1, r2, r3, r5)
            r8 = r1
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.SUSPEND
            if (r6 != r7) goto L50
            if (r5 == 0) goto L48
            goto L49
        L48:
            r5 = 0
        L49:
            if (r5 == 0) goto L6a
            r5.disposableHandleOrSegment = r8
            r5.indexInSegment = r2
            goto L6a
        L50:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.FAILED
            if (r6 != r7) goto L61
            long r6 = r0.getSendersCounter$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 >= 0) goto L5f
            r8.cleanPrev()
        L5f:
            r6 = r8
            goto Lc
        L61:
            kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.channels.BufferedChannelKt.SUSPEND_NO_WAITER
            if (r6 == r7) goto L6d
            r8.cleanPrev()
            r5.internalResult = r6
        L6a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "unexpected"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BufferedChannel$onReceiveCatching$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
