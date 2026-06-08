package com.android.systemui.controls.settings;

import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.settings.SecureSettings;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsSettingsRepositoryImpl implements ControlsSettingsRepository {
    public final ReadonlyStateFlow allowActionOnTrivialControlsInLockscreen;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow canShowControlsInLockscreen;
    public final CoroutineScope scope;
    public final SecureSettings secureSettings;
    public final UserRepositoryImpl userRepository;

    public ControlsSettingsRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserRepositoryImpl userRepositoryImpl, SecureSettings secureSettings) {
        this.scope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepositoryImpl;
        this.secureSettings = secureSettings;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(FlowKt.distinctUntilChanged(userRepositoryImpl.selectedUserInfo), new ControlsSettingsRepositoryImpl$makeFlowForSetting$$inlined$flatMapLatest$1(null, this, "lockscreen_show_controls"));
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.canShowControlsInLockscreen = FlowKt.stateIn(channelFlowTransformLatestTransformLatest, coroutineScope, startedEagerly, bool);
        this.allowActionOnTrivialControlsInLockscreen = FlowKt.stateIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(userRepositoryImpl.selectedUserInfo), new ControlsSettingsRepositoryImpl$makeFlowForSetting$$inlined$flatMapLatest$1(null, this, "lockscreen_allow_trivial_controls")), coroutineScope, startedEagerly, bool);
    }
}
