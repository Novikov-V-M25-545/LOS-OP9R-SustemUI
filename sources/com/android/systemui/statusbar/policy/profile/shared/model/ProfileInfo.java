package com.android.systemui.statusbar.policy.profile.shared.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileInfo {
    public String contentDescription;
    public int iconResId;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInfo)) {
            return false;
        }
        ProfileInfo profileInfo = (ProfileInfo) obj;
        return this.userId == profileInfo.userId && this.iconResId == profileInfo.iconResId && Intrinsics.areEqual(this.contentDescription, profileInfo.contentDescription);
    }

    public final int hashCode() {
        int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconResId, Integer.hashCode(this.userId) * 31, 31);
        String str = this.contentDescription;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int i = this.userId;
        int i2 = this.iconResId;
        return MediaType$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "ProfileInfo(userId=", ", iconResId=", ", contentDescription="), this.contentDescription, ")");
    }
}
