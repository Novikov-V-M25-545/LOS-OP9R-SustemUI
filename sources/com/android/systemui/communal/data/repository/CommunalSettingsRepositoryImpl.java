package com.android.systemui.communal.data.repository;

import android.R;
import android.app.admin.DevicePolicyManager;
import android.content.res.Resources;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.data.model.SuppressionReason;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSettingsRepositoryImpl {
    public final StateFlowImpl _suppressionReasons;
    public final CoroutineDispatcher bgDispatcher;
    public final BroadcastDispatcher broadcastDispatcher;
    public final DevicePolicyManager devicePolicyManager;
    public final FeatureFlagsClassicDebug featureFlagsClassic;
    public final Lazy hubEnabledByUserDefault$delegate;
    public final Resources resources;
    public final UserAwareSecureSettingsRepository secureSettingsRepository;
    public final Lazy whenToStartHubByDefault$delegate;

    public CommunalSettingsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, Resources resources, FeatureFlagsClassicDebug featureFlagsClassicDebug, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, BroadcastDispatcher broadcastDispatcher, DevicePolicyManager devicePolicyManager) {
        CommunalBackgroundType communalBackgroundType = CommunalBackgroundType.ANIMATED;
        this.bgDispatcher = coroutineDispatcher;
        this.resources = resources;
        this.featureFlagsClassic = featureFlagsClassicDebug;
        this.secureSettingsRepository = userAwareSecureSettingsRepository;
        this.broadcastDispatcher = broadcastDispatcher;
        this.devicePolicyManager = devicePolicyManager;
        CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0 communalSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0(0);
        communalSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.whenToStartHubByDefault$delegate = LazyKt__LazyJVMKt.lazy(communalSettingsRepositoryImpl$$ExternalSyntheticLambda0);
        CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0 communalSettingsRepositoryImpl$$ExternalSyntheticLambda02 = new CommunalSettingsRepositoryImpl$$ExternalSyntheticLambda0(1);
        communalSettingsRepositoryImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.hubEnabledByUserDefault$delegate = LazyKt__LazyJVMKt.lazy(communalSettingsRepositoryImpl$$ExternalSyntheticLambda02);
        SuppressionReason.ReasonUnknown reasonUnknown = new SuppressionReason.ReasonUnknown();
        VarHandle.storeStoreFence();
        this._suppressionReasons = StateFlowKt.MutableStateFlow(Collections.singletonList(reasonUnknown));
    }

    public final boolean getV2FlagEnabled() {
        return this.resources.getBoolean(R.bool.config_hideNavBarForKeyboard);
    }
}
