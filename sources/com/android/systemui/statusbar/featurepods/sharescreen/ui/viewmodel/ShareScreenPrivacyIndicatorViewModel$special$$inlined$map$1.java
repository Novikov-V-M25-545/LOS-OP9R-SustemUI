package com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1 implements Flow {
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ ShareScreenPrivacyIndicatorViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ ShareScreenPrivacyIndicatorViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r13
                com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1$2$1
                r0.<init>(r13)
            L18:
                java.lang.Object r13 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r11 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                java.lang.Object r11 = r0.L$1
                com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1$2$1 r11 = (com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r11
                kotlin.ResultKt.throwOnFailure(r13)
                goto L7c
            L2f:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L37:
                kotlin.ResultKt.throwOnFailure(r13)
                kotlinx.coroutines.flow.FlowCollector r11 = r11.$this_unsafeFlow
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                r13 = 0
                com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipId$ShareScreenPrivacyIndicator r5 = com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipId.ShareScreenPrivacyIndicator.INSTANCE
                if (r12 == 0) goto L63
                com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipModel$Shown r4 = new com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipModel$Shown
                com.android.systemui.statusbar.featurepods.popups.ui.model.ChipIcon r12 = new com.android.systemui.statusbar.featurepods.popups.ui.model.ChipIcon
                com.android.systemui.common.shared.model.Icon$Resource r2 = new com.android.systemui.common.shared.model.Icon$Resource
                r6 = 2131233091(0x7f080943, float:1.808231E38)
                r2.<init>(r6, r13)
                r12.<init>(r2, r13)
                java.util.List r6 = java.util.Collections.singletonList(r12)
                r9 = 0
                r10 = 496(0x1f0, float:6.95E-43)
                r7 = 0
                r8 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                goto L68
            L63:
                com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipModel$Hidden r4 = new com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipModel$Hidden
                r4.<init>(r5)
            L68:
                r0.L$0 = r13
                r0.L$1 = r13
                r0.L$2 = r13
                r0.L$3 = r13
                r12 = 0
                r0.I$0 = r12
                r0.label = r3
                java.lang.Object r11 = r11.emit(r4, r0)
                if (r11 != r1) goto L7c
                return r1
            L7c:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
        ShareScreenPrivacyIndicatorViewModel shareScreenPrivacyIndicatorViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = shareScreenPrivacyIndicatorViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
