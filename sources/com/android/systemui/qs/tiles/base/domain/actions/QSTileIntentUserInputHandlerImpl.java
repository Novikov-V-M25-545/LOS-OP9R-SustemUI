package com.android.systemui.qs.tiles.base.domain.actions;

import android.content.pm.PackageManager;
import android.os.UserHandle;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileIntentUserInputHandlerImpl {
    public final ActivityStarter activityStarter;
    public final PackageManager packageManager;
    public final UserHandle userHandle;

    public QSTileIntentUserInputHandlerImpl(ActivityStarter activityStarter, PackageManager packageManager, UserHandle userHandle) {
        this.activityStarter = activityStarter;
        this.packageManager = packageManager;
        this.userHandle = userHandle;
    }
}
