package com.android.wm.shell.bubbles.storage;

import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleEntity {
    public final int desiredHeight;
    public final int desiredHeightResId;
    public final boolean isDismissable;
    public final String key;
    public final String locus;
    public final String packageName;
    public final String shortcutId;
    public final int taskId;
    public final String title;
    public final int userId;

    public BubbleEntity(int i, String str, String str2, String str3, int i2, int i3, String str4, int i4, String str5, boolean z) {
        this.userId = i;
        this.packageName = str;
        this.shortcutId = str2;
        this.key = str3;
        this.desiredHeight = i2;
        this.desiredHeightResId = i3;
        this.title = str4;
        this.taskId = i4;
        this.locus = str5;
        this.isDismissable = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleEntity)) {
            return false;
        }
        BubbleEntity bubbleEntity = (BubbleEntity) obj;
        return this.userId == bubbleEntity.userId && Intrinsics.areEqual(this.packageName, bubbleEntity.packageName) && Intrinsics.areEqual(this.shortcutId, bubbleEntity.shortcutId) && Intrinsics.areEqual(this.key, bubbleEntity.key) && this.desiredHeight == bubbleEntity.desiredHeight && this.desiredHeightResId == bubbleEntity.desiredHeightResId && Intrinsics.areEqual(this.title, bubbleEntity.title) && this.taskId == bubbleEntity.taskId && Intrinsics.areEqual(this.locus, bubbleEntity.locus) && this.isDismissable == bubbleEntity.isDismissable;
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.desiredHeightResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.desiredHeight, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, this.packageName, 31), this.shortcutId, 31), this.key, 31), 31), 31);
        String str = this.title;
        int iM2 = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, (iM + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.locus;
        return Boolean.hashCode(this.isDismissable) + ((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(this.userId, "BubbleEntity(userId=", ", packageName=", this.packageName, ", shortcutId=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, this.shortcutId, ", key=", this.key, ", desiredHeight=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM, this.desiredHeight, ", desiredHeightResId=", this.desiredHeightResId, ", title=");
        sbM.append(this.title);
        sbM.append(", taskId=");
        sbM.append(this.taskId);
        sbM.append(", locus=");
        sbM.append(this.locus);
        sbM.append(", isDismissable=");
        sbM.append(this.isDismissable);
        sbM.append(")");
        return sbM.toString();
    }
}
