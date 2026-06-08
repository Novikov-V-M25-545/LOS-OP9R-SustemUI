package com.android.systemui.globalactions;

import android.util.Log;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ GlobalActionsDialogLite$MyAdapter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GlobalActionsDialogLite.MyAdapter myAdapter = (GlobalActionsDialogLite.MyAdapter) this.f$0;
                GlobalActionsDialogLite.Action item = GlobalActionsDialogLite.this.mAdapter.getItem(this.f$1);
                if (!(item instanceof GlobalActionsDialogLite.SilentModeTriStateAction)) {
                    GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                    if (globalActionsDialogLite.mDialog == null) {
                        Log.w("GlobalActionsDialogLite", "Action clicked while mDialog is null.");
                    } else if (!(item instanceof GlobalActionsDialogLite.PowerOptionsAction) && ((!(item instanceof GlobalActionsDialogLite.RestartAction) || !GlobalActionsDialogLite.m2293$$Nest$mshouldShowRestartSubmenu(globalActionsDialogLite)) && !(item instanceof GlobalActionsDialogLite.UsersAction))) {
                        GlobalActionsDialogLite.this.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                        GlobalActionsDialogLite.this.mDialog.dismiss();
                    }
                    item.onPress();
                }
                break;
            case 1:
                GlobalActionsDialogLite.MyUsersAdapter myUsersAdapter = (GlobalActionsDialogLite.MyUsersAdapter) this.f$0;
                GlobalActionsDialogLite.Action item2 = myUsersAdapter.getItem(this.f$1);
                if (!(item2 instanceof GlobalActionsDialogLite.SilentModeTriStateAction)) {
                    GlobalActionsDialogLite globalActionsDialogLite2 = myUsersAdapter.this$0;
                    if (globalActionsDialogLite2.mDialog == null || ((item2 instanceof GlobalActionsDialogLite.RestartAction) && GlobalActionsDialogLite.m2293$$Nest$mshouldShowRestartSubmenu(globalActionsDialogLite2))) {
                        Log.w("GlobalActionsDialogLite", "Action clicked while mDialog is null.");
                    } else {
                        myUsersAdapter.this$0.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                        myUsersAdapter.this$0.mDialog.dismiss();
                    }
                    item2.onPress();
                }
                break;
            default:
                GlobalActionsDialogLite.MyUsersAdapter myUsersAdapter2 = (GlobalActionsDialogLite.MyUsersAdapter) this.f$0;
                GlobalActionsDialogLite.Action action = (GlobalActionsDialogLite.Action) myUsersAdapter2.this$0.mUsersItems.get(this.f$1);
                if (!(action instanceof GlobalActionsDialogLite.SilentModeTriStateAction)) {
                    GlobalActionsDialogLite.ActionsDialogLite actionsDialogLite = myUsersAdapter2.this$0.mDialog;
                    if (actionsDialogLite == null || (action instanceof GlobalActionsDialogLite.UsersAction)) {
                        Log.w("GlobalActionsDialogLite", "Action clicked while mDialog is null.");
                    } else {
                        actionsDialogLite.dismiss();
                    }
                    action.onPress();
                }
                break;
        }
    }
}
