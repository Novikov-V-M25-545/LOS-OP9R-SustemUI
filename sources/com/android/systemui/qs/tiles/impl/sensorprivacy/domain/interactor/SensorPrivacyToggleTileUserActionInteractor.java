package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import android.content.Intent;
import android.safetycenter.SafetyCenterManager;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensorPrivacyToggleTileUserActionInteractor implements QSTileUserActionInteractor {
    public ActivityStarter activityStarter;
    public KeyguardInteractor keyguardInteractor;
    public Intent longClickIntent;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;
    public SafetyCenterManager safetyCenterManager;
    public int sensorId;
    public IndividualSensorPrivacyController sensorPrivacyController;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) {
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        IndividualSensorPrivacyController individualSensorPrivacyController = this.sensorPrivacyController;
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        boolean z = qSTileUserAction instanceof QSTileUserAction.Click;
        Unit unit = Unit.INSTANCE;
        if (!z) {
            if (!(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
                if (qSTileUserAction instanceof QSTileUserAction.ToggleClick) {
                    return unit;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (this.longClickIntent == null) {
                this.longClickIntent = new Intent(this.safetyCenterManager.isSafetyCenterEnabled() ? "android.settings.PRIVACY_CONTROLS" : "android.settings.PRIVACY_SETTINGS");
            }
            QSTileIntentUserInputHandlerImpl qSTileIntentUserInputHandlerImpl = this.qsTileIntentUserActionHandler;
            Expandable expandable = ((QSTileUserAction.LongClick) qSTileUserAction).expandable;
            Intent intent = this.longClickIntent;
            if (intent == null) {
                intent = null;
            }
            qSTileIntentUserInputHandlerImpl.activityStarter.postStartActivityDismissingKeyguard(intent, 0, null != null ? expandable.activityTransitionController(32, null, null, true) : null);
            return unit;
        }
        boolean z2 = ((SensorPrivacyToggleTileModel) qSTileInput.data).isBlocked;
        IndividualSensorPrivacyControllerImpl individualSensorPrivacyControllerImpl = (IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController;
        if (!individualSensorPrivacyControllerImpl.mSensorPrivacyManager.requiresAuthentication() || !((Boolean) keyguardInteractor.isKeyguardDismissible.getValue()).booleanValue() || !keyguardInteractor.repository.isKeyguardShowing()) {
            individualSensorPrivacyControllerImpl.setSensorBlocked(1, this.sensorId, !z2);
            return unit;
        }
        ActivityStarter activityStarter = this.activityStarter;
        SensorPrivacyToggleTileUserActionInteractor$handleInput$2$1 sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1 = new SensorPrivacyToggleTileUserActionInteractor$handleInput$2$1();
        sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1.this$0 = this;
        sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1.$blocked = z2;
        VarHandle.storeStoreFence();
        activityStarter.postQSRunnableDismissingKeyguard(sensorPrivacyToggleTileUserActionInteractor$handleInput$2$1);
        return unit;
    }
}
