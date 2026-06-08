package com.android.systemui.statusbar.phone;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Trace;
import android.provider.Settings;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.tuner.TunerServiceImpl;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardBypassController implements Dumpable {
    public final CoroutineScope applicationScope;
    public boolean bouncerShowing;
    public boolean bypassEnabled;
    public final int bypassOverride;
    public final int configFaceAuthSupportedPosture;
    public final KeyguardBypassController$faceAuthEnabledChangedCallback$1 faceAuthEnabledChangedCallback;
    public final boolean hasFaceFeature;
    public boolean isPulseExpanding;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public boolean launchingAffordance;
    public final Set listeners = Collections.newSetFromMap(new ConcurrentHashMap());
    public PendingUnlock pendingUnlock;
    public int postureState;
    public boolean qsExpanded;
    public final Lazy shadeInteractorLazy;
    public final StatusBarStateController statusBarStateController;
    public BiometricUnlockController unlockController;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DevicePostureController.Callback {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
        public final void onPostureChanged(int i) {
            KeyguardBypassController keyguardBypassController = this.this$0;
            if (keyguardBypassController.postureState != i) {
                keyguardBypassController.postureState = i;
                keyguardBypassController.notifyListeners$2();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            if (i != 1) {
                this.this$0.pendingUnlock = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements TunerService.Tunable {
        public /* synthetic */ int $dismissByDefault;
        public /* synthetic */ TunerService $tunerService;
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.tuner.TunerService.Tunable
        public final void onTuningChanged(String str, String str2) {
            KeyguardBypassController keyguardBypassController = this.this$0;
            TunerServiceImpl tunerServiceImpl = (TunerServiceImpl) this.$tunerService;
            keyguardBypassController.bypassEnabled = Settings.Secure.getIntForUser(tunerServiceImpl.mContentResolver, str, this.$dismissByDefault, tunerServiceImpl.mCurrentUser) != 0;
            keyguardBypassController.notifyListeners$2();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserChanged(int i) {
            this.this$0.pendingUnlock = null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnBypassStateChangedListener {
        void onBypassStateChanged(boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PendingUnlock {
        public boolean isStrongBiometric;
        public BiometricSourceType pendingUnlockType;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingUnlock)) {
                return false;
            }
            PendingUnlock pendingUnlock = (PendingUnlock) obj;
            return this.pendingUnlockType == pendingUnlock.pendingUnlockType && this.isStrongBiometric == pendingUnlock.isStrongBiometric;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isStrongBiometric) + (this.pendingUnlockType.hashCode() * 31);
        }

        public final String toString() {
            return "PendingUnlock(pendingUnlockType=" + this.pendingUnlockType + ", isStrongBiometric=" + this.isStrongBiometric + ")";
        }
    }

    public KeyguardBypassController(Resources resources, PackageManager packageManager, CoroutineScope coroutineScope, TunerService tunerService, StatusBarStateController statusBarStateController, NotificationLockscreenUserManager notificationLockscreenUserManager, KeyguardStateController keyguardStateController, Lazy lazy, DevicePostureController devicePostureController, KeyguardTransitionInteractor keyguardTransitionInteractor, DumpManager dumpManager) {
        this.applicationScope = coroutineScope;
        this.statusBarStateController = statusBarStateController;
        this.keyguardStateController = keyguardStateController;
        this.shadeInteractorLazy = lazy;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        KeyguardBypassController$faceAuthEnabledChangedCallback$1 keyguardBypassController$faceAuthEnabledChangedCallback$1 = new KeyguardBypassController$faceAuthEnabledChangedCallback$1();
        keyguardBypassController$faceAuthEnabledChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceAuthEnabledChangedCallback = keyguardBypassController$faceAuthEnabledChangedCallback$1;
        this.bypassOverride = resources.getInteger(R.integer.config_face_unlock_bypass_override);
        int integer = resources.getInteger(R.integer.config_face_auth_supported_posture);
        this.configFaceAuthSupportedPosture = integer;
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.biometrics.face");
        this.hasFaceFeature = zHasSystemFeature;
        if (zHasSystemFeature) {
            if (integer != 0) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                ((DevicePostureControllerImpl) devicePostureController).addCallback(anonymousClass1);
            }
            dumpManager.registerNormalDumpable("KeyguardBypassController", this);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            statusBarStateController.addCallback(anonymousClass2);
            boolean z = resources.getBoolean(android.R.bool.config_force_phone_globals_creation);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            anonymousClass3.$tunerService = tunerService;
            anonymousClass3.$dismissByDefault = z ? 1 : 0;
            VarHandle.storeStoreFence();
            tunerService.addTunable(anonymousClass3, "face_unlock_dismisses_keyguard");
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).mListeners.add(anonymousClass4);
        }
    }

    public final boolean canBypass() {
        if (getBypassEnabled()) {
            return this.bouncerShowing || this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.ALTERNATE_BOUNCER || !(this.statusBarStateController.getState() != 1 || this.launchingAffordance || this.isPulseExpanding || this.qsExpanded);
        }
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("KeyguardBypassController:");
        PendingUnlock pendingUnlock = this.pendingUnlock;
        if (pendingUnlock != null) {
            printWriter.println("  mPendingUnlock.pendingUnlockType: " + pendingUnlock.pendingUnlockType);
            PendingUnlock pendingUnlock2 = this.pendingUnlock;
            pendingUnlock2.getClass();
            ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  mPendingUnlock.isStrongBiometric: ", pendingUnlock2.isStrongBiometric);
        } else {
            printWriter.println("  mPendingUnlock: " + pendingUnlock);
        }
        printWriter.println("  bypassEnabled: " + getBypassEnabled());
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  canBypass: ", canBypass());
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  bouncerShowing: ", this.bouncerShowing);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  altBouncerShowing: ", this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.ALTERNATE_BOUNCER);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  isPulseExpanding: ", this.isPulseExpanding);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  launchingAffordance: ", this.launchingAffordance);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  qSExpanded: ", this.qsExpanded);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  hasFaceFeature: ", this.hasFaceFeature);
        printWriter.println("  postureState: " + this.postureState);
    }

    public final boolean getBypassEnabled() {
        int i = this.bypassOverride;
        if ((i != 1 ? i != 2 ? this.bypassEnabled : false : true) && ((KeyguardStateControllerImpl) this.keyguardStateController).mFaceEnrolledAndEnabled) {
            int i2 = this.configFaceAuthSupportedPosture;
            if (i2 == 0 || this.postureState == i2) {
                return true;
            }
        }
        return false;
    }

    public final void maybePerformPendingUnlock() {
        PendingUnlock pendingUnlock = this.pendingUnlock;
        if (pendingUnlock != null) {
            pendingUnlock.getClass();
            BiometricSourceType biometricSourceType = pendingUnlock.pendingUnlockType;
            PendingUnlock pendingUnlock2 = this.pendingUnlock;
            pendingUnlock2.getClass();
            if (onBiometricAuthenticated(biometricSourceType, pendingUnlock2.isStrongBiometric)) {
                BiometricUnlockController biometricUnlockController = this.unlockController;
                if (biometricUnlockController == null) {
                    biometricUnlockController = null;
                }
                PendingUnlock pendingUnlock3 = this.pendingUnlock;
                pendingUnlock3.getClass();
                BiometricSourceType biometricSourceType2 = pendingUnlock3.pendingUnlockType;
                PendingUnlock pendingUnlock4 = this.pendingUnlock;
                pendingUnlock4.getClass();
                biometricUnlockController.startWakeAndUnlock(biometricSourceType2, pendingUnlock4.isStrongBiometric);
                this.pendingUnlock = null;
            }
        }
    }

    public final void notifyListeners$2() {
        for (Object obj : this.listeners) {
            String strConcat = Trace.isTagEnabled(4096L) ? "KeyguardBypassController#".concat(((Class) new KeyguardBypassController$notifyListeners$$inlined$forEachTraced$1(obj, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName()) : null;
            boolean z = strConcat != null;
            if (z) {
                strConcat.getClass();
                Trace.traceBegin(4096L, strConcat);
            }
            try {
                ((OnBypassStateChangedListener) obj).onBypassStateChanged(getBypassEnabled());
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } finally {
            }
        }
    }

    public final boolean onBiometricAuthenticated(BiometricSourceType biometricSourceType, boolean z) {
        if (biometricSourceType != BiometricSourceType.FACE || !getBypassEnabled()) {
            return true;
        }
        boolean zCanBypass = canBypass();
        if (!zCanBypass && (this.isPulseExpanding || this.qsExpanded)) {
            PendingUnlock pendingUnlock = new PendingUnlock();
            pendingUnlock.pendingUnlockType = biometricSourceType;
            pendingUnlock.isStrongBiometric = z;
            VarHandle.storeStoreFence();
            this.pendingUnlock = pendingUnlock;
        }
        return zCanBypass;
    }

    public final void registerOnBypassStateChangedListener(OnBypassStateChangedListener onBypassStateChangedListener) {
        boolean zIsEmpty = this.listeners.isEmpty();
        this.listeners.add(onBypassStateChangedListener);
        if (zIsEmpty) {
            ((KeyguardStateControllerImpl) this.keyguardStateController).addCallback(this.faceAuthEnabledChangedCallback);
        }
    }

    public final void unregisterOnBypassStateChangedListener(OnBypassStateChangedListener onBypassStateChangedListener) {
        this.listeners.remove(onBypassStateChangedListener);
        if (this.listeners.isEmpty()) {
            ((KeyguardStateControllerImpl) this.keyguardStateController).removeCallback(this.faceAuthEnabledChangedCallback);
        }
    }
}
