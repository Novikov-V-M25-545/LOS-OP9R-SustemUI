package com.android.systemui.doze;

import android.app.IWallpaperManager;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeParameters;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeWallpaperState implements DozeMachine.Part {
    public static final boolean DEBUG = Log.isLoggable("DozeWallpaperState", 3);
    public BiometricUnlockController mBiometricUnlockController;
    public DozeParameters mDozeParameters;
    public boolean mIsAmbientMode;
    public IWallpaperManager mWallpaperManagerService;

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void dump(PrintWriter printWriter) {
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "DozeWallpaperState:", " isAmbientMode: "), this.mIsAmbientMode, printWriter, " hasWallpaperService: "), this.mWallpaperManagerService != null, printWriter);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    @Override // com.android.systemui.doze.DozeMachine.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r8, com.android.systemui.doze.DozeMachine.State r9) {
        /*
            r7 = this;
            java.lang.String r0 = "DozeWallpaperState"
            com.android.systemui.statusbar.phone.DozeParameters r1 = r7.mDozeParameters
            java.lang.String r2 = "AOD wallpaper state changed to: "
            int r3 = r9.ordinal()
            r4 = 1
            r5 = 0
            switch(r3) {
                case 2: goto L11;
                case 3: goto Lf;
                case 4: goto L11;
                case 5: goto L11;
                case 6: goto L11;
                case 7: goto Lf;
                case 8: goto L11;
                case 9: goto L11;
                case 10: goto L11;
                case 11: goto Lf;
                case 12: goto L11;
                case 13: goto L11;
                case 14: goto L11;
                default: goto Lf;
            }
        Lf:
            r3 = r5
            goto L12
        L11:
            r3 = r4
        L12:
            if (r3 == 0) goto L17
            boolean r8 = r1.mControlScreenOffAnimation
            goto L39
        L17:
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.DOZE_PULSING
            if (r8 != r6) goto L21
            com.android.systemui.doze.DozeMachine$State r8 = com.android.systemui.doze.DozeMachine.State.FINISH
            if (r9 != r8) goto L21
            r8 = r4
            goto L22
        L21:
            r8 = r5
        L22:
            boolean r9 = r1.getDisplayNeedsBlanking()
            if (r9 != 0) goto L34
            com.android.systemui.statusbar.phone.BiometricUnlockController r9 = r7.mBiometricUnlockController
            boolean r1 = r9.isWakeAndUnlock()
            if (r1 != 0) goto L34
            boolean r9 = r9.mFadedAwayAfterWakeAndUnlock
            if (r9 == 0) goto L38
        L34:
            if (r8 == 0) goto L37
            goto L38
        L37:
            r4 = r5
        L38:
            r8 = r4
        L39:
            boolean r9 = r7.mIsAmbientMode
            if (r3 == r9) goto L82
            r7.mIsAmbientMode = r3
            android.app.IWallpaperManager r9 = r7.mWallpaperManagerService
            if (r9 == 0) goto L82
            if (r8 == 0) goto L48
            r8 = 500(0x1f4, double:2.47E-321)
            goto L4a
        L48:
            r8 = 0
        L4a:
            boolean r1 = com.android.systemui.doze.DozeWallpaperState.DEBUG     // Catch: android.os.RemoteException -> L6f
            if (r1 == 0) goto L67
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: android.os.RemoteException -> L6f
            r1.<init>(r2)     // Catch: android.os.RemoteException -> L6f
            boolean r2 = r7.mIsAmbientMode     // Catch: android.os.RemoteException -> L6f
            r1.append(r2)     // Catch: android.os.RemoteException -> L6f
            java.lang.String r2 = ", animationDuration: "
            r1.append(r2)     // Catch: android.os.RemoteException -> L6f
            r1.append(r8)     // Catch: android.os.RemoteException -> L6f
            java.lang.String r1 = r1.toString()     // Catch: android.os.RemoteException -> L6f
            android.util.Log.i(r0, r1)     // Catch: android.os.RemoteException -> L6f
        L67:
            android.app.IWallpaperManager r1 = r7.mWallpaperManagerService     // Catch: android.os.RemoteException -> L6f
            boolean r2 = r7.mIsAmbientMode     // Catch: android.os.RemoteException -> L6f
            r1.setInAmbientMode(r2, r8)     // Catch: android.os.RemoteException -> L6f
            return
        L6f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Cannot notify state to WallpaperManagerService: "
            r8.<init>(r9)
            boolean r7 = r7.mIsAmbientMode
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            android.util.Log.w(r0, r7)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeWallpaperState.transitionTo(com.android.systemui.doze.DozeMachine$State, com.android.systemui.doze.DozeMachine$State):void");
    }
}
