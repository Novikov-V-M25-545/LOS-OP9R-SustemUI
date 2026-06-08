package com.android.systemui.qs.tiles.base.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewModelImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_unsafeTransform$inlined;
    public /* synthetic */ QSTileViewModelImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ QSTileViewModelImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl r0 = r9.this$0
                com.android.systemui.qs.tiles.base.shared.model.QSTileConfig r1 = r0.config
                boolean r2 = r11 instanceof com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r11
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1$2$1 r2 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1$2$1 r2 = new com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1$2$1
                r2.<init>(r11)
            L1c:
                java.lang.Object r11 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3b
                if (r4 != r5) goto L33
                java.lang.Object r9 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r2.L$1
                com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1$2$1 r9 = (com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto L95
            L33:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3b:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = 0
                if (r10 == 0) goto L80
                kotlin.jvm.functions.Function0 r4 = r0.mapper
                java.lang.Object r4 = r4.invoke()
                com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper r4 = (com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper) r4
                com.android.systemui.qs.tiles.base.shared.model.QSTileState r4 = r4.map(r1, r10)
                com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger r0 = r0.qsTileLogger
                com.android.systemui.qs.pipeline.shared.TileSpec r1 = r1.tileSpec
                com.android.systemui.log.LogBuffer r0 = r0.getLogBuffer(r1)
                java.lang.String r1 = com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger.getLogTag(r1)
                com.android.systemui.log.core.LogLevel r6 = com.android.systemui.log.core.LogLevel.DEBUG
                com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger$$ExternalSyntheticLambda0 r7 = new com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger$$ExternalSyntheticLambda0
                r8 = 4
                r7.<init>(r8)
                com.android.systemui.log.core.LogMessage r1 = r0.obtain(r1, r6, r7, r11)
                java.lang.String r6 = com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger.toLogString(r4)
                r7 = r1
                com.android.systemui.log.LogMessageImpl r7 = (com.android.systemui.log.LogMessageImpl) r7
                r7.str1 = r6
                java.lang.String r10 = java.lang.String.valueOf(r10)
                r6 = 50
                java.lang.String r10 = kotlin.text.StringsKt.take(r6, r10)
                r7.str2 = r10
                r0.commit(r1)
                goto L81
            L80:
                r4 = r11
            L81:
                r2.L$0 = r11
                r2.L$1 = r11
                r2.L$2 = r11
                r2.L$3 = r11
                r10 = 0
                r2.I$0 = r10
                r2.label = r5
                java.lang.Object r9 = r9.emit(r4, r2)
                if (r9 != r3) goto L95
                return r3
            L95:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ QSTileViewModelImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        switch (this.$r8$classId) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$this_unsafeTransform$inlined;
                QSTileViewModelImpl qSTileViewModelImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = qSTileViewModelImpl;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
            default:
                SharedFlowImpl sharedFlowImpl = (SharedFlowImpl) this.$this_unsafeTransform$inlined;
                QSTileViewModelImpl qSTileViewModelImpl2 = this.this$0;
                QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2 qSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2 = new QSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2();
                qSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.$this_unsafeFlow = flowCollector;
                qSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2.this$0 = qSTileViewModelImpl2;
                VarHandle.storeStoreFence();
                sharedFlowImpl.collect(qSTileViewModelImpl$filterFalseActions$$inlined$filter$1$2, continuation);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }
}
