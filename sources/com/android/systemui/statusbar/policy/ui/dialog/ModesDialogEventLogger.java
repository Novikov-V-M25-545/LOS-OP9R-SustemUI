package com.android.systemui.statusbar.policy.ui.dialog;

import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.qs.QSModesEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDialogEventLogger {
    public UiEventLogger uiEventLogger;

    public final void logModeOn(ZenMode zenMode) {
        this.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_ON : QSModesEvent.QS_MODES_MODE_ON, 0, zenMode.getOwnerPackage());
    }
}
