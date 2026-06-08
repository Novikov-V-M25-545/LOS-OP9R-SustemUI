package com.android.systemui.notifications.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.UserActionResult;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ UserActionResult.HideOverlay $hideNotificationsShade$inlined;
    public /* synthetic */ UserActionResult.ShowOverlay $openQuickSettingsShade$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* JADX INFO: renamed from: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1, reason: invalid class name */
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
            return NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.android.compose.animation.scene.UserActionResult$ShowOverlay r0 = r6.$openQuickSettingsShade$inlined
            com.android.compose.animation.scene.UserActionResult$HideOverlay r1 = r6.$hideNotificationsShade$inlined
            boolean r2 = r8 instanceof com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.AnonymousClass1
            if (r2 == 0) goto L17
            r2 = r8
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1 r2 = (com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.AnonymousClass1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1 r2 = new com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1
            r2.<init>(r8)
        L1c:
            java.lang.Object r8 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L3b
            if (r4 != r5) goto L33
            java.lang.Object r6 = r2.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r2.L$1
            com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1 r6 = (com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L83
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            kotlin.collections.builders.MapBuilder r8 = new kotlin.collections.builders.MapBuilder
            r8.<init>()
            com.android.compose.animation.scene.Swipe r4 = com.android.compose.animation.scene.Swipe.Up
            r8.put(r4, r1)
            com.android.compose.animation.scene.Back r4 = com.android.compose.animation.scene.Back.INSTANCE
            r8.put(r4, r1)
            r1 = 3
            r4 = 0
            if (r7 != 0) goto L62
            com.android.systemui.scene.ui.viewmodel.SceneContainerArea$EndHalf r7 = com.android.systemui.scene.ui.viewmodel.SceneContainerArea.EndHalf.INSTANCE
            com.android.compose.animation.scene.Swipe r7 = com.android.compose.animation.scene.Swipe.Companion.m839DownloWS4t8$default(r4, r7, r1)
            r8.put(r7, r0)
        L62:
            com.android.systemui.scene.ui.viewmodel.SceneContainerArea$TopEdgeEndHalf r7 = com.android.systemui.scene.ui.viewmodel.SceneContainerArea.TopEdgeEndHalf.INSTANCE
            com.android.compose.animation.scene.Swipe r7 = com.android.compose.animation.scene.Swipe.Companion.m839DownloWS4t8$default(r4, r7, r1)
            r8.put(r7, r0)
            kotlin.collections.builders.MapBuilder r7 = r8.build()
            r8 = 0
            r2.L$0 = r8
            r2.L$1 = r8
            r2.L$2 = r8
            r2.L$3 = r8
            r2.I$0 = r4
            r2.label = r5
            java.lang.Object r6 = r6.emit(r7, r2)
            if (r6 != r3) goto L83
            return r3
        L83:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
