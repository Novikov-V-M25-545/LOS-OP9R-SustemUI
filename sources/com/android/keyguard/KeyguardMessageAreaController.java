package com.android.keyguard;

import android.content.res.Configuration;
import android.hardware.biometrics.BiometricSourceType;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardMessageAreaController extends ViewController {
    public ConfigurationController mConfigurationController;
    public AnonymousClass2 mConfigurationListener;
    public KeyguardUpdateMonitorCallback mInfoCallback;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public Pair mMessageBiometricSource;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardMessageAreaController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardMessageAreaController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFinishedGoingToSleep(int i) {
            ((KeyguardMessageArea) this.this$0.mView).setSelected(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            ((KeyguardMessageArea) this.this$0.mView).setSelected(true);
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardMessageAreaController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardMessageAreaController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            int statusBarHeight;
            KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) this.this$0.mView;
            if (keyguardMessageArea.mContainer == null || keyguardMessageArea.mTopMargin == (statusBarHeight = SystemBarUtils.getStatusBarHeight(keyguardMessageArea.getContext()))) {
                return;
            }
            keyguardMessageArea.mTopMargin = statusBarHeight;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) keyguardMessageArea.mContainer.getLayoutParams();
            marginLayoutParams.topMargin = keyguardMessageArea.mTopMargin;
            keyguardMessageArea.mContainer.setLayoutParams(marginLayoutParams);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            ((KeyguardMessageArea) this.this$0.mView).onDensityOrFontScaleChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            ((KeyguardMessageArea) this.this$0.mView).onThemeChanged();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public ConfigurationController mConfigurationController;
        public KeyguardUpdateMonitor mKeyguardUpdateMonitor;

        public final KeyguardMessageAreaController create(KeyguardMessageArea keyguardMessageArea) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            ConfigurationController configurationController = this.mConfigurationController;
            KeyguardMessageAreaController keyguardMessageAreaController = new KeyguardMessageAreaController(keyguardMessageArea);
            keyguardMessageAreaController.mMessageBiometricSource = null;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = keyguardMessageAreaController;
            VarHandle.storeStoreFence();
            keyguardMessageAreaController.mInfoCallback = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = keyguardMessageAreaController;
            VarHandle.storeStoreFence();
            keyguardMessageAreaController.mConfigurationListener = anonymousClass2;
            keyguardMessageAreaController.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            keyguardMessageAreaController.mConfigurationController = configurationController;
            VarHandle.storeStoreFence();
            return keyguardMessageAreaController;
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        keyguardUpdateMonitor.registerCallback(this.mInfoCallback);
        ((KeyguardMessageArea) this.mView).setSelected(keyguardUpdateMonitor.mDeviceInteractive);
        ((KeyguardMessageArea) this.mView).onThemeChanged();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mKeyguardUpdateMonitor.removeCallback(this.mInfoCallback);
    }

    public final void setIsVisible(boolean z) {
        KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) this.mView;
        if (keyguardMessageArea.mIsVisible != z) {
            keyguardMessageArea.mIsVisible = z;
            keyguardMessageArea.update();
        }
    }

    public final void setMessage(CharSequence charSequence, boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Pair pair = this.mMessageBiometricSource;
        if (pair != null && BiometricSourceType.FACE == null && pair.first == BiometricSourceType.FINGERPRINT && jUptimeMillis - ((Long) pair.second).longValue() < 3500) {
            Log.d("KeyguardMessageAreaController", "Skip showing face message \"" + ((Object) charSequence) + "\"");
            return;
        }
        this.mMessageBiometricSource = new Pair(null, Long.valueOf(jUptimeMillis));
        KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) this.mView;
        if (keyguardMessageArea.mIsDisabled) {
            return;
        }
        keyguardMessageArea.setMessage(charSequence, z);
    }

    public final void setMessage(int i) {
        setMessage(i != 0 ? ((KeyguardMessageArea) this.mView).getResources().getString(i) : null, true);
    }
}
