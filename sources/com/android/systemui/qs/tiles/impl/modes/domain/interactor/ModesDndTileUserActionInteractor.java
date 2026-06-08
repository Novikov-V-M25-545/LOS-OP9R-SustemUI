package com.android.systemui.qs.tiles.impl.modes.domain.interactor;

import android.content.Intent;
import android.util.Log;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.animation.Expandable;
import com.android.systemui.qs.QSModesEvent;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDndTileUserActionInteractor implements QSTileUserActionInteractor {
    public final ModesDialogDelegate dialogDelegate;
    public final ModesDialogEventLogger dialogEventLogger;
    public final CoroutineContext mainContext;
    public final QSTileIntentUserInputHandlerImpl qsTileIntentUserInputHandler;
    public final QSSettingsPackageRepository settingsPackageRepository;
    public final ZenModeInteractor zenModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileUserActionInteractor$handleClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDndTileUserActionInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ModesDndTileUserActionInteractor.this.dialogDelegate.makeDndDurationDialog().show();
            return Unit.INSTANCE;
        }
    }

    public ModesDndTileUserActionInteractor(CoroutineContext coroutineContext, QSTileIntentUserInputHandlerImpl qSTileIntentUserInputHandlerImpl, ModesDialogDelegate modesDialogDelegate, ZenModeInteractor zenModeInteractor, ModesDialogEventLogger modesDialogEventLogger, QSSettingsPackageRepository qSSettingsPackageRepository) {
        this.mainContext = coroutineContext;
        this.qsTileIntentUserInputHandler = qSTileIntentUserInputHandlerImpl;
        this.dialogDelegate = modesDialogDelegate;
        this.zenModeInteractor = zenModeInteractor;
        this.dialogEventLogger = modesDialogEventLogger;
        this.settingsPackageRepository = qSSettingsPackageRepository;
    }

    public final Intent getSettingsIntent() {
        ZenMode zenMode = (ZenMode) this.zenModeInteractor.dndMode.$$delegate_0.getValue();
        if (zenMode != null) {
            return new Intent("android.settings.AUTOMATIC_ZEN_RULE_SETTINGS").putExtra("android.provider.extra.AUTOMATIC_ZEN_RULE_ID", zenMode.mId).setPackage(this.settingsPackageRepository.getSettingsPackageName());
        }
        Log.wtf("ModesDndTileUserActionInteractor", "No DND!?");
        return null;
    }

    public final Object handleClick(SuspendLambda suspendLambda) throws Throwable {
        ZenModeInteractor zenModeInteractor = this.zenModeInteractor;
        ZenMode zenMode = (ZenMode) zenModeInteractor.dndMode.$$delegate_0.getValue();
        Unit unit = Unit.INSTANCE;
        if (zenMode == null) {
            Log.wtf("ModesDndTileUserActionInteractor", "No DND!?");
            return unit;
        }
        boolean zIsActive = zenMode.isActive();
        ModesDialogEventLogger modesDialogEventLogger = this.dialogEventLogger;
        if (zIsActive) {
            modesDialogEventLogger.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_OFF : QSModesEvent.QS_MODES_MODE_OFF, 0, zenMode.getOwnerPackage());
            zenModeInteractor.deactivateMode(zenMode);
            return unit;
        }
        if (!zenModeInteractor.shouldAskForZenDuration(zenMode)) {
            modesDialogEventLogger.logModeOn(zenMode);
            zenModeInteractor.activateMode(zenMode);
            return unit;
        }
        if (zenMode.isManualDnd()) {
            modesDialogEventLogger.uiEventLogger.log(QSModesEvent.QS_MODES_DURATION_DIALOG);
        }
        Object objWithContext = BuildersKt.withContext(this.mainContext, new AnonymousClass2(null), suspendLambda);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : unit;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        if ((qSTileUserAction instanceof QSTileUserAction.Click) || (qSTileUserAction instanceof QSTileUserAction.ToggleClick)) {
            Object objHandleClick = handleClick((SuspendLambda) continuation);
            if (objHandleClick == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objHandleClick;
            }
        } else {
            if (!(qSTileUserAction instanceof QSTileUserAction.LongClick)) {
                throw new NoWhenBranchMatchedException();
            }
            Expandable expandable = ((QSTileUserAction.LongClick) qSTileUserAction).expandable;
            Intent settingsIntent = getSettingsIntent();
            if (settingsIntent != null) {
                this.qsTileIntentUserInputHandler.activityStarter.postStartActivityDismissingKeyguard(settingsIntent, 0, null != null ? expandable.activityTransitionController(32, null, null, true) : null);
            }
        }
        return Unit.INSTANCE;
    }
}
