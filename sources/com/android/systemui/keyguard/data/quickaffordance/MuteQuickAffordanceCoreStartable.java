package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.RingerModeTrackerImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuteQuickAffordanceCoreStartable implements CoreStartable {
    public final CoroutineDispatcher backgroundDispatcher;
    public final CoroutineScope coroutineScope;
    public final KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository;
    public final MuteQuickAffordanceCoreStartable$observer$1 observer;
    public final RingerModeTrackerImpl ringerModeTracker;
    public final UserFileManager userFileManager;
    public final UserTracker userTracker;

    public MuteQuickAffordanceCoreStartable(UserTracker userTracker, RingerModeTrackerImpl ringerModeTrackerImpl, UserFileManager userFileManager, KeyguardQuickAffordanceRepository keyguardQuickAffordanceRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.userTracker = userTracker;
        this.ringerModeTracker = ringerModeTrackerImpl;
        this.userFileManager = userFileManager;
        this.keyguardQuickAffordanceRepository = keyguardQuickAffordanceRepository;
        this.coroutineScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        MuteQuickAffordanceCoreStartable$observer$1 muteQuickAffordanceCoreStartable$observer$1 = new MuteQuickAffordanceCoreStartable$observer$1();
        muteQuickAffordanceCoreStartable$observer$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        this.observer = muteQuickAffordanceCoreStartable$observer$1;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ReadonlyStateFlow readonlyStateFlow = this.keyguardQuickAffordanceRepository.selections;
        MuteQuickAffordanceCoreStartable$start$$inlined$map$1 muteQuickAffordanceCoreStartable$start$$inlined$map$1 = new MuteQuickAffordanceCoreStartable$start$$inlined$map$1();
        muteQuickAffordanceCoreStartable$start$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        muteQuickAffordanceCoreStartable$start$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(muteQuickAffordanceCoreStartable$start$$inlined$map$1, this.coroutineScope);
    }
}
