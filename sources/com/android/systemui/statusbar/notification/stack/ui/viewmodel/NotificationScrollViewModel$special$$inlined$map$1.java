package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationScrollViewModel$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r6 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1 r6 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L9e
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                com.android.compose.animation.scene.ObservableTransitionState r7 = (com.android.compose.animation.scene.ObservableTransitionState) r7
                boolean r8 = r7 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
                r2 = 0
                if (r8 == 0) goto L4f
                com.android.compose.animation.scene.ObservableTransitionState$Idle r7 = (com.android.compose.animation.scene.ObservableTransitionState.Idle) r7
                com.android.compose.animation.scene.SceneKey r7 = r7.currentScene
                com.android.compose.animation.scene.SceneKey r8 = com.android.systemui.scene.shared.model.Scenes.QuickSettings
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
                goto L86
            L4f:
                boolean r8 = r7 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
                if (r8 == 0) goto La1
                com.android.compose.animation.scene.SceneKey r8 = com.android.systemui.scene.shared.model.Scenes.Shade
                com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.QuickSettings
                boolean r5 = r7.isTransitioning(r8, r4)
                if (r5 != 0) goto L85
                boolean r8 = r7.isTransitioning(r4, r8)
                if (r8 == 0) goto L64
                goto L85
            L64:
                com.android.compose.animation.scene.ObservableTransitionState$Transition r7 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r7
                com.android.compose.animation.scene.ContentKey r8 = r7.toContent
                com.android.compose.animation.scene.ContentKey r7 = r7.fromContent
                com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4)
                if (r7 == 0) goto L83
                com.android.compose.animation.scene.OverlayKey r7 = com.android.systemui.scene.shared.model.Overlays.Bouncer
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
                if (r7 != 0) goto L85
                com.android.compose.animation.scene.SceneKey r7 = com.android.systemui.scene.shared.model.Scenes.Gone
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
                if (r7 == 0) goto L83
                goto L85
            L83:
                r7 = r2
                goto L86
            L85:
                r7 = r3
            L86:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                r8 = 0
                r0.L$0 = r8
                r0.L$1 = r8
                r0.L$2 = r8
                r0.L$3 = r8
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L9e
                return r1
            L9e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            La1:
                kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
                r6.<init>()
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ NotificationScrollViewModel$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            case 1:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$special$$inlined$mapNotNull$1$2 notificationScrollViewModel$special$$inlined$mapNotNull$1$2 = new NotificationScrollViewModel$special$$inlined$mapNotNull$1$2();
                notificationScrollViewModel$special$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(notificationScrollViewModel$special$$inlined$mapNotNull$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
            default:
                FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = (FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$special$$inlined$map$2$2 notificationScrollViewModel$special$$inlined$map$2$2 = new NotificationScrollViewModel$special$$inlined$map$2$2();
                notificationScrollViewModel$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1.collect(notificationScrollViewModel$special$$inlined$map$2$2, continuation);
                return objCollect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect3 : unit;
        }
    }
}
