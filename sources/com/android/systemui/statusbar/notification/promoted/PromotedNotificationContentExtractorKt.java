package com.android.systemui.statusbar.notification.promoted;

import android.app.Notification;
import android.os.Bundle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PromotedNotificationContentExtractorKt {
    public static final CharSequence access$getCharSequenceExtraUnlessEmpty(Notification notification, String str) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence(str)) == null || charSequence.length() == 0) {
            return null;
        }
        return charSequence;
    }

    public static final String access$getStringExtraUnlessEmpty(Notification notification) {
        String string;
        Bundle bundle = notification.extras;
        if (bundle == null || (string = bundle.getString("android.subText")) == null || string.length() == 0) {
            return null;
        }
        return string;
    }
}
