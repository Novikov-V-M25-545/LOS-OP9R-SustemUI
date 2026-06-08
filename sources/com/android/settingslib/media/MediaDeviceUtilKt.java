package com.android.settingslib.media;

import com.android.app.viewcapture.data.ViewNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MediaDeviceUtilKt {
    public static final boolean isPhoneMediaDevice(int i) {
        if (i == 2 || i == 3 || i == 4 || i == 5 || i == 6 || i == 19 || i == 22 || i == 29) {
            return true;
        }
        switch (i) {
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return true;
            default:
                return false;
        }
    }
}
