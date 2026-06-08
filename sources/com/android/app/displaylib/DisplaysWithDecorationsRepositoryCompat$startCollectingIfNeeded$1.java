package com.android.app.displaylib;

import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef $oldDisplays;
    int label;
    final /* synthetic */ DisplaysWithDecorationsRepositoryCompat this$0;

    /* JADX INFO: renamed from: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ Ref$ObjectRef $oldDisplays;
        public /* synthetic */ DisplaysWithDecorationsRepositoryCompat this$0;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.util.Set r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$emit$1 r0 = (com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$emit$1 r0 = new com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$emit$1
                r0.<init>(r9, r11)
            L18:
                java.lang.Object r11 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L56
                if (r2 != r4) goto L4e
                int r9 = r0.I$0
                java.lang.Object r10 = r0.L$8
                kotlinx.coroutines.CoroutineDispatcher r10 = (kotlinx.coroutines.CoroutineDispatcher) r10
                java.lang.Object r10 = r0.L$7
                com.android.app.displaylib.DisplayDecorationListener r10 = (com.android.app.displaylib.DisplayDecorationListener) r10
                java.lang.Object r10 = r0.L$6
                java.util.Map$Entry r10 = (java.util.Map.Entry) r10
                java.lang.Object r10 = r0.L$5
                java.util.Iterator r10 = (java.util.Iterator) r10
                java.lang.Object r2 = r0.L$4
                java.util.Map r2 = (java.util.Map) r2
                java.lang.Object r2 = r0.L$3
                java.util.Set r2 = (java.util.Set) r2
                java.lang.Object r5 = r0.L$2
                java.util.Set r5 = (java.util.Set) r5
                java.lang.Object r6 = r0.L$1
                java.util.Set r6 = (java.util.Set) r6
                java.lang.Object r6 = r0.L$0
                java.util.Set r6 = (java.util.Set) r6
                kotlin.ResultKt.throwOnFailure(r11)
                goto L7e
            L4e:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L56:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.jvm.internal.Ref$ObjectRef r11 = r9.$oldDisplays
                java.lang.Object r2 = r11.element
                java.util.Set r2 = (java.util.Set) r2
                r11.element = r10
                r11 = r2
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.Set r11 = kotlin.collections.SetsKt.minus(r10, r11)
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.Set r10 = kotlin.collections.SetsKt.minus(r2, r10)
                com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat r9 = r9.this$0
                java.util.concurrent.ConcurrentHashMap r9 = r9.displayDecorationListenersWithDispatcher
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
                r2 = r10
                r5 = r11
                r10 = r9
                r9 = r3
            L7e:
                boolean r11 = r10.hasNext()
                if (r11 == 0) goto Lbb
                java.lang.Object r11 = r10.next()
                java.util.Map$Entry r11 = (java.util.Map.Entry) r11
                java.lang.Object r6 = r11.getKey()
                com.android.app.displaylib.DisplayDecorationListener r6 = (com.android.app.displaylib.DisplayDecorationListener) r6
                java.lang.Object r11 = r11.getValue()
                kotlinx.coroutines.CoroutineDispatcher r11 = (kotlinx.coroutines.CoroutineDispatcher) r11
                com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1 r7 = new com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1$1$1$1
                r8 = 0
                r7.<init>(r5, r2, r6, r8)
                r0.L$0 = r8
                r0.L$1 = r8
                r0.L$2 = r5
                r0.L$3 = r2
                r0.L$4 = r8
                r0.L$5 = r10
                r0.L$6 = r8
                r0.L$7 = r8
                r0.L$8 = r8
                r0.I$0 = r9
                r0.I$1 = r3
                r0.label = r4
                java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r7, r0)
                if (r11 != r1) goto L7e
                return r1
            Lbb:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1.AnonymousClass1.emit(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1(DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displaysWithDecorationsRepositoryCompat;
        this.$oldDisplays = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1(this.this$0, this.$oldDisplays, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((DisplaysWithDecorationsRepositoryCompat$startCollectingIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow displayIdsWithSystemDecorations = this.this$0.displayRepository.getDisplayIdsWithSystemDecorations();
            Ref$ObjectRef ref$ObjectRef = this.$oldDisplays;
            DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$oldDisplays = ref$ObjectRef;
            anonymousClass1.this$0 = displaysWithDecorationsRepositoryCompat;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (displayIdsWithSystemDecorations.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
