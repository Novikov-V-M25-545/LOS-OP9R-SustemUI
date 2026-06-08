package androidx.room;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class TriggerBasedInvalidationTracker$createFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ String[] $resolvedTableNames;
    final /* synthetic */ int[] $tableIds;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* JADX INFO: renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ TriggerBasedInvalidationTracker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Continuation continuation) {
            super(2, continuation);
            this.this$0 = triggerBasedInvalidationTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.this$0;
                this.label = 1;
                if (triggerBasedInvalidationTracker.syncTriggers$room_runtime(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ Ref$ObjectRef $currentVersions;
        public /* synthetic */ boolean $emitInitialState;
        public /* synthetic */ String[] $resolvedTableNames;
        public /* synthetic */ int[] $tableIds;

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
        
            if (r1.emit(r12, r3) == r4) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
        
            if (r1.emit(r12, r3) == r4) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
        
            return r4;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(int[] r13, kotlin.coroutines.Continuation r14) {
            /*
                r12 = this;
                java.lang.String[] r0 = r12.$resolvedTableNames
                kotlinx.coroutines.flow.FlowCollector r1 = r12.$$this$flow
                kotlin.jvm.internal.Ref$ObjectRef r2 = r12.$currentVersions
                boolean r3 = r14 instanceof androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
                if (r3 == 0) goto L19
                r3 = r14
                androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = (androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L19
                int r4 = r4 - r5
                r3.label = r4
                goto L1e
            L19:
                androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
                r3.<init>(r12, r14)
            L1e:
                java.lang.Object r14 = r3.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r5 = r3.label
                r6 = 2
                r7 = 1
                if (r5 == 0) goto L3e
                if (r5 == r7) goto L35
                if (r5 != r6) goto L2d
                goto L35
            L2d:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L35:
                java.lang.Object r12 = r3.L$0
                r13 = r12
                int[] r13 = (int[]) r13
                kotlin.ResultKt.throwOnFailure(r14)
                goto L9a
            L3e:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r2.element
                if (r14 != 0) goto L58
                boolean r12 = r12.$emitInitialState
                if (r12 == 0) goto L9a
                java.util.Set r12 = kotlin.collections.ArraysKt.toSet(r0)
                r3.L$0 = r13
                r3.label = r7
                java.lang.Object r12 = r1.emit(r12, r3)
                if (r12 != r4) goto L9a
                goto L99
            L58:
                int[] r12 = r12.$tableIds
                java.util.ArrayList r14 = new java.util.ArrayList
                r14.<init>()
                int r5 = r0.length
                r7 = 0
                r8 = r7
            L62:
                if (r7 >= r5) goto L85
                r9 = r0[r7]
                int r10 = r8 + 1
                java.lang.Object r11 = r2.element
                if (r11 == 0) goto L7d
                int[] r11 = (int[]) r11
                r8 = r12[r8]
                r11 = r11[r8]
                r8 = r13[r8]
                if (r11 == r8) goto L79
                r14.add(r9)
            L79:
                int r7 = r7 + 1
                r8 = r10
                goto L62
            L7d:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "Required value was null."
                r12.<init>(r13)
                throw r12
            L85:
                boolean r12 = r14.isEmpty()
                if (r12 != 0) goto L9a
                java.util.Set r12 = kotlin.collections.CollectionsKt.toSet(r14)
                r3.L$0 = r13
                r3.label = r6
                java.lang.Object r12 = r1.emit(r12, r3)
                if (r12 != r4) goto L9a
            L99:
                return r4
            L9a:
                r2.element = r13
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.AnonymousClass2.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, int[] iArr, boolean z, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.this$0 = triggerBasedInvalidationTracker;
        this.$tableIds = iArr;
        this.$emitInitialState = z;
        this.$resolvedTableNames = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.this$0, this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, continuation);
        triggerBasedInvalidationTracker$createFlow$1.L$0 = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((TriggerBasedInvalidationTracker$createFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext((kotlin.coroutines.CoroutineContext) r11, r5, r10) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L24
            if (r1 == r3) goto L18
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L18:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L21
            kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L21
            r11.<init>()     // Catch: java.lang.Throwable -> L21
            throw r11     // Catch: java.lang.Throwable -> L21
        L21:
            r11 = move-exception
            goto L97
        L24:
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6d
        L2c:
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L59
        L34:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            androidx.room.TriggerBasedInvalidationTracker r1 = r10.this$0
            androidx.room.ObservedTableStates r1 = r1.observedTableStates
            int[] r6 = r10.$tableIds
            boolean r1 = r1.onObserverAdded$room_runtime(r6)
            if (r1 == 0) goto L6e
            androidx.room.TriggerBasedInvalidationTracker r1 = r10.this$0
            androidx.room.RoomDatabase r1 = r1.database
            r10.L$0 = r11
            r10.label = r5
            kotlin.coroutines.CoroutineContext r1 = androidx.room.util.DBUtil.getCoroutineContext(r1, r10)
            if (r1 != r0) goto L56
            goto L6c
        L56:
            r9 = r1
            r1 = r11
            r11 = r9
        L59:
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1 r5 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1
            androidx.room.TriggerBasedInvalidationTracker r6 = r10.this$0
            r5.<init>(r6, r2)
            r10.L$0 = r1
            r10.label = r4
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r5, r10)
            if (r11 != r0) goto L6d
        L6c:
            return r0
        L6d:
            r11 = r1
        L6e:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L21
            r1.<init>()     // Catch: java.lang.Throwable -> L21
            androidx.room.TriggerBasedInvalidationTracker r4 = r10.this$0     // Catch: java.lang.Throwable -> L21
            androidx.room.ObservedTableVersions r4 = r4.observedTableVersions     // Catch: java.lang.Throwable -> L21
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2 r5 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2     // Catch: java.lang.Throwable -> L21
            boolean r6 = r10.$emitInitialState     // Catch: java.lang.Throwable -> L21
            java.lang.String[] r7 = r10.$resolvedTableNames     // Catch: java.lang.Throwable -> L21
            int[] r8 = r10.$tableIds     // Catch: java.lang.Throwable -> L21
            r5.<init>()     // Catch: java.lang.Throwable -> L21
            r5.$currentVersions = r1     // Catch: java.lang.Throwable -> L21
            r5.$emitInitialState = r6     // Catch: java.lang.Throwable -> L21
            r5.$$this$flow = r11     // Catch: java.lang.Throwable -> L21
            r5.$resolvedTableNames = r7     // Catch: java.lang.Throwable -> L21
            r5.$tableIds = r8     // Catch: java.lang.Throwable -> L21
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L21
            r10.L$0 = r2     // Catch: java.lang.Throwable -> L21
            r10.label = r3     // Catch: java.lang.Throwable -> L21
            r4.collect(r5, r10)     // Catch: java.lang.Throwable -> L21
            return r0
        L97:
            androidx.room.TriggerBasedInvalidationTracker r0 = r10.this$0
            androidx.room.ObservedTableStates r0 = r0.observedTableStates
            int[] r10 = r10.$tableIds
            r0.onObserverRemoved$room_runtime(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
