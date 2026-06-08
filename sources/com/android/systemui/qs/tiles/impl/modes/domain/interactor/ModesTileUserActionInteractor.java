package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesTileUserActionInteractor implements QSTileUserActionInteractor {
    public final ModesTileDataInteractor dataInteractor;
    public final ModesDialogDelegate dialogDelegate;
    public final ModesDialogEventLogger dialogEventLogger;
    public final Intent longClickIntent = new Intent("android.settings.ZEN_MODE_SETTINGS");
    public final CoroutineContext mainContext;
    public final QSTileIntentUserInputHandlerImpl qsTileIntentUserInputHandler;
    public final ZenModeInteractor zenModeInteractor;

    public ModesTileUserActionInteractor(CoroutineContext coroutineContext, QSTileIntentUserInputHandlerImpl qSTileIntentUserInputHandlerImpl, ModesDialogDelegate modesDialogDelegate, ZenModeInteractor zenModeInteractor, ModesTileDataInteractor modesTileDataInteractor, ModesDialogEventLogger modesDialogEventLogger) {
        this.mainContext = coroutineContext;
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandlerImpl;
        this.dialogDelegate = modesDialogDelegate;
        this.zenModeInteractor = zenModeInteractor;
        this.dataInteractor = modesTileDataInteractor;
        this.dialogEventLogger = modesDialogEventLogger;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        boolean z = qSTileUserAction instanceof QSTileUserAction.Click;
        Unit unit = Unit.INSTANCE;
        if (z) {
            Object objShowDialog = this.dialogDelegate.showDialog(((QSTileUserAction.Click) qSTileUserAction).expandable, (SuspendLambda) continuation);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objShowDialog != coroutineSingletons) {
                objShowDialog = unit;
            }
            if (objShowDialog == coroutineSingletons) {
                return objShowDialog;
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.ToggleClick) {
            Object objHandleToggleClick = handleToggleClick((ModesTileModel) qSTileInput.data, (SuspendLambda) continuation);
            if (objHandleToggleClick == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objHandleToggleClick;
            }
        } else {
            if (!(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
                throw new NoWhenBranchMatchedException();
            }
            Expandable expandable = ((QSTileUserAction.LongClick) qSTileUserAction).expandable;
            this.qsTileIntentUserInputHandler.activityStarter.postStartActivityDismissingKeyguard(this.longClickIntent, 0, null != null ? expandable.activityTransitionController(32, null, null, true) : null);
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object handleToggleClick(com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel r6, kotlin.coroutines.jvm.internal.SuspendLambda r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesTileUserActionInteractor.handleToggleClick(com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel, kotlin.coroutines.jvm.internal.SuspendLambda):java.lang.Object");
    }
}
