package com.android.systemui.clock.domain.interactor;

import android.content.Context;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clock.data.repository.ClockRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Date;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockInteractor {
    public final ActivityStarter activityStarter;
    public final BroadcastDispatcher broadcastDispatcher;
    public final ReadonlyStateFlow currentTime;
    public final ChannelFlowTransformLatest longerDateFormat;
    public final String longerPattern;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 onTimezoneOrLocaleChanged;
    public final ClockRepository repository;
    public final ChannelFlowTransformLatest shorterDateFormat;
    public final String shorterPattern;
    public final ReadonlyStateFlow showSeconds;
    public final SystemClock systemClock;
    public final TunerService tunerService;

    public ClockInteractor(Context context, ClockRepository clockRepository, ActivityStarter activityStarter, BroadcastDispatcher broadcastDispatcher, SystemClock systemClock, CoroutineScope coroutineScope, TunerService tunerService) {
        this.repository = clockRepository;
        this.activityStarter = activityStarter;
        this.broadcastDispatcher = broadcastDispatcher;
        this.systemClock = systemClock;
        this.tunerService = tunerService;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(broadcastFlowForActions$default(this, new String[]{"android.intent.action.TIMEZONE_CHANGED", "android.intent.action.LOCALE_CHANGED"}), new ClockInteractor$special$$inlined$emitOnStart$1(2, null));
        this.onTimezoneOrLocaleChanged = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new ClockInteractor$showSeconds$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.showSeconds = readonlyStateFlowStateIn;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(readonlyStateFlowStateIn, new ClockInteractor$special$$inlined$flatMapLatest$1(this, null));
        ClockInteractor$special$$inlined$map$1 clockInteractor$special$$inlined$map$1 = new ClockInteractor$special$$inlined$map$1();
        clockInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        clockInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ((SystemClockImpl) systemClock).getClass();
        this.currentTime = FlowKt.stateIn(clockInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Eagerly, new Date(System.currentTimeMillis()));
        this.longerPattern = context.getString(R.string.abbrev_wday_month_day_no_year_alarm);
        this.shorterPattern = context.getString(R.string.abbrev_month_day_no_year);
        this.longerDateFormat = FlowKt.mapLatest(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, new ClockInteractor$longerDateFormat$1(this, null));
        this.shorterDateFormat = FlowKt.mapLatest(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, new ClockInteractor$shorterDateFormat$1(this, null));
    }

    public static Flow broadcastFlowForActions$default(ClockInteractor clockInteractor, String[] strArr) {
        UserHandle userHandle = UserHandle.SYSTEM;
        BroadcastDispatcher broadcastDispatcher = clockInteractor.broadcastDispatcher;
        IntentFilter intentFilter = new IntentFilter();
        for (String str : strArr) {
            intentFilter.addAction(str);
        }
        return BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, userHandle, 12);
    }
}
