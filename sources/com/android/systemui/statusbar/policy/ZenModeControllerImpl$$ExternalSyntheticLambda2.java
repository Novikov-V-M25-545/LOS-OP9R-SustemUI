package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.ZenModeController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ZenModeControllerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ZenModeController.Callback callback = (ZenModeController.Callback) obj;
        switch (this.$r8$classId) {
            case 0:
                callback.getClass();
                break;
            case 1:
                callback.onNextAlarmChanged();
                break;
            default:
                callback.onZenChanged();
                break;
        }
    }
}
