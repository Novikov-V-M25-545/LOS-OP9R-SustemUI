package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ RecordDetailsTargetViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
            return RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2$1 r6 = (com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L96
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            java.util.List r7 = (java.util.List) r7
            kotlin.collections.builders.ListBuilder r2 = kotlin.collections.CollectionsKt__CollectionsJVMKt.createListBuilder()
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel$EntireScreen r4 = new com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel$EntireScreen
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel r6 = r6.this$0
            android.view.Display r6 = r6.display
            com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget$Fullscreen r5 = new com.android.systemui.screencapture.common.shared.model.ScreenCaptureTarget$Fullscreen
            int r6 = r6.getDisplayId()
            r5.<init>(r6)
            r4.<init>()
            r4.screenCaptureTarget = r5
            r6 = 2131954292(0x7f130a74, float:1.954508E38)
            r4.labelRes = r6
            r4.isSelectable = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.add(r4)
            if (r7 == 0) goto L78
            boolean r6 = r7.isEmpty()
            if (r6 == 0) goto L6c
            goto L78
        L6c:
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel$SingleApp r6 = new com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel$SingleApp
            java.lang.Object r7 = kotlin.collections.CollectionsKt.first(r7)
            com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r7 = (com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask) r7
            r6.<init>(r7)
            goto L7a
        L78:
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel$SingleAppNoRecents r6 = com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel.SingleAppNoRecents.INSTANCE
        L7a:
            r2.add(r6)
            kotlin.collections.builders.ListBuilder r6 = r2.build()
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.L$2 = r7
            r0.L$3 = r7
            r7 = 0
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r6 = r8.emit(r6, r0)
            if (r6 != r1) goto L96
            return r1
        L96:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel$onActivated$2$2$invokeSuspend$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
