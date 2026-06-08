package com.android.systemui.util.ui;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AnimatedValueKt {

    /* JADX INFO: renamed from: com.android.systemui.util.ui.AnimatedValueKt$toAnimatedValueFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (FlowCollector) obj;
            anonymousClass1.L$1 = (AnimatableEvent) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
        
            if (r0.emit(r3, r10) == r2) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = r10.L$1
                com.android.systemui.util.ui.AnimatableEvent r1 = (com.android.systemui.util.ui.AnimatableEvent) r1
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r10.label
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                if (r3 == 0) goto L3e
                if (r3 == r6) goto L31
                if (r3 == r5) goto L25
                if (r3 != r4) goto L1d
                kotlin.ResultKt.throwOnFailure(r11)
                goto L9c
            L1d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L25:
                boolean r1 = r10.Z$0
                java.lang.Object r3 = r10.L$3
                kotlinx.coroutines.CompletableDeferred r3 = (kotlinx.coroutines.CompletableDeferred) r3
                java.lang.Object r3 = r10.L$2
                kotlin.ResultKt.throwOnFailure(r11)
                goto L83
            L31:
                boolean r1 = r10.Z$0
                java.lang.Object r3 = r10.L$3
                kotlinx.coroutines.CompletableDeferred r3 = (kotlinx.coroutines.CompletableDeferred) r3
                java.lang.Object r6 = r10.L$2
                kotlin.ResultKt.throwOnFailure(r11)
                r11 = r6
                goto L6d
            L3e:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r1.value
                boolean r1 = r1.startAnimating
                if (r1 == 0) goto L84
                kotlinx.coroutines.CompletableDeferredImpl r3 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default()
                com.android.systemui.util.ui.AnimatedValue$Animating r8 = new com.android.systemui.util.ui.AnimatedValue$Animating
                com.android.systemui.util.ui.AnimatedValueKt$toAnimatedValueFlow$1$$ExternalSyntheticLambda0 r9 = new com.android.systemui.util.ui.AnimatedValueKt$toAnimatedValueFlow$1$$ExternalSyntheticLambda0
                r9.<init>()
                r9.f$0 = r3
                java.lang.invoke.VarHandle.storeStoreFence()
                r8.<init>(r11, r9)
                r10.L$0 = r0
                r10.L$1 = r7
                r10.L$2 = r11
                r10.L$3 = r3
                r10.Z$0 = r1
                r10.label = r6
                java.lang.Object r6 = r0.emit(r8, r10)
                if (r6 != r2) goto L6d
                goto L9b
            L6d:
                r10.L$0 = r0
                r10.L$1 = r7
                r10.L$2 = r11
                r10.L$3 = r7
                r10.Z$0 = r1
                r10.label = r5
                kotlinx.coroutines.CompletableDeferredImpl r3 = (kotlinx.coroutines.CompletableDeferredImpl) r3
                java.lang.Object r3 = r3.awaitInternal(r10)
                if (r3 != r2) goto L82
                goto L9b
            L82:
                r3 = r11
            L83:
                r11 = r3
            L84:
                com.android.systemui.util.ui.AnimatedValue$NotAnimating r3 = new com.android.systemui.util.ui.AnimatedValue$NotAnimating
                r3.<init>(r11)
                r10.L$0 = r7
                r10.L$1 = r7
                r10.L$2 = r7
                r10.L$3 = r7
                r10.Z$0 = r1
                r10.label = r4
                java.lang.Object r10 = r0.emit(r3, r10)
                if (r10 != r2) goto L9c
            L9b:
                return r2
            L9c:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.ui.AnimatedValueKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final ChannelFlowTransformLatest toAnimatedValueFlow(Flow flow) {
        return FlowKt.transformLatest(flow, new AnonymousClass1(3, null));
    }
}
