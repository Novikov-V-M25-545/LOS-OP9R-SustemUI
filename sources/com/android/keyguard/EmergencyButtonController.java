package com.android.keyguard;

import android.app.ActivityTaskManager;
import android.content.res.Configuration;
import android.os.PowerManager;
import android.telecom.TelecomManager;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.ViewController;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class EmergencyButtonController extends ViewController {
    public final ActivityTaskManager mActivityTaskManager;
    public final Executor mBackgroundExecutor;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass2 mConfigurationListener;
    public EmergencyButtonCallback mEmergencyButtonCallback;
    public final KeyguardUpdateMonitorCallback mInfoCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LockPatternUtils mLockPatternUtils;
    public final MSDLPlayer mMSDLPlayer;
    public final Executor mMainExecutor;
    public final MetricsLogger mMetricsLogger;
    public final PowerManager mPowerManager;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final ShadeController mShadeController;
    public final TelecomManager mTelecomManager;

    /* JADX INFO: renamed from: com.android.keyguard.EmergencyButtonController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ EmergencyButtonController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onPhoneStateChanged() {
            this.this$0.updateEmergencyCallButton();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            this.this$0.updateEmergencyCallButton();
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.EmergencyButtonController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ EmergencyButtonController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.updateEmergencyCallButton();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface EmergencyButtonCallback {
        void onEmergencyButtonClickedWhenInCall();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public ActivityTaskManager mActivityTaskManager;
        public Executor mBackgroundExecutor;
        public ConfigurationController mConfigurationController;
        public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public LockPatternUtils mLockPatternUtils;
        public MSDLPlayer mMSDLPlayer;
        public Executor mMainExecutor;
        public MetricsLogger mMetricsLogger;
        public PowerManager mPowerManager;
        public SelectedUserInteractor mSelectedUserInteractor;
        public ShadeController mShadeController;
        public TelecomManager mTelecomManager;
    }

    public EmergencyButtonController(EmergencyButton emergencyButton, ConfigurationController configurationController, KeyguardUpdateMonitor keyguardUpdateMonitor, PowerManager powerManager, ActivityTaskManager activityTaskManager, ShadeController shadeController, TelecomManager telecomManager, MetricsLogger metricsLogger, LockPatternUtils lockPatternUtils, Executor executor, Executor executor2, SelectedUserInteractor selectedUserInteractor, MSDLPlayer mSDLPlayer) {
        super(emergencyButton);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInfoCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass2;
        this.mConfigurationController = configurationController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mPowerManager = powerManager;
        this.mActivityTaskManager = activityTaskManager;
        this.mShadeController = shadeController;
        this.mTelecomManager = telecomManager;
        this.mMetricsLogger = metricsLogger;
        this.mLockPatternUtils = lockPatternUtils;
        this.mMainExecutor = executor;
        this.mBackgroundExecutor = executor2;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mMSDLPlayer = mSDLPlayer;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        EmergencyButtonController$$ExternalSyntheticLambda0 emergencyButtonController$$ExternalSyntheticLambda0 = new EmergencyButtonController$$ExternalSyntheticLambda0(0);
        emergencyButtonController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DejankUtils.whitelistIpcs(emergencyButtonController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mKeyguardUpdateMonitor.registerCallback(this.mInfoCallback);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        EmergencyButton emergencyButton = (EmergencyButton) this.mView;
        EmergencyButtonController$$ExternalSyntheticLambda1 emergencyButtonController$$ExternalSyntheticLambda1 = new EmergencyButtonController$$ExternalSyntheticLambda1();
        emergencyButtonController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        emergencyButton.setOnClickListener(emergencyButtonController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mKeyguardUpdateMonitor.removeCallback(this.mInfoCallback);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
    }

    public void updateEmergencyCallButton() {
        if (this.mView != null) {
            Executor executor = this.mBackgroundExecutor;
            EmergencyButtonController$$ExternalSyntheticLambda0 emergencyButtonController$$ExternalSyntheticLambda0 = new EmergencyButtonController$$ExternalSyntheticLambda0(1);
            emergencyButtonController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(emergencyButtonController$$ExternalSyntheticLambda0);
        }
    }
}
