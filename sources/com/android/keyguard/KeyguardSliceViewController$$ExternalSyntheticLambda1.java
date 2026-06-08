package com.android.keyguard;

import com.android.systemui.power.shared.model.ScreenPowerState;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliceViewController$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardSliceViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        KeyguardSliceViewController keyguardSliceViewController = this.f$0;
        switch (i) {
            case 0:
                keyguardSliceViewController.refresh();
                break;
            default:
                ScreenPowerState screenPowerState = (ScreenPowerState) obj;
                keyguardSliceViewController.getClass();
                if (screenPowerState == ScreenPowerState.SCREEN_TURNING_ON) {
                    keyguardSliceViewController.refresh();
                }
                break;
        }
    }
}
