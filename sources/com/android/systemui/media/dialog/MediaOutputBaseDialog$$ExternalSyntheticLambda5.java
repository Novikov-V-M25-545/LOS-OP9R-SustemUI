package com.android.systemui.media.dialog;

import android.app.KeyguardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.android.systemui.animation.DialogTransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputBaseDialog$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaSwitchingController f$0;

    public /* synthetic */ MediaOutputBaseDialog$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardManager keyguardManager;
        KeyguardManager keyguardManager2;
        int i = this.$r8$classId;
        MediaSwitchingController mediaSwitchingController = this.f$0;
        switch (i) {
            case 0:
                DialogTransitionAnimator dialogTransitionAnimator = mediaSwitchingController.mDialogTransitionAnimator;
                dialogTransitionAnimator.getClass();
                DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator, view);
                Intent launchIntentForPackage = TextUtils.isEmpty(mediaSwitchingController.mPackageName) ? null : mediaSwitchingController.mContext.getPackageManager().getLaunchIntentForPackage(mediaSwitchingController.mPackageName);
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.addFlags(268435456);
                    ((MediaOutputBaseDialog) mediaSwitchingController.mCallback).mBroadcastSender.closeSystemDialogs();
                    mediaSwitchingController.startActivity(launchIntentForPackage, anonymousClass1CreateActivityTransitionController$default);
                }
                break;
            case 1:
                DialogTransitionAnimator dialogTransitionAnimator2 = mediaSwitchingController.mDialogTransitionAnimator;
                dialogTransitionAnimator2.getClass();
                DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default2 = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator2, view);
                if (anonymousClass1CreateActivityTransitionController$default2 == null || ((keyguardManager = mediaSwitchingController.mKeyGuardManager) != null && keyguardManager.isKeyguardLocked())) {
                    ((MediaOutputBaseDialog) mediaSwitchingController.mCallback).mBroadcastSender.closeSystemDialogs();
                }
                Intent intent = new Intent("com.android.settings.BLUETOOTH_AUDIO_SHARING_SETTINGS");
                intent.addFlags(335544320);
                Bundle bundle = new Bundle();
                bundle.putBoolean("START_LE_AUDIO_SHARING", true);
                intent.putExtra(":settings:show_fragment_args", bundle);
                mediaSwitchingController.startActivity(intent, anonymousClass1CreateActivityTransitionController$default2);
                break;
            default:
                DialogTransitionAnimator dialogTransitionAnimator3 = mediaSwitchingController.mDialogTransitionAnimator;
                dialogTransitionAnimator3.getClass();
                DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default3 = DialogTransitionAnimator.createActivityTransitionController$default(dialogTransitionAnimator3, view);
                if (anonymousClass1CreateActivityTransitionController$default3 == null || ((keyguardManager2 = mediaSwitchingController.mKeyGuardManager) != null && keyguardManager2.isKeyguardLocked())) {
                    ((MediaOutputBaseDialog) mediaSwitchingController.mCallback).mBroadcastSender.closeSystemDialogs();
                }
                Intent intentAddFlags = new Intent("android.settings.BLUETOOTH_SETTINGS").addFlags(335544320);
                Intent intent2 = new Intent("android.settings.SETTINGS_EMBED_DEEP_LINK_ACTIVITY");
                if (intent2.resolveActivity(mediaSwitchingController.mContext.getPackageManager()) == null) {
                    mediaSwitchingController.startActivity(intentAddFlags, anonymousClass1CreateActivityTransitionController$default3);
                } else {
                    Log.d("MediaSwitchingController", "Device support split mode, launch page with deep link");
                    intent2.setFlags(268435456);
                    intent2.putExtra("android.provider.extra.SETTINGS_EMBEDDED_DEEP_LINK_INTENT_URI", intentAddFlags.toUri(1));
                    intent2.putExtra("android.provider.extra.SETTINGS_EMBEDDED_DEEP_LINK_HIGHLIGHT_MENU_KEY", "top_level_connected_devices");
                    mediaSwitchingController.startActivity(intent2, anonymousClass1CreateActivityTransitionController$default3);
                }
                break;
        }
    }
}
