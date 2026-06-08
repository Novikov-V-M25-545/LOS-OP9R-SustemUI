package com.android.systemui.statusbar.chips.casttootherdevice.ui.viewmodel;

import android.view.View;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor.MediaRouterChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.ui.view.EndMediaProjectionDialogHelper;
import com.android.systemui.statusbar.chips.ui.model.ColorsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipViewModel$Companion$createDialogLaunchOnClickListener$1;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CastToOtherDeviceChipViewModel {
    public static final DialogCuj DIALOG_CUJ = new DialogCuj(111, "Cast to other device");
    public static final DialogCuj DIALOG_CUJ_AUDIO_ONLY = new DialogCuj(111, "Cast to other device audio only");
    public static final String TAG = StringsKt.padEnd$default(20, "CastToOtherVM");
    public final ReadonlyStateFlow chip;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final EndMediaProjectionDialogHelper endMediaProjectionDialogHelper;
    public final ChipTransitionHelper hideChipDuringDialogTransitionHelper;
    public final InstanceId instanceId;
    public final ReadonlyStateFlow internalChip;
    public final LogBuffer logger;
    public final MediaProjectionChipInteractor mediaProjectionChipInteractor;
    public final MediaRouterChipInteractor mediaRouterChipInteractor;
    public final ReadonlyStateFlow projectionChip;
    public final ReadonlyStateFlow routerChip;
    public final SystemClock systemClock;
    public final StatusBarChipsUiEventLogger uiEventLogger;

    public CastToOtherDeviceChipViewModel(CoroutineScope coroutineScope, MediaProjectionChipInteractor mediaProjectionChipInteractor, MediaRouterChipInteractor mediaRouterChipInteractor, SystemClock systemClock, DialogTransitionAnimator dialogTransitionAnimator, EndMediaProjectionDialogHelper endMediaProjectionDialogHelper, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.mediaProjectionChipInteractor = mediaProjectionChipInteractor;
        this.mediaRouterChipInteractor = mediaRouterChipInteractor;
        this.systemClock = systemClock;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.endMediaProjectionDialogHelper = endMediaProjectionDialogHelper;
        this.logger = logBuffer;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        this.instanceId = statusBarChipsUiEventLogger.instanceIdSequence.newInstanceId();
        ReadonlyStateFlow readonlyStateFlow = mediaProjectionChipInteractor.projection;
        CastToOtherDeviceChipViewModel$special$$inlined$map$1 castToOtherDeviceChipViewModel$special$$inlined$map$1 = new CastToOtherDeviceChipViewModel$special$$inlined$map$1(0);
        castToOtherDeviceChipViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        castToOtherDeviceChipViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(castToOtherDeviceChipViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Lazily, new OngoingActivityChipModel.Inactive(3));
        this.projectionChip = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlow2 = mediaRouterChipInteractor.mediaRouterCastingState;
        CastToOtherDeviceChipViewModel$special$$inlined$map$1 castToOtherDeviceChipViewModel$special$$inlined$map$12 = new CastToOtherDeviceChipViewModel$special$$inlined$map$1(1);
        castToOtherDeviceChipViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        castToOtherDeviceChipViewModel$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(castToOtherDeviceChipViewModel$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new OngoingActivityChipModel.Inactive(3));
        this.routerChip = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlowStateIn, readonlyStateFlowStateIn2, new CastToOtherDeviceChipViewModel$internalChip$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new OngoingActivityChipModel.Inactive(3));
        this.internalChip = readonlyStateFlowStateIn3;
        ChipTransitionHelper chipTransitionHelper = new ChipTransitionHelper(coroutineScope);
        this.hideChipDuringDialogTransitionHelper = chipTransitionHelper;
        this.chip = chipTransitionHelper.createChipFlow(readonlyStateFlowStateIn3);
    }

    public static final OngoingActivityChipModel.Active access$createIconOnlyCastChip(CastToOtherDeviceChipViewModel castToOtherDeviceChipViewModel, String str) {
        OngoingActivityChipModel.ChipIcon.SingleColorIcon singleColorIcon = new OngoingActivityChipModel.ChipIcon.SingleColorIcon(new Icon.Resource(R.drawable.ic_cast_connected, new ContentDescription.Resource(R.string.accessibility_casting)));
        DialogTransitionAnimator dialogTransitionAnimator = castToOtherDeviceChipViewModel.dialogTransitionAnimator;
        InstanceId instanceId = castToOtherDeviceChipViewModel.instanceId;
        StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = castToOtherDeviceChipViewModel.uiEventLogger;
        LogBuffer logBuffer = castToOtherDeviceChipViewModel.logger;
        OngoingActivityChipViewModel$Companion$createDialogLaunchOnClickListener$1 ongoingActivityChipViewModel$Companion$createDialogLaunchOnClickListener$1 = new OngoingActivityChipViewModel$Companion$createDialogLaunchOnClickListener$1();
        VarHandle.storeStoreFence();
        CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda0 castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0 = new CastToOtherDeviceChipViewModel$$ExternalSyntheticLambda0(1);
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0.f$0 = castToOtherDeviceChipViewModel;
        castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0 = new OngoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0();
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$0 = logBuffer;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$1 = TAG;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$2 = statusBarChipsUiEventLogger;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$3 = "CastToOtherDevice";
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$4 = instanceId;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$5 = DIALOG_CUJ_AUDIO_ONLY;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$6 = castToOtherDeviceChipViewModel$$ExternalSyntheticLambda0;
        ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0.f$7 = dialogTransitionAnimator;
        VarHandle.storeStoreFence();
        return new OngoingActivityChipModel.Active("CastToOtherDevice", (String) null, true, (OngoingActivityChipModel.ChipIcon) singleColorIcon, (OngoingActivityChipModel.Content) OngoingActivityChipModel.Content.IconOnly.INSTANCE, (ColorsModel) ColorsModel.Red.INSTANCE, (View.OnClickListener) ongoingActivityChipViewModel$Companion$createDialogLaunchOnClickListener$1, (OngoingActivityChipModel.ClickBehavior) new OngoingActivityChipModel.ClickBehavior.ExpandAction(ongoingActivityChipViewModel$Companion$$ExternalSyntheticLambda0), false, instanceId, 3842);
    }
}
