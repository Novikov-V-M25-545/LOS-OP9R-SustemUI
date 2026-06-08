package com.android.systemui.log;

import android.app.StatusBarManager;
import android.hardware.biometrics.PromptInfo;
import android.os.Process;
import android.os.RemoteException;
import android.os.UserManager;
import android.util.Log;
import android.util.StatsEvent;
import android.util.StatsLog;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.BiometricPromptLogger;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SessionTracker implements CoreStartable {
    public static final boolean DEBUG = Log.isLoggable("SessionTracker", 3);
    public final AuthController mAuthController;
    public final AnonymousClass3 mAuthControllerCallback;
    public final BiometricPromptLogger mBiometricPromptLogger;
    public boolean mKeyguardSessionStarted;
    public final AnonymousClass2 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final ProcessWrapper mProcessWrapper;
    public final IStatusBarService mStatusBarManagerService;
    public final UiEventLogger mUiEventLogger;
    public final InstanceIdSequence mInstanceIdGenerator = new InstanceIdSequence(1048576);
    public final Map mSessionToInstanceId = new HashMap();

    /* JADX INFO: renamed from: com.android.systemui.log.SessionTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ SessionTracker this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedGoingToSleep$1() {
            SessionTracker sessionTracker = this.this$0;
            if (sessionTracker.mKeyguardSessionStarted) {
                sessionTracker.endSession(1, SessionUiEvent.KEYGUARD_SESSION_END_GOING_TO_SLEEP);
            }
            sessionTracker.mKeyguardSessionStarted = true;
            sessionTracker.startSession(1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.log.SessionTracker$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ SessionTracker this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            SessionTracker sessionTracker = this.this$0;
            boolean z = sessionTracker.mKeyguardSessionStarted;
            boolean z2 = ((KeyguardStateControllerImpl) sessionTracker.mKeyguardStateController).mShowing;
            if (z2 && !z) {
                sessionTracker.mKeyguardSessionStarted = true;
                sessionTracker.startSession(1);
            } else {
                if (z2 || !z) {
                    return;
                }
                sessionTracker.mKeyguardSessionStarted = false;
                sessionTracker.endSession(1, SessionUiEvent.KEYGUARD_SESSION_END_KEYGUARD_GOING_AWAY);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.log.SessionTracker$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements AuthController.Callback {
        public /* synthetic */ SessionTracker this$0;

        /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[PHI: r2
  0x0028: PHI (r2v10 int) = (r2v2 int), (r2v3 int), (r2v4 int), (r2v5 int), (r2v6 int), (r2v7 int), (r2v8 int), (r2v9 int) binds: [B:11:0x0026, B:16:0x002f, B:19:0x0033, B:22:0x0037, B:25:0x003b, B:28:0x003f, B:31:0x0044, B:34:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.android.systemui.biometrics.AuthController.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onBiometricPromptDismissed(int r4) {
            /*
                r3 = this;
                com.android.systemui.log.SessionTracker r3 = r3.this$0
                com.android.systemui.biometrics.BiometricPromptLogger r0 = r3.mBiometricPromptLogger
                r1 = 2
                com.android.internal.logging.InstanceId r2 = r3.getSessionId(r1)
                r0.getClass()
                if (r2 != 0) goto L16
                java.lang.String r4 = "BiometricPromptLogger"
                java.lang.String r0 = "Failed to log PromptEnd - SessionId null"
                android.util.Log.d(r4, r0)
                goto L52
            L16:
                int r0 = r2.getId()
                r2 = 20
                if (r2 > r4) goto L25
                r2 = 24
                if (r4 >= r2) goto L25
                r4 = 10
                goto L4d
            L25:
                r2 = 1
                if (r4 != r2) goto L2a
            L28:
                r4 = r2
                goto L4d
            L2a:
                if (r4 != r1) goto L2e
                r4 = r1
                goto L4d
            L2e:
                r2 = 3
                if (r4 != r2) goto L32
                goto L28
            L32:
                r2 = 4
                if (r4 != r2) goto L36
                goto L28
            L36:
                r2 = 5
                if (r4 != r2) goto L3a
                goto L28
            L3a:
                r2 = 6
                if (r4 != r2) goto L3e
                goto L28
            L3e:
                r2 = 7
                if (r4 != r2) goto L42
                goto L28
            L42:
                r2 = 8
                if (r4 != r2) goto L47
                goto L28
            L47:
                r2 = 9
                if (r4 != r2) goto L4c
                goto L28
            L4c:
                r4 = 0
            L4d:
                r2 = 1156(0x484, float:1.62E-42)
                com.android.systemui.shared.system.SysUiStatsLog.write(r2, r0, r4)
            L52:
                r4 = 0
                r3.endSession(r1, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.log.SessionTracker.AnonymousClass3.onBiometricPromptDismissed(int):void");
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptShown(PromptInfo promptInfo) {
            SessionTracker sessionTracker = this.this$0;
            sessionTracker.startSession(2);
            BiometricPromptLogger biometricPromptLogger = sessionTracker.mBiometricPromptLogger;
            InstanceId sessionId = sessionTracker.getSessionId(2);
            biometricPromptLogger.getClass();
            if (sessionId == null) {
                Log.d("BiometricPromptLogger", "Failed to log PromptStart - SessionId null");
                return;
            }
            int authenticators = promptInfo.getAuthenticators();
            boolean z = (32768 & authenticators) != 0;
            boolean z2 = (authenticators & 255) != 0;
            boolean z3 = (authenticators & 15) != 0;
            boolean z4 = (authenticators & 65536) != 0;
            CharSequence title = promptInfo.getTitle();
            boolean z5 = !(title == null || title.length() == 0);
            CharSequence subtitle = promptInfo.getSubtitle();
            boolean z6 = !(subtitle == null || subtitle.length() == 0);
            CharSequence description = promptInfo.getDescription();
            boolean z7 = !(description == null || description.length() == 0);
            CharSequence negativeButtonText = promptInfo.getNegativeButtonText();
            boolean z8 = !(negativeButtonText == null || negativeButtonText.length() == 0);
            int id = sessionId.getId();
            boolean zIsDeviceCredentialAllowed = promptInfo.isDeviceCredentialAllowed();
            boolean zIsConfirmationRequested = promptInfo.isConfirmationRequested();
            boolean z9 = promptInfo.getContentView() != null;
            int size = promptInfo.getFallbackOptions().size();
            boolean zIsIdentityCheckActive = promptInfo.isIdentityCheckActive();
            StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
            builderNewBuilder.setAtomId(1154);
            builderNewBuilder.writeInt(id);
            builderNewBuilder.writeBoolean(zIsDeviceCredentialAllowed);
            builderNewBuilder.writeBoolean(z);
            builderNewBuilder.writeBoolean(z2);
            builderNewBuilder.writeBoolean(z3);
            builderNewBuilder.writeBoolean(z4);
            builderNewBuilder.writeBoolean(zIsConfirmationRequested);
            builderNewBuilder.writeBoolean(z5);
            builderNewBuilder.writeBoolean(z6);
            builderNewBuilder.writeBoolean(z7);
            builderNewBuilder.writeBoolean(z9);
            builderNewBuilder.writeBoolean(z8);
            builderNewBuilder.writeInt(size);
            builderNewBuilder.writeBoolean(zIsIdentityCheckActive);
            builderNewBuilder.usePooledBuffer();
            StatsLog.write(builderNewBuilder.build());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum SessionUiEvent implements UiEventLogger.UiEventEnum {
        KEYGUARD_SESSION_END_KEYGUARD_GOING_AWAY(1354),
        KEYGUARD_SESSION_END_GOING_TO_SLEEP(1355);

        private final int mId;

        SessionUiEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    public SessionTracker(IStatusBarService iStatusBarService, AuthController authController, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, UiEventLogger uiEventLogger, ProcessWrapper processWrapper, BiometricPromptLogger biometricPromptLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAuthControllerCallback = anonymousClass3;
        this.mStatusBarManagerService = iStatusBarService;
        this.mAuthController = authController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        this.mUiEventLogger = uiEventLogger;
        this.mProcessWrapper = processWrapper;
        this.mBiometricPromptLogger = biometricPromptLogger;
    }

    public static String getString(int i) {
        return i == 1 ? "KEYGUARD" : i == 2 ? "BIOMETRIC_PROMPT" : SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "unknownType=");
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        for (Integer num : StatusBarManager.ALL_SESSIONS) {
            printWriter.println("  " + getString(num.intValue()) + " instanceId=" + this.mSessionToInstanceId.get(num));
        }
    }

    public final void endSession(int i, SessionUiEvent sessionUiEvent) {
        ProcessWrapper processWrapper = this.mProcessWrapper;
        if (((HashMap) this.mSessionToInstanceId).getOrDefault(Integer.valueOf(i), null) == null) {
            Log.e("SessionTracker", "session [" + getString(i) + "] was not started");
            return;
        }
        InstanceId instanceId = (InstanceId) this.mSessionToInstanceId.get(Integer.valueOf(i));
        this.mSessionToInstanceId.put(Integer.valueOf(i), null);
        try {
            boolean z = DEBUG;
            if (z) {
                Log.d("SessionTracker", "Session end for [" + getString(i) + "] id=" + instanceId);
            }
            if (sessionUiEvent != null) {
                this.mUiEventLogger.log(sessionUiEvent, instanceId);
            }
            if (UserManager.isVisibleBackgroundUsersEnabled()) {
                processWrapper.getClass();
                if (!ProcessWrapper.isSystemUser() && !processWrapper.mActivityManager.isProfileForeground(Process.myUserHandle())) {
                    if (z) {
                        Log.d("SessionTracker", "Status bar manager is disabled for visible background users");
                        return;
                    }
                    return;
                }
            }
            this.mStatusBarManagerService.onSessionEnded(i, instanceId);
        } catch (RemoteException e) {
            Log.e("SessionTracker", "Unable to send onSessionEnded for session=[" + getString(i) + "]", e);
        }
    }

    public final InstanceId getSessionId(int i) {
        return (InstanceId) ((HashMap) this.mSessionToInstanceId).getOrDefault(Integer.valueOf(i), null);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mAuthController.addCallback(this.mAuthControllerCallback);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.addCallback(this.mKeyguardStateCallback);
        if (keyguardStateControllerImpl.mShowing) {
            this.mKeyguardSessionStarted = true;
            startSession(1);
        }
    }

    public final void startSession(int i) {
        if (((HashMap) this.mSessionToInstanceId).getOrDefault(Integer.valueOf(i), null) != null) {
            Log.e("SessionTracker", "session [" + getString(i) + "] was already started");
            return;
        }
        InstanceId instanceIdNewInstanceId = this.mInstanceIdGenerator.newInstanceId();
        this.mSessionToInstanceId.put(Integer.valueOf(i), instanceIdNewInstanceId);
        boolean zIsVisibleBackgroundUsersEnabled = UserManager.isVisibleBackgroundUsersEnabled();
        boolean z = DEBUG;
        if (zIsVisibleBackgroundUsersEnabled) {
            ProcessWrapper processWrapper = this.mProcessWrapper;
            processWrapper.getClass();
            if (!ProcessWrapper.isSystemUser() && !processWrapper.mActivityManager.isProfileForeground(Process.myUserHandle())) {
                if (z) {
                    Log.d("SessionTracker", "Status bar manager is disabled for visible background users");
                    return;
                }
                return;
            }
        }
        if (z) {
            try {
                Log.d("SessionTracker", "Session start for [" + getString(i) + "] id=" + instanceIdNewInstanceId);
            } catch (RemoteException e) {
                Log.e("SessionTracker", "Unable to send onSessionStarted for session=[" + getString(i) + "]", e);
                return;
            }
        }
        this.mStatusBarManagerService.onSessionStarted(i, instanceIdNewInstanceId);
    }
}
