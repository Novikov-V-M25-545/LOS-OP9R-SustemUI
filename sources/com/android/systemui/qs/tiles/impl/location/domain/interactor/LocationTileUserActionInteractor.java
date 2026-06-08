package com.android.systemui.qs.tiles.impl.location.domain.interactor;

import android.content.Intent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.location.domain.model.LocationTileModel;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.LocationController;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LocationTileUserActionInteractor implements QSTileUserActionInteractor {
    public ActivityStarter activityStarter;
    public CoroutineScope applicationScope;
    public CoroutineContext coroutineContext;
    public KeyguardStateController keyguardController;
    public LocationController locationController;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            boolean z = ((LocationTileModel) qSTileInput.data).isEnabled;
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardController;
            if (keyguardStateControllerImpl.mSecure && keyguardStateControllerImpl.mShowing) {
                ActivityStarter activityStarter = this.activityStarter;
                LocationTileUserActionInteractor$handleInput$2$1 locationTileUserActionInteractor$handleInput$2$1 = new LocationTileUserActionInteractor$handleInput$2$1();
                locationTileUserActionInteractor$handleInput$2$1.this$0 = this;
                locationTileUserActionInteractor$handleInput$2$1.$wasEnabled = z;
                VarHandle.storeStoreFence();
                activityStarter.postQSRunnableDismissingKeyguard(locationTileUserActionInteractor$handleInput$2$1);
            } else {
                Object objWithContext = BuildersKt.withContext(this.coroutineContext, new LocationTileUserActionInteractor$handleInput$2$2(this, z, null), continuation);
                if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objWithContext;
                }
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
