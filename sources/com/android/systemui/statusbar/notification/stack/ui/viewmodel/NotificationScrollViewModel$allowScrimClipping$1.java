package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.shade.shared.model.ShadeMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotificationScrollViewModel$allowScrimClipping$1 extends SuspendLambda implements Function4 {
    /* synthetic */ float F$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        float fFloatValue = ((Number) obj2).floatValue();
        NotificationScrollViewModel$allowScrimClipping$1 notificationScrollViewModel$allowScrimClipping$1 = new NotificationScrollViewModel$allowScrimClipping$1(4, (Continuation) obj4);
        notificationScrollViewModel$allowScrimClipping$1.L$0 = (ShadeMode) obj;
        notificationScrollViewModel$allowScrimClipping$1.F$0 = fFloatValue;
        notificationScrollViewModel$allowScrimClipping$1.L$1 = (ObservableTransitionState) obj3;
        return notificationScrollViewModel$allowScrimClipping$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.L$0
            com.android.systemui.shade.shared.model.ShadeMode r0 = (com.android.systemui.shade.shared.model.ShadeMode) r0
            float r1 = r4.F$0
            java.lang.Object r2 = r4.L$1
            com.android.compose.animation.scene.ObservableTransitionState r2 = (com.android.compose.animation.scene.ObservableTransitionState) r2
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r4.label
            if (r4 != 0) goto L40
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r4 = r0 instanceof com.android.systemui.shade.shared.model.ShadeMode.Dual
            r5 = 0
            r3 = 1
            if (r4 == 0) goto L25
            com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
            com.android.compose.animation.scene.OverlayKey r0 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade
            boolean r4 = r2.isTransitioning(r4, r0)
            if (r4 != 0) goto L35
        L23:
            r5 = r3
            goto L35
        L25:
            boolean r4 = r0 instanceof com.android.systemui.shade.shared.model.ShadeMode.Split
            if (r4 == 0) goto L2a
            goto L23
        L2a:
            boolean r4 = r0 instanceof com.android.systemui.shade.shared.model.ShadeMode.Single
            if (r4 == 0) goto L3a
            r4 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 >= 0) goto L35
            goto L23
        L35:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r5)
            return r4
        L3a:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L40:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$allowScrimClipping$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
