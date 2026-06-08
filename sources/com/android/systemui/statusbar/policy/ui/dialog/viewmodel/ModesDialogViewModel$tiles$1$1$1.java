package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.qs.QSModesEvent;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDialogViewModel$tiles$1$1$1 implements Function0 {
    public /* synthetic */ ZenMode $mode;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ModesDialogViewModel this$0;

    public /* synthetic */ ModesDialogViewModel$tiles$1$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ModesDialogViewModel modesDialogViewModel = this.this$0;
                ModesDialogEventLogger modesDialogEventLogger = modesDialogViewModel.dialogEventLogger;
                ZenModeInteractor zenModeInteractor = modesDialogViewModel.zenModeInteractor;
                ZenMode zenMode = this.$mode;
                if (!zenMode.mRule.isEnabled()) {
                    ModesDialogViewModel.access$openSettings(modesDialogViewModel, zenMode);
                } else if (zenMode.isActive()) {
                    modesDialogEventLogger.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_OFF : QSModesEvent.QS_MODES_MODE_OFF, 0, zenMode.getOwnerPackage());
                    zenModeInteractor.deactivateMode(zenMode);
                } else if (zenMode.mRule.isManualInvocationAllowed()) {
                    if (zenModeInteractor.shouldAskForZenDuration(zenMode)) {
                        if (zenMode.isManualDnd()) {
                            modesDialogEventLogger.uiEventLogger.log(QSModesEvent.QS_MODES_DURATION_DIALOG);
                        }
                        modesDialogViewModel.dialogDelegate.makeDndDurationDialog().show();
                    } else {
                        modesDialogEventLogger.logModeOn(zenMode);
                        zenModeInteractor.activateMode(zenMode);
                    }
                }
                break;
            default:
                ModesDialogViewModel.access$openSettings(this.this$0, this.$mode);
                break;
        }
        return Unit.INSTANCE;
    }
}
