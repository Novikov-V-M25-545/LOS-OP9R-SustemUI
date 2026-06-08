package com.android.systemui.controls.settings;

import com.android.systemui.controls.ui.ControlsActivity$$ExternalSyntheticLambda0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTrackerImpl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ ControlsActivity$$ExternalSyntheticLambda0 $onComplete;
    public /* synthetic */ List $settings;
    public /* synthetic */ ControlsSettingsDialogManagerImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        List list = this.$settings;
        ControlsSettingsDialogManagerImpl controlsSettingsDialogManagerImpl = this.this$0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            controlsSettingsDialogManagerImpl.secureSettings.putIntForUser(1, (String) it.next(), ((UserTrackerImpl) controlsSettingsDialogManagerImpl.userTracker).getUserId());
        }
        this.$onComplete.invoke();
        return true;
    }
}
