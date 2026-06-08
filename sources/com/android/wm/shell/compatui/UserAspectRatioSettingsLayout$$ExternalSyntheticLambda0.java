package com.android.wm.shell.compatui;

import android.view.View;
import android.view.animation.Interpolator;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserAspectRatioSettingsLayout f$0;

    public /* synthetic */ UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        UserAspectRatioSettingsLayout userAspectRatioSettingsLayout = this.f$0;
        switch (i) {
            case 0:
                UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = userAspectRatioSettingsLayout.mWindowManager;
                userAspectRatioSettingsWindowManager.mOnButtonClicked.accept(userAspectRatioSettingsWindowManager.mTaskInfo, userAspectRatioSettingsWindowManager.mTaskListener, userAspectRatioSettingsWindowManager.mLayout);
                break;
            default:
                Interpolator interpolator = UserAspectRatioSettingsLayout.LINEAR_INTERPOLATOR;
                userAspectRatioSettingsLayout.setViewVisibility(R.id.user_aspect_ratio_settings_hint, false);
                break;
        }
    }
}
