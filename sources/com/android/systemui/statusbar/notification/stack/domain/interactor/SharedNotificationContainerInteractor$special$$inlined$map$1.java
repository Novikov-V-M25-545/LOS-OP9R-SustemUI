package com.android.systemui.statusbar.notification.stack.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SharedNotificationContainerInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Lazy $largeScreenHeaderHelperLazy$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ SharedNotificationContainerInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ Lazy $largeScreenHeaderHelperLazy$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SharedNotificationContainerInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
            /*
                r10 = this;
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor r0 = r10.this$0
                boolean r1 = r12 instanceof com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r1 == 0) goto L15
                r1 = r12
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1 r1 = (com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.label = r2
                goto L1a
            L15:
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1 r1 = new com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1
                r1.<init>(r12)
            L1a:
                java.lang.Object r12 = r1.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r3 = r1.label
                r4 = 1
                if (r3 == 0) goto L3a
                if (r3 != r4) goto L32
                java.lang.Object r10 = r1.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r10 = r1.L$1
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1$2$1 r10 = (com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r10
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lb3
            L32:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3a:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlinx.coroutines.flow.FlowCollector r12 = r10.$this_unsafeFlow
                kotlin.Unit r11 = (kotlin.Unit) r11
                dagger.Lazy r11 = r0.splitShadeStateController
                java.lang.Object r11 = r11.get()
                com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl r11 = (com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl) r11
                android.content.Context r3 = r0.context
                android.content.res.Resources r3 = r3.getResources()
                boolean r11 = r11.shouldUseSplitNotificationShade(r3)
                android.content.Context r0 = r0.context
                android.content.res.Resources r0 = r0.getResources()
                com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$ConfigurationBasedDimensions r3 = new com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$ConfigurationBasedDimensions
                r5 = 2131034212(0x7f050064, float:1.7678935E38)
                boolean r5 = r0.getBoolean(r5)
                r6 = 2131167659(0x7f0709ab, float:1.7949598E38)
                int r6 = r0.getDimensionPixelSize(r6)
                r7 = 2131167658(0x7f0709aa, float:1.7949596E38)
                int r7 = r0.getDimensionPixelSize(r7)
                r8 = 2131167660(0x7f0709ac, float:1.79496E38)
                int r8 = r0.getDimensionPixelSize(r8)
                dagger.Lazy r10 = r10.$largeScreenHeaderHelperLazy$inlined
                java.lang.Object r10 = r10.get()
                com.android.systemui.shade.LargeScreenHeaderHelper r10 = (com.android.systemui.shade.LargeScreenHeaderHelper) r10
                int r10 = r10.getLargeScreenHeaderHeight()
                r9 = 2131166155(0x7f0703cb, float:1.7946547E38)
                int r0 = r0.getDimensionPixelSize(r9)
                r3.<init>()
                r3.useSplitShade = r11
                r3.useLargeScreenHeader = r5
                r3.marginHorizontal = r6
                r3.marginBottom = r7
                r3.marginTop = r8
                r3.marginTopLargeScreen = r10
                r3.keyguardSplitShadeTopMargin = r0
                java.lang.invoke.VarHandle.storeStoreFence()
                r10 = 0
                r1.L$0 = r10
                r1.L$1 = r10
                r1.L$2 = r10
                r1.L$3 = r10
                r10 = 0
                r1.I$0 = r10
                r1.label = r4
                java.lang.Object r10 = r12.emit(r3, r1)
                if (r10 != r2) goto Lb3
                return r2
            Lb3:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        SharedNotificationContainerInteractor sharedNotificationContainerInteractor = this.this$0;
        Lazy lazy = this.$largeScreenHeaderHelperLazy$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = sharedNotificationContainerInteractor;
        anonymousClass2.$largeScreenHeaderHelperLazy$inlined = lazy;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
