package com.android.systemui.qs.tiles.impl.inversion.domain.interactor;

import android.content.Intent;
import com.android.systemui.accessibility.data.repository.ColorInversionRepositoryImpl;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.inversion.domain.model.ColorInversionTileModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ColorInversionUserActionInteractor implements QSTileUserActionInteractor {
    public ColorInversionRepositoryImpl colorInversionRepository;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;
    public QSSettingsPackageRepository settingsPackageRepository;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            Object isEnabled = this.colorInversionRepository.setIsEnabled(!((ColorInversionTileModel) qSTileInput.data).isEnabled, qSTileInput.user, continuation);
            if (isEnabled == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return isEnabled;
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.COLOR_INVERSION_SETTINGS").setPackage(this.settingsPackageRepository.getSettingsPackageName()), 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
