package com.android.systemui.keyguard.ui.viewmodel;

import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPreviewConfig;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPreviewViewModel {
    public KeyguardPreviewInteractor interactor;

    public final ClockPreviewConfig buildPreviewConfig() {
        KeyguardPreviewInteractor keyguardPreviewInteractor = this.interactor;
        return new ClockPreviewConfig(keyguardPreviewInteractor.isFullWidthShade, false, SystemBarUtils.getStatusBarHeight(keyguardPreviewInteractor.repository.previewContext), keyguardPreviewInteractor.repository.previewContext.getResources().getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin), keyguardPreviewInteractor.repository.previewContext.getResources().getDimensionPixelSize(R.dimen.keyguard_clock_top_margin), keyguardPreviewInteractor.repository.previewContext.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal), null, null, 192, null);
    }
}
