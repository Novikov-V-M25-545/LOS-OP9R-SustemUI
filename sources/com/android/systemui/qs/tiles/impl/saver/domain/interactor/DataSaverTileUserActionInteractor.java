package com.android.systemui.qs.tiles.impl.saver.domain.interactor;

import android.content.Intent;
import android.content.SharedPreferences;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.saver.domain.model.DataSaverTileModel;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverTileUserActionInteractor implements QSTileUserActionInteractor {
    public CoroutineContext backgroundContext;
    public ShadeDialogContextInteractorImpl contextInteractor;
    public CoroutineContext coroutineContext;
    public DataSaverControllerImpl dataSaverController;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;
    public SharedPreferences sharedPreferences;
    public SystemUIDialog.Factory systemUIDialogFactory;

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if (qSTileUserAction instanceof QSTileUserAction.Click) {
            boolean z = ((DataSaverTileModel) qSTileInput.data).isEnabled;
            if (z || this.sharedPreferences.getBoolean("data_saver_dialog_shown", false)) {
                Object objWithContext = BuildersKt.withContext(this.backgroundContext, new DataSaverTileUserActionInteractor$handleInput$2$1(this, z, null), continuation);
                if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objWithContext;
                }
            } else {
                Object objWithContext2 = BuildersKt.withContext(this.coroutineContext, new DataSaverTileUserActionInteractor$handleInput$2$2(this, qSTileInput, null), continuation);
                if (objWithContext2 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objWithContext2;
                }
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.DATA_SAVER_SETTINGS"), 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
        } else if (!(qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
