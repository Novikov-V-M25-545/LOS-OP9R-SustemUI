package com.android.systemui.globalactions;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.constraintlayout.helper.widget.Flow;
import com.android.wm.shell.R;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GlobalActionsPowerDialog {
    public static Dialog create(Context context, ListAdapter listAdapter) {
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.global_actions_power_dialog_flow, (ViewGroup) null);
        Flow flow = (Flow) viewGroup.findViewById(R.id.power_flow);
        for (int i = 0; i < listAdapter.getCount(); i++) {
            View view = listAdapter.getView(i, null, viewGroup);
            view.setId(View.generateViewId());
            viewGroup.addView(view);
            flow.addView(view);
        }
        Resources resources = context.getResources();
        int integer = resources.getInteger(R.integer.power_menu_lite_max_columns);
        if (viewGroup.getChildCount() - 1 == integer + 1 && integer > 2) {
            integer--;
        }
        flow.mFlow.mMaxElementsWrap = integer;
        flow.requestLayout();
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        dialog.setContentView(viewGroup);
        Window window = dialog.getWindow();
        window.setType(2020);
        window.setTitle("");
        window.setBackgroundDrawable(resources.getDrawable(R.drawable.global_actions_lite_background, context.getTheme()));
        window.addFlags(LineageHardwareManager.FEATURE_COLOR_BALANCE);
        return dialog;
    }
}
