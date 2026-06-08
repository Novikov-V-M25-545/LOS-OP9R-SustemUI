package com.android.systemui.shade;

import android.content.Context;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QsBatteryModeController {
    public Context context;
    public float fadeInStartFraction;
    public float fadeOutCompleteFraction;
    public StatusBarContentInsetsProviderStore insetsProviderStore;

    public final void updateResources() {
        this.fadeInStartFraction = (this.context.getResources().getInteger(R.integer.fade_in_start_frame) - 1) / 100.0f;
        this.fadeOutCompleteFraction = (this.context.getResources().getInteger(R.integer.fade_out_complete_frame) + 1) / 100.0f;
    }
}
