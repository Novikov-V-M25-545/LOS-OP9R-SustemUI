package com.android.systemui.qs.tiles.base.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ QSTileViewModelImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1, reason: invalid class name */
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
            return QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl r0 = r10.this$0
            boolean r1 = r12 instanceof com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r12
            com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1 r1 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1 r1 = new com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1
            r1.<init>(r12)
        L1a:
            java.lang.Object r12 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L39
            if (r3 != r4) goto L31
            java.lang.Object r10 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
            java.lang.Object r10 = r1.L$1
            com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2$1 r10 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.AnonymousClass1) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto La0
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L39:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.flow.FlowCollector r10 = r10.$this_unsafeFlow
            r12 = r11
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r12 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction) r12
            boolean r3 = r12 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
            if (r3 != 0) goto L5b
            boolean r3 = r12 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
            if (r3 == 0) goto L4a
            goto L5b
        L4a:
            boolean r3 = r12 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
            if (r3 == 0) goto L55
            com.android.systemui.plugins.FalsingManager r3 = r0.falsingManager
            boolean r3 = r3.isFalseLongTap(r4)
            goto L61
        L55:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L5b:
            com.android.systemui.plugins.FalsingManager r3 = r0.falsingManager
            boolean r3 = r3.isFalseTap(r4)
        L61:
            r5 = 0
            if (r3 == 0) goto L8a
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r6 = r0.qsTileLogger
            com.android.systemui.qs.tiles.base.shared.model.QSTileConfig r0 = r0.config
            com.android.systemui.qs.pipeline.shared.TileSpec r0 = r0.tileSpec
            com.android.systemui.log.LogBuffer r6 = r6.getLogBuffer(r0)
            java.lang.String r0 = com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger.getLogTag(r0)
            com.android.systemui.log.core.LogLevel r7 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger$$ExternalSyntheticLambda0 r8 = new com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger$$ExternalSyntheticLambda0
            r9 = 5
            r8.<init>(r9)
            com.android.systemui.log.core.LogMessage r0 = r6.obtain(r0, r7, r8, r5)
            java.lang.String r12 = com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger.toLogString(r12)
            r7 = r0
            com.android.systemui.log.LogMessageImpl r7 = (com.android.systemui.log.LogMessageImpl) r7
            r7.str1 = r12
            r6.commit(r0)
        L8a:
            if (r3 != 0) goto La0
            r1.L$0 = r5
            r1.L$1 = r5
            r1.L$2 = r5
            r1.L$3 = r5
            r12 = 0
            r1.I$0 = r12
            r1.label = r4
            java.lang.Object r10 = r10.emit(r11, r1)
            if (r10 != r2) goto La0
            return r2
        La0:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
