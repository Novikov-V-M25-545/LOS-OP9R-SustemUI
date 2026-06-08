package kotlinx.coroutines.flow;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StartedWhileSubscribed implements SharingStarted {
    public long replayExpiration;
    public long stopTimeout;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj2).intValue();
            AnonymousClass1 anonymousClass1 = StartedWhileSubscribed.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (FlowCollector) obj;
            anonymousClass1.I$0 = iIntValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
        
            if (r0.emit(r13, r12) == r2) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0090, code lost:
        
            if (r0.emit(r13, r12) != r2) goto L35;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                int r1 = r12.I$0
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r12.label
                r4 = 0
                r5 = 5
                r6 = 4
                r7 = 3
                r8 = 2
                r9 = 1
                if (r3 == 0) goto L35
                if (r3 == r9) goto L31
                if (r3 == r8) goto L2d
                if (r3 == r7) goto L29
                if (r3 == r6) goto L25
                if (r3 != r5) goto L1d
                goto L31
            L1d:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L25:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L84
            L29:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L73
            L2d:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L5a
            L31:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L93
            L35:
                kotlin.ResultKt.throwOnFailure(r13)
                if (r1 <= 0) goto L49
                kotlinx.coroutines.flow.SharingCommand r13 = kotlinx.coroutines.flow.SharingCommand.START
                r12.L$0 = r4
                r12.I$0 = r1
                r12.label = r9
                java.lang.Object r12 = r0.emit(r13, r12)
                if (r12 != r2) goto L93
                goto L92
            L49:
                kotlinx.coroutines.flow.StartedWhileSubscribed r13 = kotlinx.coroutines.flow.StartedWhileSubscribed.this
                long r9 = r13.stopTimeout
                r12.L$0 = r0
                r12.I$0 = r1
                r12.label = r8
                java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r9, r12)
                if (r13 != r2) goto L5a
                goto L92
            L5a:
                kotlinx.coroutines.flow.StartedWhileSubscribed r13 = kotlinx.coroutines.flow.StartedWhileSubscribed.this
                long r8 = r13.replayExpiration
                r10 = 0
                int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r13 <= 0) goto L84
                kotlinx.coroutines.flow.SharingCommand r13 = kotlinx.coroutines.flow.SharingCommand.STOP
                r12.L$0 = r0
                r12.I$0 = r1
                r12.label = r7
                java.lang.Object r13 = r0.emit(r13, r12)
                if (r13 != r2) goto L73
                goto L92
            L73:
                kotlinx.coroutines.flow.StartedWhileSubscribed r13 = kotlinx.coroutines.flow.StartedWhileSubscribed.this
                long r7 = r13.replayExpiration
                r12.L$0 = r0
                r12.I$0 = r1
                r12.label = r6
                java.lang.Object r13 = kotlinx.coroutines.DelayKt.delay(r7, r12)
                if (r13 != r2) goto L84
                goto L92
            L84:
                kotlinx.coroutines.flow.SharingCommand r13 = kotlinx.coroutines.flow.SharingCommand.STOP_AND_RESET_REPLAY_CACHE
                r12.L$0 = r4
                r12.I$0 = r1
                r12.label = r5
                java.lang.Object r12 = r0.emit(r13, r12)
                if (r12 != r2) goto L93
            L92:
                return r2
            L93:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedWhileSubscribed$command$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((SharingCommand) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SharingCommand sharingCommand = (SharingCommand) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(sharingCommand != SharingCommand.START);
        }
    }

    @Override // kotlinx.coroutines.flow.SharingStarted
    public final Flow command(StateFlow stateFlow) {
        return FlowKt.distinctUntilChanged(FlowKt.dropWhile(FlowKt.transformLatest(stateFlow, new AnonymousClass1(null)), new AnonymousClass2(2, null)));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof StartedWhileSubscribed)) {
            return false;
        }
        StartedWhileSubscribed startedWhileSubscribed = (StartedWhileSubscribed) obj;
        return this.stopTimeout == startedWhileSubscribed.stopTimeout && this.replayExpiration == startedWhileSubscribed.replayExpiration;
    }

    public final int hashCode() {
        return Long.hashCode(this.replayExpiration) + (Long.hashCode(this.stopTimeout) * 31);
    }

    public final String toString() {
        ListBuilder listBuilder = new ListBuilder(2);
        long j = this.stopTimeout;
        if (j > 0) {
            listBuilder.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.replayExpiration;
        if (j2 < Long.MAX_VALUE) {
            listBuilder.add("replayExpiration=" + j2 + "ms");
        }
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("SharingStarted.WhileSubscribed(", CollectionsKt.joinToString$default(listBuilder.build(), null, null, null, null, 63), ")");
    }
}
