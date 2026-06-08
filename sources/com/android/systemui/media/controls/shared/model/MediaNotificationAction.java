package com.android.systemui.media.controls.shared.model;

import android.app.PendingIntent;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaNotificationAction {
    public PendingIntent actionIntent;
    public CharSequence contentDescription;
    public Drawable icon;
    public boolean isAuthenticationRequired;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaNotificationAction)) {
            return false;
        }
        MediaNotificationAction mediaNotificationAction = (MediaNotificationAction) obj;
        return this.isAuthenticationRequired == mediaNotificationAction.isAuthenticationRequired && Intrinsics.areEqual(this.actionIntent, mediaNotificationAction.actionIntent) && Intrinsics.areEqual(this.icon, mediaNotificationAction.icon) && Intrinsics.areEqual(this.contentDescription, mediaNotificationAction.contentDescription);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAuthenticationRequired) * 31;
        PendingIntent pendingIntent = this.actionIntent;
        int iHashCode2 = (iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 31;
        Drawable drawable = this.icon;
        int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        CharSequence charSequence = this.contentDescription;
        return iHashCode3 + (charSequence != null ? charSequence.hashCode() : 0);
    }

    public final String toString() {
        return "MediaNotificationAction(isAuthenticationRequired=" + this.isAuthenticationRequired + ", actionIntent=" + this.actionIntent + ", icon=" + this.icon + ", contentDescription=" + ((Object) this.contentDescription) + ")";
    }
}
