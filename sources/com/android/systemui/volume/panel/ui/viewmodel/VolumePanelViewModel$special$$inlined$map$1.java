package com.android.systemui.volume.panel.ui.viewmodel;

import android.content.res.Resources;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Resources $resources$inlined;
    public /* synthetic */ FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 $this_unsafeTransform$inlined;
    public /* synthetic */ VolumePanelViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Resources $resources$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ VolumePanelViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1$2$1 r7 = (com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L83
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                android.content.res.Configuration r8 = (android.content.res.Configuration) r8
                com.android.systemui.volume.panel.ui.viewmodel.VolumePanelState r2 = new com.android.systemui.volume.panel.ui.viewmodel.VolumePanelState
                int r8 = r8.orientation
                android.content.res.Resources r4 = r7.$resources$inlined
                r5 = 2131034267(0x7f05009b, float:1.7679047E38)
                boolean r4 = r4.getBoolean(r5)
                r2.<init>(r8, r4)
                com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel r7 = r7.this$0
                com.android.systemui.volume.panel.shared.VolumePanelLogger r7 = r7.logger
                com.android.systemui.log.LogBuffer r7 = r7.logBuffer
                com.android.systemui.log.core.LogLevel r8 = com.android.systemui.log.core.LogLevel.DEBUG
                com.android.systemui.volume.panel.shared.VolumePanelLogger$$ExternalSyntheticLambda0 r4 = new com.android.systemui.volume.panel.shared.VolumePanelLogger$$ExternalSyntheticLambda0
                r5 = 7
                r4.<init>(r5)
                java.lang.String r5 = "SysUI_VolumePanel"
                r6 = 0
                com.android.systemui.log.core.LogMessage r8 = r7.obtain(r5, r8, r4, r6)
                java.lang.String r4 = r2.toString()
                r5 = r8
                com.android.systemui.log.LogMessageImpl r5 = (com.android.systemui.log.LogMessageImpl) r5
                r5.str1 = r4
                r7.commit(r8)
                r0.L$0 = r6
                r0.L$1 = r6
                r0.L$2 = r6
                r0.L$3 = r6
                r7 = 0
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r9.emit(r2, r0)
                if (r7 != r1) goto L83
                return r1
            L83:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this.$this_unsafeTransform$inlined;
        Resources resources = this.$resources$inlined;
        VolumePanelViewModel volumePanelViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$resources$inlined = resources;
        anonymousClass2.this$0 = volumePanelViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
