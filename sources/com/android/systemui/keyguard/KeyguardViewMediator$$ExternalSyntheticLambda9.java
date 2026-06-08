package com.android.systemui.keyguard;

import android.media.SoundPool;
import android.os.RemoteException;
import android.util.Log;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda9 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardViewMediator keyguardViewMediator = (KeyguardViewMediator) this.f$0;
                int i = this.f$1;
                if (keyguardViewMediator.mAudioManager.isStreamMute(keyguardViewMediator.mUiSoundsStreamType)) {
                    return;
                }
                SoundPool soundPool = keyguardViewMediator.mLockSounds;
                float f = keyguardViewMediator.mLockSoundVolume;
                int iPlay = soundPool.play(i, f, f, 1, 0, 1.0f);
                synchronized (keyguardViewMediator) {
                    keyguardViewMediator.mLockSoundStreamId = iPlay;
                    break;
                }
                return;
            case 1:
                KeyguardViewMediator keyguardViewMediator2 = (KeyguardViewMediator) this.f$0;
                int i2 = this.f$1;
                BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(new StringBuilder("keyguardGoingAway requested for userId: "), keyguardViewMediator2.mGoingAwayRequestedForUserId, "KeyguardViewMediator");
                try {
                    keyguardViewMediator2.mActivityTaskManagerService.keyguardGoingAway(i2);
                    return;
                } catch (RemoteException e) {
                    keyguardViewMediator2.mSurfaceBehindRemoteAnimationRequested = false;
                    Log.e("KeyguardViewMediator", "Failed to report keyguardGoingAway", e);
                    return;
                }
            case 2:
                KeyguardViewMediator keyguardViewMediator3 = (KeyguardViewMediator) this.f$0;
                int i3 = this.f$1;
                if (keyguardViewMediator3.mLockPatternUtils.isSecure(i3)) {
                    keyguardViewMediator3.mLockPatternUtils.getDevicePolicyManager().reportKeyguardDismissed(i3);
                    return;
                }
                return;
            default:
                KeyguardViewMediator.AnonymousClass15 anonymousClass15 = (KeyguardViewMediator.AnonymousClass15) this.f$0;
                int i4 = this.f$1;
                int selectedUserId = anonymousClass15.this$0.mSelectedUserInteractor.getSelectedUserId();
                KeyguardViewMediator keyguardViewMediator4 = anonymousClass15.this$0;
                if (keyguardViewMediator4.mGoingAwayRequestedForUserId == selectedUserId) {
                    boolean z = KeyguardViewMediator.DEBUG;
                    try {
                        keyguardViewMediator4.mActivityTaskManagerService.keyguardGoingAway(i4);
                        return;
                    } catch (RemoteException e2) {
                        Log.e("KeyguardViewMediator", "Error while calling WindowManager", e2);
                        return;
                    }
                }
                Log.e("KeyguardViewMediator", "Not executing goingAwayRunnable() due to userId mismatch. Requested: " + anonymousClass15.this$0.mGoingAwayRequestedForUserId + ", current: " + selectedUserId);
                anonymousClass15.this$0.mUpdateMonitor.setKeyguardGoingAway(false);
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((StatusBarKeyguardViewManager) anonymousClass15.this$0.mKeyguardViewControllerLazy.get()).mNotificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState.keyguardGoingAway = false;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                return;
        }
    }
}
