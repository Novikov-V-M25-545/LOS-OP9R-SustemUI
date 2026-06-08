package com.android.systemui.communal.util;

import android.content.ComponentName;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetPickerIntentUtils$WidgetExtra {
    public ComponentName componentName;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetPickerIntentUtils$WidgetExtra)) {
            return false;
        }
        WidgetPickerIntentUtils$WidgetExtra widgetPickerIntentUtils$WidgetExtra = (WidgetPickerIntentUtils$WidgetExtra) obj;
        return Intrinsics.areEqual(this.componentName, widgetPickerIntentUtils$WidgetExtra.componentName) && Intrinsics.areEqual(this.user, widgetPickerIntentUtils$WidgetExtra.user);
    }

    public final int hashCode() {
        ComponentName componentName = this.componentName;
        int iHashCode = (componentName == null ? 0 : componentName.hashCode()) * 31;
        UserHandle userHandle = this.user;
        return iHashCode + (userHandle != null ? userHandle.hashCode() : 0);
    }

    public final String toString() {
        return "WidgetExtra(componentName=" + this.componentName + ", user=" + this.user + ")";
    }
}
