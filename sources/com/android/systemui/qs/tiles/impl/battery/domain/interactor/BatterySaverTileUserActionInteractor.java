package com.android.systemui.qs.tiles.impl.battery.domain.interactor;

import android.content.Intent;
import com.android.settingslib.fuelgauge.BatterySaverUtils;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.battery.domain.model.BatterySaverTileModel$Standard;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatterySaverTileUserActionInteractor implements QSTileUserActionInteractor {
    public BatteryController batteryController;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            BatterySaverTileModel$Standard batterySaverTileModel$Standard = (BatterySaverTileModel$Standard) qSTileInput.data;
            if (!batterySaverTileModel$Standard.isPluggedIn) {
                BatteryController batteryController = this.batteryController;
                boolean z = batterySaverTileModel$Standard.isPowerSaving;
                boolean z2 = !z;
                Expandable expandable = ((QSTileUserAction.Click) qSTileUserAction).expandable;
                BatteryControllerImpl batteryControllerImpl = (BatteryControllerImpl) batteryController;
                if (!z) {
                    batteryControllerImpl.mPowerSaverStartExpandable.set(new WeakReference(expandable));
                }
                BatterySaverUtils.setPowerSaveMode(batteryControllerImpl.mContext, z2, true, 4);
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.BATTERY_SAVER_SETTINGS"), 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
