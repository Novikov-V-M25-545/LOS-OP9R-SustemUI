package com.android.systemui.media.controls.ui.controller;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.ViewDialogTransitionAnimatorController;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.dialog.MediaOutputDialogManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                MediaControlPanel mediaControlPanel = this.f$0;
                PendingIntent pendingIntent = (PendingIntent) this.f$1;
                if (mediaControlPanel.mFalsingManager.isFalseTap(1) || mediaControlPanel.mMediaViewController.isGutsVisible) {
                    return;
                }
                mediaControlPanel.mLogger.logger.logWithInstanceId(MediaUiEvent.MEDIA_TAP_CONTENT_VIEW, mediaControlPanel.mUid, mediaControlPanel.mPackageName, mediaControlPanel.mInstanceId);
                if (((KeyguardStateControllerImpl) mediaControlPanel.mKeyguardStateController).mShowing && mediaControlPanel.mActivityIntentHelper.wouldPendingShowOverLockscreen(pendingIntent, ((NotificationLockscreenUserManagerImpl) mediaControlPanel.mLockscreenUserManager).mCurrentUserId)) {
                    mediaControlPanel.mActivityStarter.startPendingIntentMaybeDismissingKeyguard(pendingIntent, true, null, mediaControlPanel.buildLaunchAnimatorController(mediaControlPanel.mMediaViewHolder.player), null, null, null);
                    return;
                } else {
                    mediaControlPanel.mActivityStarter.postStartActivityDismissingKeyguard(pendingIntent, mediaControlPanel.buildLaunchAnimatorController(mediaControlPanel.mMediaViewHolder.player));
                    return;
                }
            case 1:
                MediaControlPanel mediaControlPanel2 = this.f$0;
                MediaDeviceData mediaDeviceData = (MediaDeviceData) this.f$1;
                if (mediaControlPanel2.mFalsingManager.isFalseTap(2)) {
                    return;
                }
                mediaControlPanel2.mLogger.logger.logWithInstanceId(MediaUiEvent.OPEN_OUTPUT_SWITCHER, mediaControlPanel2.mUid, mediaControlPanel2.mPackageName, mediaControlPanel2.mInstanceId);
                PendingIntent pendingIntent2 = mediaDeviceData.intent;
                if (pendingIntent2 != null) {
                    boolean z = ((KeyguardStateControllerImpl) mediaControlPanel2.mKeyguardStateController).mShowing && mediaControlPanel2.mActivityIntentHelper.wouldPendingShowOverLockscreen(pendingIntent2, ((NotificationLockscreenUserManagerImpl) mediaControlPanel2.mLockscreenUserManager).mCurrentUserId);
                    if (!pendingIntent2.isActivity()) {
                        Log.w("MediaControlPanel", "Device pending intent is not an activity.");
                        return;
                    }
                    if (!z) {
                        mediaControlPanel2.mActivityStarter.postStartActivityDismissingKeyguard(pendingIntent2);
                        return;
                    }
                    try {
                        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
                        broadcastOptionsMakeBasic.setInteractive(true);
                        broadcastOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                        pendingIntent2.send(broadcastOptionsMakeBasic.toBundle());
                        return;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaControlPanel", "Device pending intent was canceled");
                        return;
                    }
                }
                MediaOutputDialogManager mediaOutputDialogManager = mediaControlPanel2.mMediaOutputDialogManager;
                String str = mediaControlPanel2.mPackageName;
                View view2 = mediaControlPanel2.mMediaViewHolder.seamlessButton;
                UserHandle userHandleForUid = UserHandle.getUserHandleForUid(mediaControlPanel2.mUid);
                MediaSession.Token token = mediaControlPanel2.mToken;
                mediaOutputDialogManager.getClass();
                ViewDialogTransitionAnimatorController viewDialogTransitionAnimatorController = null;
                if (view2 != null) {
                    DialogCuj dialogCuj = new DialogCuj(58, "media_output");
                    if (!(view2 instanceof LaunchableView)) {
                        throw new IllegalArgumentException("A DialogTransitionAnimator.Controller was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
                    }
                    if (view2.getParent() instanceof ViewGroup) {
                        viewDialogTransitionAnimatorController = new ViewDialogTransitionAnimatorController();
                        viewDialogTransitionAnimatorController.source = view2;
                        viewDialogTransitionAnimatorController.cuj = dialogCuj;
                        viewDialogTransitionAnimatorController.sourceIdentity = view2;
                        VarHandle.storeStoreFence();
                    } else {
                        Log.e("DialogTransitionAnimator", "Skipping animation as view " + view2 + " is not attached to a ViewGroup", new Exception());
                    }
                }
                MediaOutputDialogManager.createAndShowWithController$default(mediaOutputDialogManager, str, true, viewDialogTransitionAnimatorController, userHandleForUid, token, 32);
                return;
            default:
                MediaControlPanel mediaControlPanel3 = this.f$0;
                MediaControlPanel$$ExternalSyntheticLambda8 mediaControlPanel$$ExternalSyntheticLambda8 = (MediaControlPanel$$ExternalSyntheticLambda8) this.f$1;
                if (mediaControlPanel3.mFalsingManager.isFalseTap(1)) {
                    return;
                }
                mediaControlPanel3.mLogger.logger.logWithInstanceId(MediaUiEvent.DISMISS_LONG_PRESS, mediaControlPanel3.mUid, mediaControlPanel3.mPackageName, mediaControlPanel3.mInstanceId);
                mediaControlPanel$$ExternalSyntheticLambda8.run();
                return;
        }
    }
}
