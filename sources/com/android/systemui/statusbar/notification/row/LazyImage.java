package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ImageResult;
import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageSizeClass;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LazyImage {
    public IconData icon;
    public ImageResult result;
    public ImageModelProvider$ImageSizeClass sizeClass;
    public ImageModelProvider$ImageTransform transform;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyImage)) {
            return false;
        }
        LazyImage lazyImage = (LazyImage) obj;
        return Intrinsics.areEqual(this.icon, lazyImage.icon) && this.sizeClass == lazyImage.sizeClass && Intrinsics.areEqual(this.transform, lazyImage.transform) && Intrinsics.areEqual(this.result, lazyImage.result);
    }

    public final Drawable getDrawable() {
        ImageResult imageResult = this.result;
        ImageResult.Image image = imageResult instanceof ImageResult.Image ? (ImageResult.Image) imageResult : null;
        if (image != null) {
            return image.drawable;
        }
        return null;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.sizeClass.hashCode() + (this.icon.hashCode() * 31)) * 31, this.transform.key, 31);
        ImageResult imageResult = this.result;
        return iM + (imageResult == null ? 0 : imageResult.hashCode());
    }

    public final String toString() {
        return "LazyImage(icon=" + this.icon + ", sizeClass=" + this.sizeClass + ", transform=" + this.transform + ", result=" + this.result + ")";
    }
}
