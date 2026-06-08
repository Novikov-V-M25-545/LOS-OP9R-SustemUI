package com.android.systemui.user.ui.dialog;

import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExitGuestDialog extends SystemUIDialog {
    public DialogTransitionAnimator dialogTransitionAnimator;
    public FalsingManager falsingManager;
    public int guestUserId;
    public boolean isGuestEphemeral;
    public UserSwitcherDialogCoordinator$sam$com_android_systemui_user_ui_dialog_ExitGuestDialog_OnExitGuestUserListener$0 onExitGuestUserListener;
    public int targetUserId;
}
