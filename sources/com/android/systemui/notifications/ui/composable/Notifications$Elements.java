package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.LowestZIndexContentPicker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Notifications$Elements {
    public static final ElementKey HeadsUpNotificationPlaceholder;
    public static final ElementKey NotificationScrim = null;
    public static final ElementKey NotificationStackPlaceholder;

    static {
        new ElementKey("NotificationScrim", null, null, false, 14, null);
        NotificationStackPlaceholder = new ElementKey("NotificationStackPlaceholder", null, null, false, 14, null);
        HeadsUpNotificationPlaceholder = new ElementKey("HeadsUpNotificationPlaceholder", null, LowestZIndexContentPicker.INSTANCE, false, 10, null);
    }
}
