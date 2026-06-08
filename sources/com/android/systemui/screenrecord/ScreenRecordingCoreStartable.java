package com.android.systemui.screenrecord;

import android.content.Context;
import com.android.systemui.CoreStartable;
import com.android.systemui.screenrecord.domain.ScreenRecordingPreferenceUtil;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingCoreStartable implements CoreStartable {
    public final ScreenRecordingPreferenceUtil preferenceUtil;

    public ScreenRecordingCoreStartable(Context context) {
        this.preferenceUtil = new ScreenRecordingPreferenceUtil(context);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ScreenRecordingPreferenceUtil screenRecordingPreferenceUtil = this.preferenceUtil;
        if (screenRecordingPreferenceUtil.context.getSharedPreferences("com.android.systemui.screenrecord", 0).getBoolean("update_show_taps", false)) {
            screenRecordingPreferenceUtil.restoreShowTapsSetting();
        }
    }
}
