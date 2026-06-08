package com.android.systemui.statusbar.policy;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputViewControllerImpl$onFocusChangeListener$1 implements View.OnFocusChangeListener {
    public /* synthetic */ RemoteInputViewControllerImpl this$0;

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler = this.this$0.remoteInputQuickSettingsDisabler;
        if (remoteInputQuickSettingsDisabler.remoteInputActive != z) {
            remoteInputQuickSettingsDisabler.remoteInputActive = z;
            remoteInputQuickSettingsDisabler.commandQueue.recomputeDisableFlags(remoteInputQuickSettingsDisabler.context.getDisplayId(), true);
        }
    }
}
