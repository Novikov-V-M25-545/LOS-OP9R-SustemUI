package com.android.systemui.globalactions;

import android.content.res.Resources;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                GlobalActionsDialogLite.ActionsDialogLite actionsDialogLite = (GlobalActionsDialogLite.ActionsDialogLite) obj;
                int i2 = GlobalActionsDialogLite.ActionsDialogLite.$r8$clinit;
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(actionsDialogLite.mContext, R.style.Control_ListPopupWindow);
                GlobalActionsPopupMenu globalActionsPopupMenu = new GlobalActionsPopupMenu(contextThemeWrapper);
                globalActionsPopupMenu.mMenuVerticalPadding = 0;
                globalActionsPopupMenu.mGlobalActionsSidePadding = 0;
                globalActionsPopupMenu.mMaximumWidthThresholdDp = 800;
                globalActionsPopupMenu.mContext = contextThemeWrapper;
                Resources resources = contextThemeWrapper.getResources();
                globalActionsPopupMenu.setBackgroundDrawable(resources.getDrawable(R.drawable.global_actions_popup_bg, contextThemeWrapper.getTheme()));
                globalActionsPopupMenu.setInputMethodMode(2);
                globalActionsPopupMenu.setModal(true);
                globalActionsPopupMenu.mGlobalActionsSidePadding = resources.getDimensionPixelSize(R.dimen.global_actions_side_margin);
                globalActionsPopupMenu.mMenuVerticalPadding = resources.getDimensionPixelSize(R.dimen.control_menu_vertical_padding);
                GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda4 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda4 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda4();
                globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda4.f$0 = actionsDialogLite;
                VarHandle.storeStoreFence();
                globalActionsPopupMenu.setOnItemClickListener(globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda4);
                GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5 globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5 = new GlobalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5();
                globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5.f$0 = actionsDialogLite;
                VarHandle.storeStoreFence();
                globalActionsPopupMenu.mOnItemLongClickListener = globalActionsDialogLite$ActionsDialogLite$$ExternalSyntheticLambda5;
                globalActionsPopupMenu.setAnchorView(actionsDialogLite.findViewById(R.id.global_actions_overflow_button));
                globalActionsPopupMenu.setAdapter(actionsDialogLite.mOverflowAdapter);
                actionsDialogLite.mOverflowPopup = globalActionsPopupMenu;
                globalActionsPopupMenu.show();
                break;
            default:
                GlobalActionsDialogLite.SinglePressAction singlePressAction = (GlobalActionsDialogLite.SinglePressAction) obj;
                GlobalActionsDialogLite globalActionsDialogLite = GlobalActionsDialogLite.this;
                if (globalActionsDialogLite.mDialog == null) {
                    Log.w("GlobalActionsDialogLite", "Action icon clicked while mDialog is null.");
                } else if (!(singlePressAction instanceof GlobalActionsDialogLite.PowerOptionsAction)) {
                    globalActionsDialogLite.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
                    globalActionsDialogLite.mDialog.dismiss();
                }
                singlePressAction.onPress();
                break;
        }
    }
}
