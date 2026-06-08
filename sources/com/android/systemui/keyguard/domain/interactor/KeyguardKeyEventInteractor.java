package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.systemui.back.domain.interactor.BackActionInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.media.controls.util.MediaSessionLegacyHelperWrapper;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardKeyEventInteractor {
    public final BackActionInteractor backActionInteractor;
    public final Context context;
    public final MediaSessionLegacyHelperWrapper mediaSessionLegacyHelperWrapper;
    public final PowerInteractor powerInteractor;
    public final ShadeController shadeController;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final StatusBarStateController statusBarStateController;

    public KeyguardKeyEventInteractor(Context context, StatusBarStateController statusBarStateController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, ShadeController shadeController, MediaSessionLegacyHelperWrapper mediaSessionLegacyHelperWrapper, BackActionInteractor backActionInteractor, DeviceEntryInteractor deviceEntryInteractor, PowerInteractor powerInteractor, KeyguardMediaKeyInteractor keyguardMediaKeyInteractor) {
        this.context = context;
        this.statusBarStateController = statusBarStateController;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.shadeController = shadeController;
        this.mediaSessionLegacyHelperWrapper = mediaSessionLegacyHelperWrapper;
        this.backActionInteractor = backActionInteractor;
        this.powerInteractor = powerInteractor;
    }
}
