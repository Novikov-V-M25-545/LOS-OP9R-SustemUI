package com.android.wm.shell.compatui;

import android.os.SystemClock;
import android.view.View;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserAspectRatioSettingsLayout$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ UserAspectRatioSettingsLayout f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.f$0.mWindowManager;
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = userAspectRatioSettingsWindowManager.mLayout;
        if (userAspectRatioSettingsLayout == null) {
            return true;
        }
        userAspectRatioSettingsLayout.setViewVisibility(R.id.user_aspect_ratio_settings_hint, true);
        long jIntValue = ((Integer) userAspectRatioSettingsWindowManager.mDisappearTimeSupplier.apply(4)).intValue();
        userAspectRatioSettingsWindowManager.mNextButtonHideTimeMs = SystemClock.uptimeMillis() + jIntValue;
        ShellExecutor shellExecutor = userAspectRatioSettingsWindowManager.mShellExecutor;
        UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0 = new UserAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0(1);
        userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0.f$0 = userAspectRatioSettingsWindowManager;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).executeDelayed(userAspectRatioSettingsWindowManager$$ExternalSyntheticLambda0, jIntValue);
        return true;
    }
}
