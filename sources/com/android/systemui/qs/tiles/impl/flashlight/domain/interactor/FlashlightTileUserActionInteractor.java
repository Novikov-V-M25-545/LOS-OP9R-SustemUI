package com.android.systemui.qs.tiles.impl.flashlight.domain.interactor;

import android.app.ActivityManager;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl;
import dagger.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlashlightTileUserActionInteractor implements QSTileUserActionInteractor {
    public final FlashlightControllerImpl flashlightController;

    public FlashlightTileUserActionInteractor(FlashlightControllerImpl flashlightControllerImpl, Lazy lazy, Lazy lazy2) {
        this.flashlightController = flashlightControllerImpl;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            if (!ActivityManager.isUserAMonkey()) {
                if (qSTileInput.data instanceof FlashlightModel.Available) {
                    this.flashlightController.setFlashlight(!((FlashlightModel.Available) r2).getEnabled());
                }
            }
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick) && !(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
