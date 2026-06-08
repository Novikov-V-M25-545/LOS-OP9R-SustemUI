package com.android.wm.shell.common;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkSerializer {
    public final BufferedChannel channel;

    /* JADX INFO: renamed from: com.android.wm.shell.common.WorkSerializer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WorkSerializer.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
        
            if (r10.invoke(r9) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0084 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0062 -> B:28:0x0073). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0065 -> B:28:0x0073). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0075 -> B:28:0x0073). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 0
                r3 = 2
                r4 = 1
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                if (r1 == 0) goto L2f
                if (r1 == r4) goto L27
                if (r1 != r3) goto L1f
                java.lang.Object r1 = r9.L$1
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                goto L73
            L1b:
                r10 = move-exception
                goto L65
            L1d:
                r10 = move-exception
                goto L75
            L1f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L27:
                java.lang.Object r1 = r9.L$0
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r10)
                goto L4a
            L2f:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.wm.shell.common.WorkSerializer r10 = com.android.wm.shell.common.WorkSerializer.this
                kotlinx.coroutines.channels.BufferedChannel r10 = r10.channel
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r10 = r10.iterator()
            L3a:
                r9.L$0 = r10
                r9.L$1 = r2
                r9.label = r4
                java.lang.Object r1 = r10.hasNext(r9)
                if (r1 != r0) goto L47
                goto L64
            L47:
                r8 = r1
                r1 = r10
                r10 = r8
            L4a:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L84
                java.lang.Object r10 = r1.next()
                kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
                r9.L$0 = r1     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                r9.L$1 = r2     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                r9.label = r3     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                java.lang.Object r10 = r10.invoke(r9)     // Catch: java.lang.Throwable -> L1b java.util.concurrent.CancellationException -> L1d
                if (r10 != r0) goto L73
            L64:
                return r0
            L65:
                com.android.wm.shell.protolog.ShellProtoLogGroup r6 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL
                r10.printStackTrace()
                java.lang.Object[] r10 = new java.lang.Object[]{r5}
                java.lang.String r7 = "Error in CoroutineQueue %s"
                com.android.internal.protolog.ProtoLog.e(r6, r7, r10)
            L73:
                r10 = r1
                goto L3a
            L75:
                com.android.wm.shell.protolog.ShellProtoLogGroup r6 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL
                r10.printStackTrace()
                java.lang.Object[] r10 = new java.lang.Object[]{r5}
                java.lang.String r7 = "CoroutineQueue got cancelled %s"
                com.android.internal.protolog.ProtoLog.w(r6, r7, r10)
                goto L73
            L84:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.WorkSerializer.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public WorkSerializer(CoroutineScope coroutineScope) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        WorkSerializer$$ExternalSyntheticLambda0 workSerializer$$ExternalSyntheticLambda0 = new WorkSerializer$$ExternalSyntheticLambda0();
        workSerializer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.channel = ChannelKt.Channel(Integer.MAX_VALUE, bufferOverflow, workSerializer$$ExternalSyntheticLambda0);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
    }
}
