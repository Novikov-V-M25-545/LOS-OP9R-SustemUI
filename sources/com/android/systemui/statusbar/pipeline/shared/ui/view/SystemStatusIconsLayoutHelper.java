package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.widget.LinearLayout;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SystemStatusIconsLayoutHelper {
    public static final void configurePaddingForNewStatusBarIcons(LinearLayout linearLayout) {
        linearLayout.setPaddingRelative(linearLayout.getPaddingStart(), linearLayout.getPaddingTop(), linearLayout.getContext().getResources().getDimensionPixelSize(R.dimen.signal_cluster_battery_padding_new), linearLayout.getPaddingBottom());
    }
}
