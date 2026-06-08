package com.android.systemui.statusbar.notification.logging;

import com.android.app.viewcapture.data.ViewNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationPanelLoggerImpl {
    public static int toNotificationSection(int i) {
        switch (i) {
            case 1:
                return 2;
            case 2:
                return 1;
            case 3:
                return 6;
            case 4:
            case 7:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 8:
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
            default:
                return 0;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return 10;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return 11;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return 12;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return 13;
        }
    }
}
