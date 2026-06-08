package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileContentDescription$Cellular {
    public final int levelDescriptionRes;
    public final String networkName;

    public MobileContentDescription$Cellular(String str, int i) {
        this.networkName = str;
        this.levelDescriptionRes = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileContentDescription$Cellular)) {
            return false;
        }
        MobileContentDescription$Cellular mobileContentDescription$Cellular = (MobileContentDescription$Cellular) obj;
        return Intrinsics.areEqual(this.networkName, mobileContentDescription$Cellular.networkName) && this.levelDescriptionRes == mobileContentDescription$Cellular.levelDescriptionRes;
    }

    public final int hashCode() {
        return Integer.hashCode(this.levelDescriptionRes) + (this.networkName.hashCode() * 31);
    }

    public final String loadContentDescription(Context context) {
        return context.getString(R.string.accessibility_phone_string_format, this.networkName, context.getString(this.levelDescriptionRes));
    }

    public final String toString() {
        return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(this.levelDescriptionRes, "Cellular(networkName=", this.networkName, ", levelDescriptionRes=", ")");
    }
}
