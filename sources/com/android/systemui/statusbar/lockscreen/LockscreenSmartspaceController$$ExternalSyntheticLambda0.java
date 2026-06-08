package com.android.systemui.statusbar.lockscreen;

import android.app.smartspace.SmartspaceSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockscreenSmartspaceController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenSmartspaceController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LockscreenSmartspaceController lockscreenSmartspaceController = this.f$0;
        switch (i) {
            case 0:
                SmartspaceSession smartspaceSession = lockscreenSmartspaceController.session;
                if (smartspaceSession != null) {
                    smartspaceSession.requestSmartspaceUpdate();
                }
                break;
            default:
                lockscreenSmartspaceController.updateTextColorFromRegionSampler();
                break;
        }
        return Unit.INSTANCE;
    }
}
