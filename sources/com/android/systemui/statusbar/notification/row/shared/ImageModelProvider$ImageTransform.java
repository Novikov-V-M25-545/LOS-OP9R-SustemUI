package com.android.systemui.statusbar.notification.row.shared;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageModelProvider$ImageTransform {
    public final String key;

    public ImageModelProvider$ImageTransform(String str) {
        this.key = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ImageModelProvider$ImageTransform)) {
            return false;
        }
        return Intrinsics.areEqual(this.key, ((ImageModelProvider$ImageTransform) obj).key);
    }

    public final int hashCode() {
        return this.key.hashCode();
    }

    public abstract Drawable transformDrawable(Drawable drawable);
}
