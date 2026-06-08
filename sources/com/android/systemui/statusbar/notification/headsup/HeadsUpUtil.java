package com.android.systemui.statusbar.notification.headsup;

import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HeadsUpUtil {
    public static final boolean LOG_DEBUG = Log.isLoggable("HeadsUpUtil", 3);

    public static void setNeedsHeadsUpDisappearAnimationAfterClick(View view, boolean z) {
        String str;
        if (LOG_DEBUG && view != null) {
            Boolean bool = (Boolean) view.getTag(R.id.is_clicked_heads_up_tag);
            if (z != (bool != null && bool.booleanValue())) {
                StringBuilder sb = new StringBuilder();
                if (view instanceof ExpandableNotificationRow) {
                    str = ((ExpandableNotificationRow) view).mKey;
                    if (str == null) {
                        str = "(null key)";
                    }
                } else {
                    str = "(not a row)";
                }
                sb.append(str);
                sb.append(": TAG_CLICKED_NOTIFICATION set to ");
                sb.append(z);
                Log.d("HeadsUpUtil", sb.toString());
            }
        }
        view.setTag(R.id.is_clicked_heads_up_tag, z ? Boolean.TRUE : null);
    }
}
