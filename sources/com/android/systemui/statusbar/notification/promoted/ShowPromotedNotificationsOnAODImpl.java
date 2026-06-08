package com.android.systemui.statusbar.notification.promoted;

import android.content.Context;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShowPromotedNotificationsOnAODImpl {
    public final boolean isEnabled;

    public ShowPromotedNotificationsOnAODImpl(Context context) {
        this.isEnabled = context.getResources().getBoolean(R.bool.config_showPromotedNotificationsOnAOD);
    }
}
