package com.android.systemui.keyguard.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsProgressBarViewModel$special$$inlined$map$2 implements Flow {
    public /* synthetic */ FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 $this_unsafeTransform$inlined;
    public /* synthetic */ SideFpsProgressBarViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SideFpsProgressBarViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel r0 = r8.this$0
                boolean r1 = r10 instanceof com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r10
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1 r1 = (com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1 r1 = new com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1
                r1.<init>(r10)
            L1a:
                java.lang.Object r10 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L32
                java.lang.Object r8 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r1.L$1
                com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2$2$1 r8 = (com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto Lb4
            L32:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3a:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$this_unsafeFlow
                kotlin.Pair r9 = (kotlin.Pair) r9
                java.lang.Object r10 = r9.component1()
                com.android.systemui.display.shared.model.DisplayRotation r10 = (com.android.systemui.display.shared.model.DisplayRotation) r10
                java.lang.Object r9 = r9.component2()
                com.android.systemui.biometrics.domain.model.SideFpsSensorLocation r9 = (com.android.systemui.biometrics.domain.model.SideFpsSensorLocation) r9
                android.content.Context r3 = r0.context
                android.content.res.Resources r3 = r3.getResources()
                r5 = 2131168122(0x7f070b7a, float:1.7950537E38)
                float r3 = r3.getDimension(r5)
                int r3 = (int) r3
                android.graphics.Point r5 = new android.graphics.Point
                int r6 = r9.left
                int r7 = r9.top
                r5.<init>(r6, r7)
                int r0 = r0.progressBarThickness
                int r0 = r0 + r3
                boolean r6 = r9.isSensorVerticalInDefaultOrientation
                boolean r7 = com.android.systemui.display.shared.model.DisplayRotationKt.isDefaultOrientation(r10)
                if (r6 != r7) goto L8b
                int r6 = r5.y
                int r9 = r9.length
                int r6 = r6 + r9
                r5.y = r6
                com.android.systemui.display.shared.model.DisplayRotation r9 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_180
                if (r10 == r9) goto L85
                com.android.systemui.display.shared.model.DisplayRotation r9 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_90
                if (r10 != r9) goto L7f
                goto L85
            L7f:
                int r9 = r5.x
                int r9 = r9 - r0
                r5.x = r9
                goto L9f
            L85:
                int r9 = r5.x
                int r9 = r9 + r3
                r5.x = r9
                goto L9f
            L8b:
                com.android.systemui.display.shared.model.DisplayRotation r9 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_0
                if (r10 == r9) goto L9a
                com.android.systemui.display.shared.model.DisplayRotation r9 = com.android.systemui.display.shared.model.DisplayRotation.ROTATION_90
                if (r10 != r9) goto L94
                goto L9a
            L94:
                int r9 = r5.y
                int r9 = r9 - r0
                r5.y = r9
                goto L9f
            L9a:
                int r9 = r5.y
                int r9 = r9 + r3
                r5.y = r9
            L9f:
                r9 = 0
                r1.L$0 = r9
                r1.L$1 = r9
                r1.L$2 = r9
                r1.L$3 = r9
                r9 = 0
                r1.I$0 = r9
                r1.label = r4
                java.lang.Object r8 = r8.emit(r5, r1)
                if (r8 != r2) goto Lb4
                return r2
            Lb4:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = this.$this_unsafeTransform$inlined;
        SideFpsProgressBarViewModel sideFpsProgressBarViewModel = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = sideFpsProgressBarViewModel;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__ZipKt$combine$$inlined$unsafeFlow$1.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
