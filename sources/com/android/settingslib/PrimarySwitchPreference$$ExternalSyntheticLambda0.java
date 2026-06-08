package com.android.settingslib;

import android.view.View;
import android.widget.CompoundButton;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.settingslib.core.instrumentation.SettingsJankMonitor;
import com.android.settingslib.core.instrumentation.SettingsJankMonitor$detectToggleJank$1;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PrimarySwitchPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PrimarySwitchPreference f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PrimarySwitchPreference primarySwitchPreference = this.f$0;
        CompoundButton compoundButton = primarySwitchPreference.mSwitch;
        if (compoundButton == null || compoundButton.isEnabled()) {
            boolean z = !primarySwitchPreference.mChecked;
            if (primarySwitchPreference.callChangeListener(Boolean.valueOf(z))) {
                String str = primarySwitchPreference.mKey;
                CompoundButton compoundButton2 = primarySwitchPreference.mSwitch;
                InteractionJankMonitor interactionJankMonitor = SettingsJankMonitor.jankMonitor;
                InteractionJankMonitor.Configuration.Builder builderWithView = InteractionJankMonitor.Configuration.Builder.withView(57, compoundButton2);
                if (str != null) {
                    builderWithView.setTag(str);
                }
                if (SettingsJankMonitor.jankMonitor.begin(builderWithView)) {
                    SettingsJankMonitor.scheduledExecutorService.schedule(SettingsJankMonitor$detectToggleJank$1.INSTANCE, 300L, TimeUnit.MILLISECONDS);
                }
                primarySwitchPreference.setChecked(z);
                primarySwitchPreference.persistBoolean(z);
            }
        }
    }
}
