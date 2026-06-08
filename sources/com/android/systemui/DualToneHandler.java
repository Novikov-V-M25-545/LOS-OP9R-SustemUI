package com.android.systemui;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.android.settingslib.Utils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DualToneHandler {
    public final void setColorsFromContext(Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.darkIconTheme, context));
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.lightIconTheme, context));
        Utils.getColorAttrDefaultColor(R.attr.iconBackgroundColor, 0, contextThemeWrapper);
        Utils.getColorAttrDefaultColor(R.attr.fillColor, 0, contextThemeWrapper);
        Utils.getColorAttrDefaultColor(R.attr.iconBackgroundColor, 0, contextThemeWrapper2);
        Utils.getColorAttrDefaultColor(R.attr.fillColor, 0, contextThemeWrapper2);
    }
}
