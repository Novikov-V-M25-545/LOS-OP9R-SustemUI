package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import android.app.ActivityManager;
import android.content.Context;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.screenrecord.domain.interactor.ScreenRecordChipInteractor;
import com.android.systemui.statusbar.chips.screenrecord.ui.view.EndScreenRecordingDialogDelegate;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordChipViewModel {
    public static final DialogCuj DIALOG_CUJ = new DialogCuj(111, "Screen record");
    public static final String TAG = StringsKt.padEnd$default(20, "ScreenRecordVM");
    public final ReadonlyStateFlow chip;
    public final ChipTransitionHelper chipTransitionHelper;
    public final ReadonlyStateFlow chipWithConsistentTimer;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    public final InstanceId instanceId;
    public final ScreenRecordChipInteractor interactor;
    public final LogBuffer logger;
    public final ShareToAppChipViewModel shareToAppChipViewModel;
    public final ReadonlyStateFlow simpleChip;
    public final SystemClock systemClock;
    public final StatusBarChipsUiEventLogger uiEventLogger;

    public ScreenRecordChipViewModel(CoroutineScope coroutineScope, ScreenRecordChipInteractor screenRecordChipInteractor, ShareToAppChipViewModel shareToAppChipViewModel, SystemClock systemClock, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, DialogTransitionAnimator dialogTransitionAnimator, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.interactor = screenRecordChipInteractor;
        this.shareToAppChipViewModel = shareToAppChipViewModel;
        this.systemClock = systemClock;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.logger = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.instanceId = statusBarChipsUiEventLogger.instanceIdSequence.newInstanceId();
        ReadonlyStateFlow readonlyStateFlow = screenRecordChipInteractor.screenRecordState;
        ScreenRecordChipViewModel$special$$inlined$map$1 screenRecordChipViewModel$special$$inlined$map$1 = new ScreenRecordChipViewModel$special$$inlined$map$1();
        screenRecordChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        screenRecordChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        OngoingActivityChipModel.Inactive inactive = new OngoingActivityChipModel.Inactive(3);
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(screenRecordChipViewModel$special$$inlined$map$1, coroutineScope, startedLazily, inactive);
        this.simpleChip = readonlyStateFlowStateIn;
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(readonlyStateFlowStateIn, new OngoingActivityChipModel.Inactive(3));
        ScreenRecordChipViewModel$special$$inlined$map$2 screenRecordChipViewModel$special$$inlined$map$2 = new ScreenRecordChipViewModel$special$$inlined$map$2();
        screenRecordChipViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = safeFlowPairwise;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(screenRecordChipViewModel$special$$inlined$map$2, coroutineScope, startedLazily, new OngoingActivityChipModel.Inactive(3));
        this.chipWithConsistentTimer = readonlyStateFlowStateIn2;
        ChipTransitionHelper chipTransitionHelper = new ChipTransitionHelper(coroutineScope);
        this.chipTransitionHelper = chipTransitionHelper;
        this.chip = chipTransitionHelper.createChipFlow(readonlyStateFlowStateIn2);
    }

    public static final EndScreenRecordingDialogDelegate access$createDelegate(ScreenRecordChipViewModel screenRecordChipViewModel, Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
        EndMediaProjectionDialogHelper endMediaProjectionDialogHelper = screenRecordChipViewModel.endMediaProjectionDialogHelper;
        ScreenRecordChipViewModel$createDelegate$1 screenRecordChipViewModel$createDelegate$1 = new ScreenRecordChipViewModel$createDelegate$1(0, screenRecordChipViewModel, ScreenRecordChipViewModel.class, "stopRecordingFromDialog", "stopRecordingFromDialog()V", 0);
        EndScreenRecordingDialogDelegate endScreenRecordingDialogDelegate = new EndScreenRecordingDialogDelegate();
        endScreenRecordingDialogDelegate.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        endScreenRecordingDialogDelegate.context = context;
        endScreenRecordingDialogDelegate.stopAction = screenRecordChipViewModel$createDelegate$1;
        endScreenRecordingDialogDelegate.recordedTask = runningTaskInfo;
        VarHandle.storeStoreFence();
        return endScreenRecordingDialogDelegate;
    }
}
