package com.android.systemui.qs.tiles.impl.reducebrightness.domain.interactor;

import android.content.Intent;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager;
import com.android.systemui.qs.ReduceBrightColorsController;
import com.android.systemui.qs.ReduceBrightColorsControllerImpl;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.reducebrightness.domain.model.ReduceBrightColorsTileModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReduceBrightColorsTileUserActionInteractor implements QSTileUserActionInteractor {
    public ExtraDimDialogManager extraDimDialogManager;
    public boolean isInUpgradeMode;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;
    public ReduceBrightColorsController reduceBrightColorsController;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        ExtraDimDialogManager extraDimDialogManager = this.extraDimDialogManager;
        boolean z = this.isInUpgradeMode;
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            if (z) {
                extraDimDialogManager.dismissKeyguardIfNeededAndShowDialog(((QSTileUserAction.Click) qSTileUserAction).expandable);
            } else {
                ((ReduceBrightColorsControllerImpl) this.reduceBrightColorsController).mManager.setReduceBrightColorsActivated(!((ReduceBrightColorsTileModel) qSTileInput.data).isEnabled);
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            if (z) {
                extraDimDialogManager.dismissKeyguardIfNeededAndShowDialog(((QSTileUserAction.LongClick) qSTileUserAction).expandable);
            } else {
                this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.REDUCE_BRIGHT_COLORS_SETTINGS"), 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
            }
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
