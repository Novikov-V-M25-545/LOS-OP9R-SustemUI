package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ InWindowLauncherUnlockAnimationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1(InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = inWindowLauncherUnlockAnimationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1 inWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1 = (InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        inWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r2.label
            if (r0 != 0) goto L46
            kotlin.ResultKt.throwOnFailure(r3)
            com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor r3 = r2.this$0
            com.android.systemui.keyguard.data.repository.InWindowLauncherUnlockAnimationRepository r3 = r3.repository
            kotlinx.coroutines.flow.StateFlowImpl r0 = r3.launcherActivityClass
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 0
            if (r0 == 0) goto L3d
            com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor r2 = r2.this$0
            com.android.systemui.shared.system.ActivityManagerWrapper r2 = r2.activityManager
            android.app.ActivityManager$RunningTaskInfo r2 = r2.getRunningTask()
            if (r2 == 0) goto L35
            android.content.ComponentName r2 = r2.topActivity
            if (r2 == 0) goto L35
            java.lang.String r2 = r2.getClassName()
            if (r2 == 0) goto L35
            boolean r2 = r2.equals(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L36
        L35:
            r2 = r1
        L36:
            if (r2 == 0) goto L3d
            boolean r2 = r2.booleanValue()
            goto L3e
        L3d:
            r2 = 0
        L3e:
            kotlinx.coroutines.flow.StateFlowImpl r3 = r3.isLauncherUnderneath
            com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(r2, r3, r1)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L46:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
