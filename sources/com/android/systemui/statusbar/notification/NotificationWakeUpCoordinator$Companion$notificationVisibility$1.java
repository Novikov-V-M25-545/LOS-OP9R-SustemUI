package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationWakeUpCoordinator$Companion$notificationVisibility$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(((NotificationWakeUpCoordinator) obj).linearVisibilityAmount);
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        ((NotificationWakeUpCoordinator) obj).setVisibilityAmount(f);
    }
}
