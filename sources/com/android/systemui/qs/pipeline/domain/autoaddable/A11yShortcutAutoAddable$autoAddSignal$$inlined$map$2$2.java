package com.android.systemui.qs.pipeline.domain.autoaddable;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ A11yShortcutAutoAddable this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable r0 = r5.this$0
            com.android.systemui.qs.pipeline.shared.TileSpec r0 = r0.spec
            boolean r1 = r7 instanceof com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2.AnonymousClass1
            if (r1 == 0) goto L17
            r1 = r7
            com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2$1 r1 = (com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.label = r2
            goto L1c
        L17:
            com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2$1 r1 = new com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2$1
            r1.<init>(r7)
        L1c:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3b
            if (r3 != r4) goto L33
            java.lang.Object r5 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$1
            com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2$1 r5 = (com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2.AnonymousClass1) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L69
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.FlowCollector r5 = r5.$this_unsafeFlow
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L4f
            com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$Add r6 = new com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$Add
            r7 = -1
            r6.<init>(r0, r7)
            goto L54
        L4f:
            com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$Remove r6 = new com.android.systemui.qs.pipeline.domain.model.AutoAddSignal$Remove
            r6.<init>(r0)
        L54:
            r7 = 0
            r1.L$0 = r7
            r1.L$1 = r7
            r1.L$2 = r7
            r1.L$3 = r7
            r7 = 0
            r1.I$0 = r7
            r1.label = r4
            java.lang.Object r5 = r5.emit(r6, r1)
            if (r5 != r2) goto L69
            return r2
        L69:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.autoaddable.A11yShortcutAutoAddable$autoAddSignal$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
