package com.android.systemui.screenshot;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.UserHandle;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotData {
    public final Bitmap bitmap;
    public final int displayId;
    public final Insets originalInsets;
    public final Rect originalScreenBounds;
    public final int source;
    public final int taskId;
    public final ComponentName topComponent;
    public final int type;
    public final UserHandle userHandle;

    public ScreenshotData(int i, int i2, UserHandle userHandle, ComponentName componentName, int i3, Rect rect, Insets insets, Bitmap bitmap, int i4) {
        this.type = i;
        this.source = i2;
        this.userHandle = userHandle;
        this.topComponent = componentName;
        this.taskId = i3;
        this.originalScreenBounds = rect;
        this.originalInsets = insets;
        this.bitmap = bitmap;
        this.displayId = i4;
    }

    public static ScreenshotData copy$default(ScreenshotData screenshotData, int i, UserHandle userHandle, ComponentName componentName, int i2, Rect rect, Bitmap bitmap, int i3) {
        if ((i3 & 1) != 0) {
            i = screenshotData.type;
        }
        int i4 = screenshotData.source;
        Insets insets = screenshotData.originalInsets;
        int i5 = screenshotData.displayId;
        screenshotData.getClass();
        return new ScreenshotData(i, i4, userHandle, componentName, i2, rect, insets, bitmap, i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotData)) {
            return false;
        }
        ScreenshotData screenshotData = (ScreenshotData) obj;
        return this.type == screenshotData.type && this.source == screenshotData.source && Intrinsics.areEqual(this.userHandle, screenshotData.userHandle) && Intrinsics.areEqual(this.topComponent, screenshotData.topComponent) && this.taskId == screenshotData.taskId && Intrinsics.areEqual(this.originalScreenBounds, screenshotData.originalScreenBounds) && Intrinsics.areEqual(this.originalInsets, screenshotData.originalInsets) && Intrinsics.areEqual(this.bitmap, screenshotData.bitmap) && this.displayId == screenshotData.displayId;
    }

    public final String getPackageNameString() {
        String packageName;
        ComponentName componentName = this.topComponent;
        return (componentName == null || (packageName = componentName.getPackageName()) == null) ? "" : packageName;
    }

    public final int hashCode() {
        int iHashCode = (this.userHandle.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.source, Integer.hashCode(this.type) * 31, 31)) * 31;
        ComponentName componentName = this.topComponent;
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, (iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31, 31);
        Rect rect = this.originalScreenBounds;
        int iHashCode2 = (this.originalInsets.hashCode() + ((iM + (rect == null ? 0 : rect.hashCode())) * 31)) * 31;
        Bitmap bitmap = this.bitmap;
        return Integer.hashCode(this.displayId) + ((iHashCode2 + (bitmap != null ? bitmap.hashCode() : 0)) * 31);
    }

    public final String toString() {
        UserHandle userHandle = this.userHandle;
        ComponentName componentName = this.topComponent;
        Rect rect = this.originalScreenBounds;
        Insets insets = this.originalInsets;
        Bitmap bitmap = this.bitmap;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.type, this.source, "ScreenshotData(type=", ", source=", ", userHandle=");
        sbM.append(userHandle);
        sbM.append(", topComponent=");
        sbM.append(componentName);
        sbM.append(", taskId=");
        sbM.append(this.taskId);
        sbM.append(", originalScreenBounds=");
        sbM.append(rect);
        sbM.append(", originalInsets=");
        sbM.append(insets);
        sbM.append(", bitmap=");
        sbM.append(bitmap);
        sbM.append(", displayId=");
        return FixedIntInsets$$ExternalSyntheticOutline0.m(sbM, this.displayId, ")");
    }
}
