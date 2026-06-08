package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordTile$$ExternalSyntheticLambda3 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ ScreenRecordTile f$0;
    public /* synthetic */ ScreenRecordTile$$ExternalSyntheticLambda2 f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        ScreenRecordTile screenRecordTile = this.f$0;
        this.f$1.run();
        screenRecordTile.mMediaProjectionMetricsLogger.notifyPermissionRequestDisplayed(((UserTrackerImpl) screenRecordTile.mUserContextProvider).getUserContext().getUserId());
        return false;
    }
}
