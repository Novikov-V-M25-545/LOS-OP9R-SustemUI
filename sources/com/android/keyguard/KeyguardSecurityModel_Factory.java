package com.android.keyguard;

import android.R;
import android.content.res.Resources;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.util.kotlin.JavaAdapter;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardSecurityModel_Factory implements Provider {
    public static KeyguardSecurityModel newInstance(Resources resources, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, Provider provider, Lazy lazy) {
        KeyguardSecurityModel keyguardSecurityModel = new KeyguardSecurityModel();
        keyguardSecurityModel.mIsPukScreenAvailable = resources.getBoolean(R.bool.config_flexibleSplitRatios);
        keyguardSecurityModel.mLockPatternUtils = lockPatternUtils;
        keyguardSecurityModel.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        JavaAdapter javaAdapter = (JavaAdapter) provider.get();
        ReadonlyStateFlow readonlyStateFlow = ((SecureLockDeviceInteractor) lazy.get()).requiresStrongBiometricAuthForSecureLockDevice;
        KeyguardSecurityModel$$ExternalSyntheticLambda0 keyguardSecurityModel$$ExternalSyntheticLambda0 = new KeyguardSecurityModel$$ExternalSyntheticLambda0(0);
        keyguardSecurityModel$$ExternalSyntheticLambda0.f$0 = keyguardSecurityModel;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(readonlyStateFlow, keyguardSecurityModel$$ExternalSyntheticLambda0);
        JavaAdapter javaAdapter2 = (JavaAdapter) provider.get();
        ReadonlyStateFlow readonlyStateFlow2 = ((SecureLockDeviceInteractor) lazy.get()).isAuthenticatedButPendingDismissal;
        KeyguardSecurityModel$$ExternalSyntheticLambda0 keyguardSecurityModel$$ExternalSyntheticLambda02 = new KeyguardSecurityModel$$ExternalSyntheticLambda0(1);
        keyguardSecurityModel$$ExternalSyntheticLambda02.f$0 = keyguardSecurityModel;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(readonlyStateFlow2, keyguardSecurityModel$$ExternalSyntheticLambda02);
        VarHandle.storeStoreFence();
        return keyguardSecurityModel;
    }
}
