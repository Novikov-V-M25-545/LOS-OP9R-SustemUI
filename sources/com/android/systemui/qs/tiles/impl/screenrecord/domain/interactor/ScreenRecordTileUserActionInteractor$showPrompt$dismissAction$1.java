package com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor;

import android.app.Dialog;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordTileUserActionInteractor$showPrompt$dismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Dialog $dialog;
    public /* synthetic */ Expandable $expandable;
    public /* synthetic */ boolean $shouldAnimateFromExpandable;
    public /* synthetic */ int $userId;
    public /* synthetic */ ScreenRecordTileUserActionInteractor this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor = this.this$0;
        if (this.$shouldAnimateFromExpandable) {
            Expandable expandable = this.$expandable;
            DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "screen_record", expandable) : null;
            if (controllerM != null) {
                screenRecordTileUserActionInteractor.dialogTransitionAnimator.show(this.$dialog, controllerM, true);
            } else {
                this.$dialog.show();
            }
        } else {
            this.$dialog.show();
        }
        screenRecordTileUserActionInteractor.mediaProjectionMetricsLogger.notifyPermissionRequestDisplayed(this.$userId);
        return false;
    }
}
