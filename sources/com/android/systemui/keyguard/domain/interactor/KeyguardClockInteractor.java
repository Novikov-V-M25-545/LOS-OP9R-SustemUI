package com.android.systemui.keyguard.domain.interactor;

import com.android.keyguard.ClockEventController;
import com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardClockRepositoryImpl$special$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardClockInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 areAnyNotificationsPresent;
    public final ClockEventController clock$receiver;
    public final ClockEventController clockEventController;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 clockShouldBeCentered;
    public final ReadonlyStateFlow clockSize;
    public final ReadonlyStateFlow currentClock;
    public final KeyguardClockRepositoryImpl$special$$inlined$mapNotNull$1 currentClockId;
    public final ReadonlyStateFlow dynamicClockSize;
    public final Flow forcedClockSize;
    public final SafeFlow isAodPromotedNotificationPresent;
    public final KeyguardClockInteractor$special$$inlined$map$1 isOnAod;
    public final KeyguardClockRepositoryImpl keyguardClockRepository;
    public final ReadonlyStateFlow selectedClockSize;
    public final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;

    public KeyguardClockInteractor(ActiveNotificationsInteractor activeNotificationsInteractor, AODPromotedNotificationInteractor aODPromotedNotificationInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, KeyguardClockRepositoryImpl keyguardClockRepositoryImpl, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor) {
        this.keyguardClockRepository = keyguardClockRepositoryImpl;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        StateFlow stateFlow = keyguardTransitionInteractor.currentKeyguardState;
        KeyguardClockInteractor$special$$inlined$map$1 keyguardClockInteractor$special$$inlined$map$1 = new KeyguardClockInteractor$special$$inlined$map$1(0);
        keyguardClockInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        this.isOnAod = keyguardClockInteractor$special$$inlined$map$1;
        ReadonlyStateFlow readonlyStateFlow = keyguardClockRepositoryImpl.selectedClockSize;
        this.selectedClockSize = readonlyStateFlow;
        this.forcedClockSize = keyguardClockRepositoryImpl.forcedClockSize;
        this.currentClockId = keyguardClockRepositoryImpl.currentClockId;
        this.currentClock = keyguardClockRepositoryImpl.currentClock;
        ClockEventController clockEventController = keyguardClockRepositoryImpl.clockEventController;
        this.clockEventController = clockEventController;
        this.clock$receiver = clockEventController;
        SafeFlow safeFlow = aODPromotedNotificationInteractor.isPresent;
        this.isAodPromotedNotificationPresent = safeFlow;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(activeNotificationsInteractor.areAnyNotificationsPresent, safeFlow, new KeyguardClockInteractor$areAnyNotificationsPresent$1(3, null));
        this.areAnyNotificationsPresent = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.dynamicClockSize = keyguardClockRepositoryImpl.clockSize;
        this.clockSize = FlowKt.stateIn(LatestConflatedKt.flatMapLatestConflated(readonlyStateFlow, new KeyguardClockInteractor$clockSize$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, ClockSize.LARGE);
        ReadonlyStateFlow readonlyStateFlow2 = shadeModeInteractorImpl.isFullWidthShade;
        Flow flow = keyguardInteractor.dozeTransitionModel;
        StateFlow stateFlow2 = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        KeyguardClockInteractor$special$$inlined$map$1 keyguardClockInteractor$special$$inlined$map$12 = new KeyguardClockInteractor$special$$inlined$map$1(1);
        keyguardClockInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlow2;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {readonlyStateFlow2, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, safeFlow, flow, keyguardClockInteractor$special$$inlined$map$12, keyguardInteractor.isPulsing};
        KeyguardClockInteractor$special$$inlined$map$1 keyguardClockInteractor$special$$inlined$map$13 = new KeyguardClockInteractor$special$$inlined$map$1(2);
        keyguardClockInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.clockShouldBeCentered = FlowKt.filterNotNull(keyguardClockInteractor$special$$inlined$map$13);
    }
}
