package com.android.systemui.keyguard.ui.viewmodel;

import android.app.AlertDialog;
import android.content.Intent;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.keyguard.logging.KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordanceViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardQuickAffordancesCombinedViewModel$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ KeyguardQuickAffordancesCombinedViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardQuickAffordanceConfig keyguardQuickAffordanceConfig;
        Object next;
        KeyguardQuickAffordanceViewModel.OnClickedParameters onClickedParameters = (KeyguardQuickAffordanceViewModel.OnClickedParameters) obj;
        KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor = this.f$0.quickAffordanceInteractor;
        String str = onClickedParameters.configKey;
        Expandable$Companion$fromView$1 expandable$Companion$fromView$1 = onClickedParameters.expandable;
        String str2 = onClickedParameters.slotId;
        MSDLPlayer mSDLPlayer = keyguardQuickAffordanceInteractor.msdlPlayer;
        List listSplit$default = StringsKt.split$default(str, new String[]{"::"}, 6);
        Pair pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        List list = (List) ((Map) ((KeyguardQuickAffordanceRepository) keyguardQuickAffordanceInteractor.repository.get()).selections.$$delegate_0.getValue()).get(str3);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((KeyguardQuickAffordanceConfig) next).getKey(), str4)) {
                    break;
                }
            }
            keyguardQuickAffordanceConfig = (KeyguardQuickAffordanceConfig) next;
        } else {
            keyguardQuickAffordanceConfig = null;
        }
        if (keyguardQuickAffordanceConfig == null) {
            Log.e("KeyguardQuickAffordanceInteractor", "Affordance config with key of \"" + str + "\" not found!");
        } else {
            LogBuffer logBuffer = keyguardQuickAffordanceInteractor.logger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardQuickAffordancesLogger", LogLevel.DEBUG, new KeyguardQuickAffordancesLogger$$ExternalSyntheticLambda0(3), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str4;
            logMessageImpl.str2 = str3;
            logBuffer.commit(logMessageObtain);
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(612);
            builderNewBuilder.writeString(str2);
            builderNewBuilder.writeString(str);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
            KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggeredResultOnTriggered = keyguardQuickAffordanceConfig.onTriggered(expandable$Companion$fromView$1);
            if (onTriggeredResultOnTriggered instanceof KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity) {
                KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity startActivity = (KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity) onTriggeredResultOnTriggered;
                Intent intent = startActivity.intent;
                boolean z = startActivity.canShowWhileLocked;
                ActivityStarter activityStarter = keyguardQuickAffordanceInteractor.activityStarter;
                if (keyguardQuickAffordanceInteractor.lockPatternUtils.getStrongAuthForUser(((UserTrackerImpl) keyguardQuickAffordanceInteractor.userTracker).getUserHandle().getIdentifier()) != 1 && (z || keyguardQuickAffordanceInteractor.keyguardStateController.isUnlocked())) {
                    activityStarter.startActivity(intent, true, expandable$Companion$fromView$1.activityTransitionController(null, null, null, true), true);
                } else {
                    activityStarter.postStartActivityDismissingKeyguard(intent, 0, expandable$Companion$fromView$1.activityTransitionController(null, null, null, true));
                }
                MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
            } else if (onTriggeredResultOnTriggered instanceof KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled) {
                if (((KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled) onTriggeredResultOnTriggered).actionLaunched) {
                    MSDLToken mSDLToken2 = MSDLToken.LONG_PRESS;
                    MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
                    mSDLPlayer.playToken(mSDLToken2, null);
                }
            } else {
                if (!(onTriggeredResultOnTriggered instanceof KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog)) {
                    throw new NoWhenBranchMatchedException();
                }
                MSDLToken mSDLToken3 = MSDLToken.LONG_PRESS;
                MSDLPlayer.Companion companion3 = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken3, null);
                KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog showDialog = (KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog) onTriggeredResultOnTriggered;
                AlertDialog alertDialog = showDialog.dialog;
                DialogTransitionAnimator.Controller controllerDialogTransitionController = showDialog.expandable.dialogTransitionController(null);
                if (controllerDialogTransitionController != null) {
                    SystemUIDialog.applyFlags(alertDialog, true);
                    SystemUIDialog.setShowForAllUsers(alertDialog);
                    SystemUIDialog.registerDismissListener(alertDialog, null);
                    SystemUIDialog.setDialogSize(alertDialog);
                    DialogTransitionAnimator dialogTransitionAnimator = keyguardQuickAffordanceInteractor.launchAnimator;
                    TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
                    dialogTransitionAnimator.show(alertDialog, controllerDialogTransitionController, false);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
