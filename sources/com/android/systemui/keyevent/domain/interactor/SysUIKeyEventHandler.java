package com.android.systemui.keyevent.domain.interactor;

import android.app.ActivityManager;
import android.content.Context;
import android.media.session.MediaSessionLegacyHelper;
import android.view.KeyEvent;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.systemui.back.domain.interactor.BackActionInteractor;
import com.android.systemui.bouncer.ui.BouncerViewImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardKeyEventInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardKeyEventInteractor$dispatchMenuKeyEvent$1;
import com.android.systemui.media.controls.util.MediaSessionLegacyHelperWrapper;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.wm.shell.R;
import java.io.File;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SysUIKeyEventHandler {
    public final BackActionInteractor backActionInteractor;
    public final KeyguardKeyEventInteractor keyguardKeyEventInteractor;

    public SysUIKeyEventHandler(BackActionInteractor backActionInteractor, KeyguardKeyEventInteractor keyguardKeyEventInteractor) {
        this.backActionInteractor = backActionInteractor;
        this.keyguardKeyEventInteractor = keyguardKeyEventInteractor;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode;
        KeyguardKeyEventInteractor keyguardKeyEventInteractor = this.keyguardKeyEventInteractor;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = keyguardKeyEventInteractor.statusBarKeyguardViewManager;
        PowerInteractor powerInteractor = keyguardKeyEventInteractor.powerInteractor;
        StatusBarStateController statusBarStateController = keyguardKeyEventInteractor.statusBarStateController;
        if (statusBarStateController.isDozing() && ((keyCode = keyEvent.getKeyCode()) == 24 || keyCode == 25)) {
            MediaSessionLegacyHelperWrapper mediaSessionLegacyHelperWrapper = keyguardKeyEventInteractor.mediaSessionLegacyHelperWrapper;
            Context context = keyguardKeyEventInteractor.context;
            mediaSessionLegacyHelperWrapper.getClass();
            MediaSessionLegacyHelper.getHelper(context).sendVolumeKeyEvent(keyEvent, ConstraintSet.Layout.UNSET_GONE_MARGIN, true);
            return true;
        }
        if (keyEvent.getAction() != 0) {
            if (KeyEvent.isConfirmKey(keyEvent.getKeyCode()) && ((WakefulnessModel) powerInteractor.detailedWakefulness.getValue()).isAwake()) {
                int state = statusBarStateController.getState();
                if (state == 1) {
                    statusBarKeyguardViewManager.showPrimaryBouncer("KeyguardKeyEventInteractor#collapseShadeLockedOrShowPrimaryBouncer", true);
                    return true;
                }
                if (state == 2) {
                    keyguardKeyEventInteractor.shadeController.animateCollapseShade(0, true, false, 1.0f);
                    return true;
                }
            } else if (keyEvent.getKeyCode() == 82 && ((WakefulnessModel) powerInteractor.detailedWakefulness.getValue()).isAwake() && statusBarStateController.getState() != 0) {
                BouncerViewImpl bouncerViewImpl = statusBarKeyguardViewManager.mPrimaryBouncerView;
                if (bouncerViewImpl.getDelegate() != null) {
                    boolean z = ((KeyguardSecurityContainer) bouncerViewImpl.getDelegate().$securityContainerController.mView).getResources().getBoolean(R.bool.config_disableMenuKeyInLockScreen);
                    boolean zIsRunningInTestHarness = ActivityManager.isRunningInTestHarness();
                    boolean zExists = new File("/data/local/enable_menu_key").exists();
                    if (!z || zIsRunningInTestHarness || zExists) {
                        statusBarKeyguardViewManager.dismissWithAction(new KeyguardKeyEventInteractor$dispatchMenuKeyEvent$1(), null, false, null);
                        return true;
                    }
                }
            }
        }
        if (keyEvent.getKeyCode() != 4) {
            return false;
        }
        BackActionInteractor backActionInteractor = this.backActionInteractor;
        if (!backActionInteractor.isCallbackRegistered && keyEvent.getAction() != 0) {
            backActionInteractor.onBackRequested();
        }
        return true;
    }
}
