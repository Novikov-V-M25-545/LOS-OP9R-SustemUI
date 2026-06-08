package com.android.systemui.statusbar.notification.row.shared;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class IconData {
    public static final Companion Companion = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BitmapIcon extends IconData {
        public final boolean isAdaptive;
        public final Bitmap sourceBitmap;
        public final IconTint tint;

        public BitmapIcon(Bitmap bitmap, boolean z, IconTint iconTint) {
            this.sourceBitmap = bitmap;
            this.isAdaptive = z;
            this.tint = iconTint;
        }

        public final boolean equals(Object obj) {
            if (obj != null) {
                if (!obj.equals(Boolean.valueOf(obj == this))) {
                    if (obj instanceof BitmapIcon) {
                        BitmapIcon bitmapIcon = (BitmapIcon) obj;
                        if (bitmapIcon.isAdaptive != this.isAdaptive || !Intrinsics.areEqual(bitmapIcon.tint, this.tint) || !bitmapIcon.sourceBitmap.sameAs(this.sourceBitmap)) {
                        }
                    }
                }
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m((this.sourceBitmap.getHeight() + (this.sourceBitmap.getWidth() * 31)) * 31, 31, this.isAdaptive);
            IconTint iconTint = this.tint;
            return iM + (iconTint != null ? iconTint.hashCode() : 0);
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public final Icon toIcon() {
            Icon iconCreateWithAdaptiveBitmap = this.isAdaptive ? Icon.createWithAdaptiveBitmap(this.sourceBitmap) : Icon.createWithBitmap(this.sourceBitmap);
            iconCreateWithAdaptiveBitmap.getClass();
            Companion.access$withTint(iconCreateWithAdaptiveBitmap, this.tint);
            return iconCreateWithAdaptiveBitmap;
        }

        public final String toString() {
            return "BitmapIcon(sourceBitmap=" + this.sourceBitmap + ", isAdaptive=" + this.isAdaptive + ", tint=" + this.tint + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$withTint(Icon icon, IconTint iconTint) {
            if (iconTint != null) {
                icon.setTintList(iconTint.tintList);
                icon.setTintBlendMode(iconTint.blendMode);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DataIcon extends IconData {
        public byte[] data;
        public IconTint tint;

        public final boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj.equals(Boolean.valueOf(obj == this))) {
                return true;
            }
            if (!(obj instanceof DataIcon)) {
                return false;
            }
            DataIcon dataIcon = (DataIcon) obj;
            return Arrays.equals(dataIcon.data, this.data) && Intrinsics.areEqual(dataIcon.tint, this.tint);
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.data) * 31;
            IconTint iconTint = this.tint;
            return iHashCode + (iconTint != null ? iconTint.hashCode() : 0);
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public final Icon toIcon() {
            byte[] bArr = this.data;
            Icon iconCreateWithData = Icon.createWithData(bArr, 0, bArr.length);
            Companion.access$withTint(iconCreateWithData, this.tint);
            return iconCreateWithData;
        }

        public final String toString() {
            byte[] bArr = this.data;
            int length = bArr.length;
            int iHashCode = Arrays.hashCode(bArr);
            IconTint iconTint = this.tint;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(length, iHashCode, "DataIcon(data.size=", ", data.hashCode=", ", tint=");
            sbM.append(iconTint);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResourceIcon extends IconData {
        public String packageName;
        public int resId;
        public IconTint tint;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResourceIcon)) {
                return false;
            }
            ResourceIcon resourceIcon = (ResourceIcon) obj;
            return Intrinsics.areEqual(this.packageName, resourceIcon.packageName) && this.resId == resourceIcon.resId && Intrinsics.areEqual(this.tint, resourceIcon.tint);
        }

        public final int hashCode() {
            int iM = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.resId, this.packageName.hashCode() * 31, 31);
            IconTint iconTint = this.tint;
            return iM + (iconTint == null ? 0 : iconTint.hashCode());
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public final Icon toIcon() {
            Icon iconCreateWithResource = Icon.createWithResource(this.packageName, this.resId);
            Companion.access$withTint(iconCreateWithResource, this.tint);
            return iconCreateWithResource;
        }

        public final String toString() {
            String str = this.packageName;
            int i = this.resId;
            IconTint iconTint = this.tint;
            StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "ResourceIcon(packageName=", str, ", resId=", ", tint=");
            sbM791m.append(iconTint);
            sbM791m.append(")");
            return sbM791m.toString();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UriIcon extends IconData {
        public final boolean isAdaptive;
        public final IconTint tint;
        public final Uri uri;

        public UriIcon(Uri uri, boolean z, IconTint iconTint) {
            this.uri = uri;
            this.isAdaptive = z;
            this.tint = iconTint;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UriIcon)) {
                return false;
            }
            UriIcon uriIcon = (UriIcon) obj;
            return Intrinsics.areEqual(this.uri, uriIcon.uri) && this.isAdaptive == uriIcon.isAdaptive && Intrinsics.areEqual(this.tint, uriIcon.tint);
        }

        public final int hashCode() {
            int iM = TransitionData$$ExternalSyntheticOutline0.m(this.uri.hashCode() * 31, 31, this.isAdaptive);
            IconTint iconTint = this.tint;
            return iM + (iconTint == null ? 0 : iconTint.hashCode());
        }

        @Override // com.android.systemui.statusbar.notification.row.shared.IconData
        public final Icon toIcon() {
            Icon iconCreateWithAdaptiveBitmapContentUri = this.isAdaptive ? Icon.createWithAdaptiveBitmapContentUri(this.uri) : Icon.createWithContentUri(this.uri);
            iconCreateWithAdaptiveBitmapContentUri.getClass();
            Companion.access$withTint(iconCreateWithAdaptiveBitmapContentUri, this.tint);
            return iconCreateWithAdaptiveBitmapContentUri;
        }

        public final String toString() {
            return "UriIcon(uri=" + this.uri + ", isAdaptive=" + this.isAdaptive + ", tint=" + this.tint + ")";
        }
    }

    public abstract Icon toIcon();
}
