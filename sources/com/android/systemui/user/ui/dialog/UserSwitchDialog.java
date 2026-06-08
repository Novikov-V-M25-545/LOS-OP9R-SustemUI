package com.android.systemui.user.ui.dialog;

import android.content.DialogInterface;
import android.content.Intent;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.QSUserSwitcherEvent;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitchDialog extends SystemUIDialog {
    public static final Intent USER_SETTINGS_INTENT = new Intent("android.settings.USER_SETTINGS");

    /* JADX INFO: renamed from: com.android.systemui.user.ui.dialog.UserSwitchDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ UiEventLogger $uiEventLogger;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            this.$uiEventLogger.log(QSUserSwitcherEvent.QS_USER_DETAIL_CLOSE);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.ui.dialog.UserSwitchDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DialogInterface.OnClickListener {
        public /* synthetic */ ActivityStarter $activityStarter;
        public /* synthetic */ DialogTransitionAnimator $dialogTransitionAnimator;
        public /* synthetic */ FalsingManager $falsingManager;
        public /* synthetic */ UiEventLogger $uiEventLogger;
        public /* synthetic */ UserSwitchDialog this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (this.$falsingManager.isFalseTap(1)) {
                return;
            }
            this.$uiEventLogger.log(QSUserSwitcherEvent.QS_USER_MORE_SETTINGS);
            DialogTransitionAnimator.AnonymousClass1 anonymousClass1CreateActivityTransitionController$default = DialogTransitionAnimator.createActivityTransitionController$default(this.$dialogTransitionAnimator, this.this$0.getButton(-3));
            if (anonymousClass1CreateActivityTransitionController$default == null) {
                this.this$0.dismiss();
            }
            this.$activityStarter.postStartActivityDismissingKeyguard(UserSwitchDialog.USER_SETTINGS_INTENT, 0, anonymousClass1CreateActivityTransitionController$default);
        }
    }
}
