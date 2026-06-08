package com.android.systemui.controls.settings;

import com.android.systemui.controls.ui.ControlsActivity$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsSettingsDialogManagerImpl$maybeShowDialog$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ ControlsSettingsDialogManagerImpl$maybeShowDialog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ControlsSettingsDialogManagerImpl) this.this$0).dialog = null;
                break;
            default:
                ((ControlsActivity$$ExternalSyntheticLambda0) this.this$0).invoke();
                break;
        }
    }
}
