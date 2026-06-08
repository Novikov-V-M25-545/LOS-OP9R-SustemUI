package com.android.systemui.keyguard.data.repository;

import android.R;
import android.content.res.Resources;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBypassRepository extends FlowDumperImpl {
    public final SafeFlow bypassEnabledSetting;
    public final Lazy configFaceAuthSupportedPosture$delegate;
    public final SafeFlow isBypassAvailable;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DevicePosture.values().length];
            try {
                DevicePosture.Companion companion = DevicePosture.Companion;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public KeyguardBypassRepository(Resources resources, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, DevicePostureRepositoryImpl devicePostureRepositoryImpl, DumpManager dumpManager, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, CoroutineDispatcher coroutineDispatcher) {
        Flow flowDistinctUntilChanged;
        super(dumpManager);
        KeyguardBypassRepository$$ExternalSyntheticLambda0 keyguardBypassRepository$$ExternalSyntheticLambda0 = new KeyguardBypassRepository$$ExternalSyntheticLambda0(0);
        keyguardBypassRepository$$ExternalSyntheticLambda0.f$0 = resources;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(keyguardBypassRepository$$ExternalSyntheticLambda0);
        KeyguardBypassRepository$$ExternalSyntheticLambda0 keyguardBypassRepository$$ExternalSyntheticLambda02 = new KeyguardBypassRepository$$ExternalSyntheticLambda0(1);
        keyguardBypassRepository$$ExternalSyntheticLambda02.f$0 = resources;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(keyguardBypassRepository$$ExternalSyntheticLambda02);
        this.configFaceAuthSupportedPosture$delegate = lazy2;
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.flowOn(userAwareSecureSettingsRepository.boolSetting("face_unlock_dismisses_keyguard", resources.getBoolean(R.bool.config_force_phone_globals_creation)), coroutineDispatcher), "bypassEnabledSetting");
        this.bypassEnabledSetting = (SafeFlow) flowDumpWhileCollecting;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        if (iIntValue == 1) {
            flowDumpWhileCollecting = FlowKt.flowOf(Boolean.TRUE);
        } else if (iIntValue == 2) {
            flowDumpWhileCollecting = FlowKt.flowOf(Boolean.FALSE);
        }
        if (WhenMappings.$EnumSwitchMapping$0[((DevicePosture) lazy2.getValue()).ordinal()] == 1) {
            flowDistinctUntilChanged = FlowKt.flowOf(Boolean.TRUE);
        } else {
            Flow currentDevicePosture = devicePostureRepositoryImpl.getCurrentDevicePosture();
            KeyguardBypassRepository$special$$inlined$map$1 keyguardBypassRepository$special$$inlined$map$1 = new KeyguardBypassRepository$special$$inlined$map$1();
            keyguardBypassRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = currentDevicePosture;
            keyguardBypassRepository$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardBypassRepository$special$$inlined$map$1);
        }
        this.isBypassAvailable = (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(flowDumpWhileCollecting, biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, flowDistinctUntilChanged, new KeyguardBypassRepository$isBypassAvailable$1(4, null))), "isBypassAvailable");
    }
}
