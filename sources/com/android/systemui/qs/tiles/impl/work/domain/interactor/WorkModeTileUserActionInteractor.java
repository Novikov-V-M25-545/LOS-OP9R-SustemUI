package com.android.systemui.qs.tiles.impl.work.domain.interactor;

import android.content.Intent;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.android.systemui.statusbar.phone.ManagedProfileControllerImpl;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkModeTileUserActionInteractor implements QSTileUserActionInteractor {
    public ManagedProfileController profileController;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        Object obj = qSTileInput.data;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            if (obj instanceof WorkModeTileModel.HasActiveProfile) {
                ((ManagedProfileControllerImpl) this.profileController).setWorkModeEnabled(!((WorkModeTileModel.HasActiveProfile) obj).isEnabled);
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            if (obj instanceof WorkModeTileModel.HasActiveProfile) {
                this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.MANAGED_PROFILE_SETTINGS"), 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
            }
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
