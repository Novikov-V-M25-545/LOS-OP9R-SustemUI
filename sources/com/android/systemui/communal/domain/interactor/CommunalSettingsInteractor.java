package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl;
import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1;
import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1;
import com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.shared.model.WhenToStartHub;
import com.android.systemui.flags.Flags;
import com.android.systemui.process.domain.interactor.ProcessInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSettingsInteractor {
    public final Flow allowedForCurrentUserByDevicePolicy;
    public final ReadonlyStateFlow autoOpenEnabled;
    public final Executor bgExecutor;
    public final Flow communalBackground;
    public final ReadonlyStateFlow isCommunalEnabled;
    public final ReadonlyStateFlow manualOpenEnabled;
    public final ProcessInteractor processInteractor;
    public final CommunalSettingsRepositoryImpl repository;
    public final Flow settingEnabledForCurrentUser;
    public final UserTracker userTracker;
    public final Flow whenToStartHub;
    public final ReadonlyStateFlow workProfileUserDisallowedByDevicePolicy;

    public CommunalSettingsInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Executor executor, CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl, ProcessInteractor processInteractor, SelectedUserInteractor selectedUserInteractor, UserTracker userTracker) {
        Flow flowFlowOn;
        this.bgExecutor = executor;
        this.repository = communalSettingsRepositoryImpl;
        this.processInteractor = processInteractor;
        this.userTracker = userTracker;
        StateFlowImpl stateFlowImpl = communalSettingsRepositoryImpl._suppressionReasons;
        CoroutineDispatcher coroutineDispatcher2 = communalSettingsRepositoryImpl.bgDispatcher;
        UserAwareSecureSettingsRepository userAwareSecureSettingsRepository = communalSettingsRepositoryImpl.secureSettingsRepository;
        CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1 communalSettingsRepositoryImpl$isEnabled$$inlined$map$1 = new CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1();
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImpl;
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$1.$feature$inlined = 4;
        VarHandle.storeStoreFence();
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.isCommunalEnabled = FlowKt.stateIn(communalSettingsRepositoryImpl$isEnabled$$inlined$map$1, coroutineScope, startedEagerly, bool);
        StateFlowImpl stateFlowImpl2 = communalSettingsRepositoryImpl._suppressionReasons;
        CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1 communalSettingsRepositoryImpl$isEnabled$$inlined$map$12 = new CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1();
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowImpl2;
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$12.$feature$inlined = 2;
        VarHandle.storeStoreFence();
        this.manualOpenEnabled = FlowKt.stateIn(communalSettingsRepositoryImpl$isEnabled$$inlined$map$12, coroutineScope, startedEagerly, bool);
        CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1 communalSettingsRepositoryImpl$isEnabled$$inlined$map$13 = new CommunalSettingsRepositoryImpl$isEnabled$$inlined$map$1();
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$13.$this_unsafeTransform$inlined = stateFlowImpl2;
        int i = 1;
        communalSettingsRepositoryImpl$isEnabled$$inlined$map$13.$feature$inlined = 1;
        VarHandle.storeStoreFence();
        this.autoOpenEnabled = FlowKt.stateIn(communalSettingsRepositoryImpl$isEnabled$$inlined$map$13, coroutineScope, startedEagerly, bool);
        if (communalSettingsRepositoryImpl.getV2FlagEnabled()) {
            Flow flowIntSetting = userAwareSecureSettingsRepository.intSetting(((Number) communalSettingsRepositoryImpl.whenToStartHubByDefault$delegate.getValue()).intValue(), "when_to_start_glanceable_hub");
            CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1 communalSettingsRepositoryImpl$getBackground$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1(i);
            communalSettingsRepositoryImpl$getBackground$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting;
            communalSettingsRepositoryImpl$getBackground$$inlined$map$1.this$0 = communalSettingsRepositoryImpl;
            VarHandle.storeStoreFence();
            flowFlowOn = FlowKt.flowOn(communalSettingsRepositoryImpl$getBackground$$inlined$map$1, coroutineDispatcher2);
        } else {
            flowFlowOn = StateFlowKt.MutableStateFlow(WhenToStartHub.NEVER);
        }
        this.whenToStartHub = flowFlowOn;
        this.allowedForCurrentUserByDevicePolicy = LatestConflatedKt.flatMapLatestConflated(selectedUserInteractor.selectedUserInfo, new CommunalSettingsInteractor$allowedForCurrentUserByDevicePolicy$1(this, null));
        Flow flowIntSetting2 = userAwareSecureSettingsRepository.intSetting(((Number) communalSettingsRepositoryImpl.hubEnabledByUserDefault$delegate.getValue()).intValue(), "glanceable_hub_enabled");
        CommunalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1 communalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1 = new CommunalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1();
        communalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1.$this_unsafeTransform$inlined = flowIntSetting2;
        VarHandle.storeStoreFence();
        this.settingEnabledForCurrentUser = FlowKt.flowOn(communalSettingsRepositoryImpl$getSettingEnabledByUser$$inlined$map$1, coroutineDispatcher2);
        Flow flowIntSetting3 = userAwareSecureSettingsRepository.intSetting(CommunalBackgroundType.BLUR.getValue(), "glanceable_hub_background");
        CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1 communalSettingsRepositoryImpl$getBackground$$inlined$map$12 = new CommunalSettingsRepositoryImpl$getBackground$$inlined$map$1(0);
        communalSettingsRepositoryImpl$getBackground$$inlined$map$12.$this_unsafeTransform$inlined = flowIntSetting3;
        communalSettingsRepositoryImpl$getBackground$$inlined$map$12.this$0 = communalSettingsRepositoryImpl;
        VarHandle.storeStoreFence();
        this.communalBackground = FlowKt.flowOn(FlowKt.flowOn(communalSettingsRepositoryImpl$getBackground$$inlined$map$12, coroutineDispatcher2), coroutineDispatcher);
        this.workProfileUserDisallowedByDevicePolicy = FlowKt.stateIn(FlowKt.transformLatest(FlowConflatedKt.conflatedCallbackFlow(new CommunalSettingsInteractor$workProfileUserInfoCallbackFlow$1(this, null)), new CommunalSettingsInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }

    public final boolean isCommunalFlagEnabled() {
        CommunalSettingsRepositoryImpl communalSettingsRepositoryImpl = this.repository;
        return communalSettingsRepositoryImpl.getV2FlagEnabled() || communalSettingsRepositoryImpl.featureFlagsClassic.isEnabled(Flags.COMMUNAL_SERVICE_ENABLED);
    }
}
