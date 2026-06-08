package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.shared.model.WakefulnessModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zIsAwake;
        switch (this.$r8$classId) {
            case 0:
                zIsAwake = ((WakefulnessModel) obj).isAwake();
                break;
            case 1:
                KeyguardState.Companion.getClass();
                zIsAwake = KeyguardState.Companion.deviceIsAsleepInState((KeyguardState) obj);
                break;
            default:
                KeyguardState.Companion.getClass();
                zIsAwake = KeyguardState.Companion.deviceIsAwakeInState((KeyguardState) obj);
                break;
        }
        return Boolean.valueOf(zIsAwake);
    }
}
