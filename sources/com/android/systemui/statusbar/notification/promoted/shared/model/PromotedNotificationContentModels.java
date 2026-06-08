package com.android.systemui.statusbar.notification.promoted.shared.model;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PromotedNotificationContentModels {
    public PromotedNotificationContentModel privateVersion;
    public PromotedNotificationContentModel publicVersion;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotedNotificationContentModels)) {
            return false;
        }
        PromotedNotificationContentModels promotedNotificationContentModels = (PromotedNotificationContentModels) obj;
        return Intrinsics.areEqual(this.publicVersion, promotedNotificationContentModels.publicVersion) && Intrinsics.areEqual(this.privateVersion, promotedNotificationContentModels.privateVersion);
    }

    public final int hashCode() {
        return this.privateVersion.hashCode() + (this.publicVersion.hashCode() * 31);
    }

    public final String toRedactedString() {
        PromotedNotificationContentModel promotedNotificationContentModel = this.privateVersion;
        PromotedNotificationContentModel promotedNotificationContentModel2 = this.publicVersion;
        String redactedString = promotedNotificationContentModel == promotedNotificationContentModel2 ? "==privateVersion" : null;
        if (redactedString == null) {
            redactedString = promotedNotificationContentModel2.toRedactedString();
        }
        return MotionLayout$$ExternalSyntheticOutline0.m("PromotedNotificationContentModels(privateVersion=", promotedNotificationContentModel.toRedactedString(), ", publicVersion=", redactedString, ")");
    }

    public final String toString() {
        return "PromotedNotificationContentModels(publicVersion=" + this.publicVersion + ", privateVersion=" + this.privateVersion + ")";
    }
}
