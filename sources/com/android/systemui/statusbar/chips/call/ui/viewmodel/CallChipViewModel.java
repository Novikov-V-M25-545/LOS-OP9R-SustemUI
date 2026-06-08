package com.android.systemui.statusbar.chips.call.ui.viewmodel;

import android.R;
import android.content.Context;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.chips.call.domain.interactor.CallChipInteractor;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CallChipViewModel {
    public static final Icon.Resource phoneIcon = new Icon.Resource(R.drawable.ic_qs_bluetooth, new ContentDescription.Resource(com.android.wm.shell.R.string.ongoing_call_content_description));
    public final ActivityStarter activityStarter;
    public final ReadonlyStateFlow chip;
    public final ReadonlyStateFlow chipLegacy;
    public final ReadonlyStateFlow chipWithReturnAnimation;
    public final Context context;
    public final OngoingCallModel latestState;
    public final CallChipViewModel$TransitionState$NoTransition latestTransitionState;
    public final Logger logger;
    public final StatusBarNotificationChipsInteractor notifChipsInteractor;
    public final CoroutineScope scope;
    public final StateFlowImpl transitionState;

    public CallChipViewModel(Context context, CoroutineScope coroutineScope, CallChipInteractor callChipInteractor, StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, SystemClock systemClock, ActivityStarter activityStarter, LogBuffer logBuffer, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        this.context = context;
        this.scope = coroutineScope;
        this.notifChipsInteractor = statusBarNotificationChipsInteractor;
        this.activityStarter = activityStarter;
        this.logger = new Logger(logBuffer, StringsKt.padEnd$default(20, "CallChipVM"));
        new ActivityTransitionAnimator.TransitionCookie().cookie = String.valueOf(CallChipViewModel.class);
        VarHandle.storeStoreFence();
        CallChipViewModel$TransitionState$NoTransition callChipViewModel$TransitionState$NoTransition = CallChipViewModel$TransitionState$NoTransition.INSTANCE;
        this.transitionState = StateFlowKt.MutableStateFlow(callChipViewModel$TransitionState$NoTransition);
        this.latestState = OngoingCallModel.NoCall.INSTANCE;
        this.latestTransitionState = callChipViewModel$TransitionState$NoTransition;
        this.chipWithReturnAnimation = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(new OngoingActivityChipModel.Inactive(3)));
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowCombine(callChipInteractor.ongoingCallState, headsUpNotificationInteractor.statusBarHeadsUpState, new CallChipViewModel$chipLegacy$1(this, systemClock, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new OngoingActivityChipModel.Inactive(3));
        this.chipLegacy = readonlyStateFlowStateIn;
        this.chip = readonlyStateFlowStateIn;
    }
}
