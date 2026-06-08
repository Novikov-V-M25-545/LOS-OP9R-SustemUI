package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.service.notification.SystemZenRules;
import android.service.notification.ZenModeConfig;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.settingslib.notification.modes.ZenModeDescriptions;
import com.android.systemui.qs.QSModesEvent;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate;
import com.android.systemui.statusbar.policy.ui.dialog.ModesDialogEventLogger;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModesDialogViewModel {
    public final Context context;
    public final ModesDialogDelegate dialogDelegate;
    public final ModesDialogEventLogger dialogEventLogger;
    public final Flow tiles;
    public final FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 visibleModes;
    public final ZenModeDescriptions zenModeDescriptions;
    public final ZenModeInteractor zenModeInteractor;

    public ModesDialogViewModel(Context context, ZenModeInteractor zenModeInteractor, CoroutineDispatcher coroutineDispatcher, ModesDialogDelegate modesDialogDelegate, ModesDialogEventLogger modesDialogEventLogger) {
        this.context = context;
        this.zenModeInteractor = zenModeInteractor;
        this.dialogDelegate = modesDialogDelegate;
        this.dialogEventLogger = modesDialogEventLogger;
        this.zenModeDescriptions = new ZenModeDescriptions(context);
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold = FlowKt.runningFold(zenModeInteractor.modes, EmptyList.INSTANCE, new ModesDialogViewModel$visibleModes$1(3, null));
        this.visibleModes = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold;
        ModesDialogViewModel$special$$inlined$map$1 modesDialogViewModel$special$$inlined$map$1 = new ModesDialogViewModel$special$$inlined$map$1();
        modesDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1RunningFold;
        modesDialogViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.tiles = FlowKt.flowOn(modesDialogViewModel$special$$inlined$map$1, coroutineDispatcher);
    }

    public static final void access$openSettings(ModesDialogViewModel modesDialogViewModel, ZenMode zenMode) {
        modesDialogViewModel.dialogEventLogger.uiEventLogger.log(zenMode.isManualDnd() ? QSModesEvent.QS_MODES_DND_SETTINGS : QSModesEvent.QS_MODES_MODE_SETTINGS, 0, zenMode.getOwnerPackage());
        modesDialogViewModel.dialogDelegate.launchFromDialog(new Intent("android.settings.AUTOMATIC_ZEN_RULE_SETTINGS").putExtra("android.provider.extra.AUTOMATIC_ZEN_RULE_ID", zenMode.mId));
    }

    public final String getModeDescription(ZenMode zenMode, boolean z) {
        String string;
        ZenModeConfig.ScheduleInfo scheduleInfoTryParseScheduleConditionId;
        String daysOfWeekFull;
        if (!zenMode.mRule.isEnabled()) {
            return this.context.getResources().getString(R.string.zen_mode_set_up);
        }
        if (!zenMode.mRule.isManualInvocationAllowed() && !zenMode.isActive()) {
            return this.context.getResources().getString(R.string.zen_mode_no_manual_invocation);
        }
        ZenModeDescriptions zenModeDescriptions = this.zenModeDescriptions;
        if (!z) {
            return zenModeDescriptions.getTriggerDescription(zenMode);
        }
        if (!"android".equals(zenMode.mRule.getPackageName()) || zenMode.mRule.getType() != 1 || (scheduleInfoTryParseScheduleConditionId = ZenModeConfig.tryParseScheduleConditionId(zenMode.mRule.getConditionId())) == null || (daysOfWeekFull = SystemZenRules.getDaysOfWeekFull(zenModeDescriptions.mContext, scheduleInfoTryParseScheduleConditionId)) == null) {
            string = null;
        } else {
            StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(daysOfWeekFull, ", ");
            sbM.append(SystemZenRules.getTimeSummary(zenModeDescriptions.mContext, scheduleInfoTryParseScheduleConditionId));
            string = sbM.toString();
        }
        return string == null ? zenModeDescriptions.getTriggerDescription(zenMode) : string;
    }
}
