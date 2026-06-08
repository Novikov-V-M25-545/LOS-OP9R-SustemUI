package com.android.systemui.display.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ ConnectedDisplayInteractorImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl r0 = r6.this$0
            boolean r1 = r8 instanceof com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2$1 r1 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2$1 r1 = new com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2$1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            java.lang.Object r6 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r1.L$1
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2$1 r6 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            r8 = r7
            android.view.Display r8 = (android.view.Display) r8
            if (r8 == 0) goto L6e
            int r3 = r8.getType()
            r5 = 2
            if (r3 != r5) goto L4b
            goto L59
        L4b:
            android.companion.virtual.VirtualDeviceManager r0 = r0.virtualDeviceManager
            if (r0 == 0) goto L6e
            int r8 = r8.getDisplayId()
            boolean r8 = r0.isVirtualDeviceOwnedMirrorDisplay(r8)
            if (r8 == 0) goto L6e
        L59:
            r8 = 0
            r1.L$0 = r8
            r1.L$1 = r8
            r1.L$2 = r8
            r1.L$3 = r8
            r8 = 0
            r1.I$0 = r8
            r1.label = r4
            java.lang.Object r6 = r6.emit(r7, r1)
            if (r6 != r2) goto L6e
            return r2
        L6e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$special$$inlined$filter$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
