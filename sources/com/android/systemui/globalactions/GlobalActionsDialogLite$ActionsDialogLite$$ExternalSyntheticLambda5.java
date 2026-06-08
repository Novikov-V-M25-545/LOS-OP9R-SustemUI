package com.android.systemui.globalactions;

import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5 implements AdapterView.OnItemLongClickListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLite f$0;

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView adapterView, View view, int i, long j) {
        GlobalActionsDialogLite.MyUsersAdapter myUsersAdapter = this.f$0.mOverflowAdapter;
        GlobalActionsDialogLite.Action action = (GlobalActionsDialogLite.Action) myUsersAdapter.this$0.mOverflowItems.get(i);
        if (!(action instanceof GlobalActionsDialogLite.LongPressAction)) {
            return false;
        }
        GlobalActionsDialogLite globalActionsDialogLite = myUsersAdapter.this$0;
        if (globalActionsDialogLite.mDialog != null) {
            globalActionsDialogLite.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
            myUsersAdapter.this$0.mDialog.dismiss();
        } else {
            Log.w("GlobalActionsDialogLite", "Action long-clicked while mDialog is null.");
        }
        return ((GlobalActionsDialogLite.LongPressAction) action).onLongPress();
    }
}
