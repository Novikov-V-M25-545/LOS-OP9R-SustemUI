package com.android.systemui.keyguard.domain.interactor;

import android.app.AlarmManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardWakeDirectlyToGoneInteractor {
    public final KeyguardWakeDirectlyToGoneInteractor$broadcastReceiver$1 broadcastReceiver;
    public final Flow canWakeDirectlyToGone;
    public boolean isAwake;
    public final LockPatternUtils lockPatternUtils;
    public final PowerInteractor powerInteractor;
    public final KeyguardRepositoryImpl repository;
    public final SecureSettings secureSettings;
    public final SelectedUserInteractor selectedUserInteractor;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 shouldSuppressKeyguard;
    public final SystemSettingsImpl systemSettings;
    public int timeoutCounter;
    public final KeyguardTransitionInteractor transitionInteractor;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.content.BroadcastReceiver, com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$broadcastReceiver$1] */
    public KeyguardWakeDirectlyToGoneInteractor(CoroutineScope coroutineScope, Context context, KeyguardRepositoryImpl keyguardRepositoryImpl, SystemClock systemClock, AlarmManager alarmManager, KeyguardTransitionInteractor keyguardTransitionInteractor, PowerInteractor powerInteractor, SecureSettings secureSettings, LockPatternUtils lockPatternUtils, SystemSettingsImpl systemSettingsImpl, SelectedUserInteractor selectedUserInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, KeyguardInteractor keyguardInteractor) {
        this.repository = keyguardRepositoryImpl;
        this.transitionInteractor = keyguardTransitionInteractor;
        this.powerInteractor = powerInteractor;
        this.secureSettings = secureSettings;
        this.lockPatternUtils = lockPatternUtils;
        this.systemSettings = systemSettingsImpl;
        this.selectedUserInteractor = selectedUserInteractor;
        DistinctFlowImpl distinctFlowImpl = powerInteractor.isAwake;
        SharedFlowImpl sharedFlowImpl = keyguardServiceShowLockscreenInteractor.showNowEvents;
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1 keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1();
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = sharedFlowImpl;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(distinctFlowImpl, keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1);
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1 keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1(0);
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1, new KeyguardWakeDirectlyToGoneInteractor$shouldSuppressKeyguard$3(2, null));
        this.shouldSuppressKeyguard = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        Flow[] flowArr = {keyguardRepositoryImpl.isKeyguardEnabled, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, keyguardRepositoryImpl.biometricUnlockState, keyguardRepositoryImpl.canIgnoreAuthAndReturnToGone, keyguardTransitionInteractor.currentKeyguardState, keyguardTransitionInteractor.startedKeyguardTransitionStep};
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1 keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$12 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1(1);
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowArr;
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$12.$keyguardEnabledInteractor$inlined = keyguardInteractor;
        VarHandle.storeStoreFence();
        this.canWakeDirectlyToGone = FlowKt.distinctUntilChanged(keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$12);
        ?? r7 = new BroadcastReceiver() { // from class: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD".equals(intent.getAction())) {
                    int intExtra = intent.getIntExtra("count", 0);
                    KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor = this.this$0;
                    synchronized (this) {
                        if (keyguardWakeDirectlyToGoneInteractor.timeoutCounter == intExtra) {
                            StateFlowImpl stateFlowImpl = keyguardWakeDirectlyToGoneInteractor.repository._canIgnoreAuthAndReturnToGone;
                            Boolean bool = Boolean.FALSE;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, bool);
                        }
                    }
                }
            }
        };
        this.broadcastReceiver = r7;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new KeyguardWakeDirectlyToGoneInteractor$setOrCancelAlarmFromWakefulness$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1(this, null), 7);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD");
        intentFilter.setPriority(1000);
        context.registerReceiver(r7, intentFilter, "com.android.systemui.permission.SELF", null, 2);
    }
}
