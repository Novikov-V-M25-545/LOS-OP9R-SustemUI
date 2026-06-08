package com.android.systemui.shared.recents.model;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.window.TaskSnapshot;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.DarkIconDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ThumbnailData {
    public final int appearance;
    public final Rect insets;
    public final boolean isRealSnapshot;
    public final boolean isTranslucent;
    public final Rect letterboxInsets;
    public final int orientation;
    public final boolean reducedResolution;
    public final int rotation;
    public final float scale;
    public final long snapshotId;
    public final Bitmap thumbnail;
    public final int windowingMode;

    public ThumbnailData(Bitmap bitmap, int i, int i2, Rect rect, Rect rect2, boolean z, boolean z2, boolean z3, int i3, int i4, float f, long j) {
        this.thumbnail = bitmap;
        this.orientation = i;
        this.rotation = i2;
        this.insets = rect;
        this.letterboxInsets = rect2;
        this.reducedResolution = z;
        this.isRealSnapshot = z2;
        this.isTranslucent = z3;
        this.windowingMode = i3;
        this.appearance = i4;
        this.scale = f;
        this.snapshotId = j;
    }

    public static final ThumbnailData fromSnapshot(TaskSnapshot taskSnapshot) {
        Bitmap bitmapCreateBitmap;
        try {
            bitmapCreateBitmap = taskSnapshot.wrapToBitmap();
        } catch (IllegalArgumentException e) {
            e = e;
            bitmapCreateBitmap = null;
        }
        try {
            taskSnapshot.closeBuffer();
        } catch (IllegalArgumentException e2) {
            e = e2;
            Log.e("ThumbnailData", "Unexpected snapshot without USAGE_GPU_SAMPLED_IMAGE", e);
        }
        if (taskSnapshot.getDensityDpi() > 0 && (bitmapCreateBitmap == null || bitmapCreateBitmap.getDensity() != taskSnapshot.getDensityDpi())) {
            Integer numValueOf = bitmapCreateBitmap != null ? Integer.valueOf(bitmapCreateBitmap.getDensity()) : null;
            Log.d("ThumbnailData", "Updating thumbnail.density from " + numValueOf + " to " + taskSnapshot.getDensityDpi());
            if (bitmapCreateBitmap != null) {
                bitmapCreateBitmap.setDensity(taskSnapshot.getDensityDpi());
            }
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(taskSnapshot.getTaskSize().x, taskSnapshot.getTaskSize().y, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.eraseColor(DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
        }
        return new ThumbnailData(bitmapCreateBitmap, taskSnapshot.getOrientation(), taskSnapshot.getRotation(), new Rect(taskSnapshot.getContentInsets()), new Rect(taskSnapshot.getLetterboxInsets()), taskSnapshot.isLowResolution(), taskSnapshot.isRealSnapshot(), taskSnapshot.isTranslucent(), taskSnapshot.getWindowingMode(), taskSnapshot.getAppearance(), r5.getWidth() / taskSnapshot.getTaskSize().x, taskSnapshot.getId());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbnailData)) {
            return false;
        }
        ThumbnailData thumbnailData = (ThumbnailData) obj;
        return Intrinsics.areEqual(this.thumbnail, thumbnailData.thumbnail) && this.orientation == thumbnailData.orientation && this.rotation == thumbnailData.rotation && Intrinsics.areEqual(this.insets, thumbnailData.insets) && Intrinsics.areEqual(this.letterboxInsets, thumbnailData.letterboxInsets) && this.reducedResolution == thumbnailData.reducedResolution && this.isRealSnapshot == thumbnailData.isRealSnapshot && this.isTranslucent == thumbnailData.isTranslucent && this.windowingMode == thumbnailData.windowingMode && this.appearance == thumbnailData.appearance && Float.compare(this.scale, thumbnailData.scale) == 0 && this.snapshotId == thumbnailData.snapshotId;
    }

    public final int hashCode() {
        Bitmap bitmap = this.thumbnail;
        return Long.hashCode(this.snapshotId) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.appearance, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.windowingMode, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.letterboxInsets.hashCode() + ((this.insets.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.rotation, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.orientation, (bitmap == null ? 0 : bitmap.hashCode()) * 31, 31), 31)) * 31)) * 31, 31, this.reducedResolution), 31, this.isRealSnapshot), 31, this.isTranslucent), 31), 31), this.scale, 31);
    }

    public final String toString() {
        Bitmap bitmap = this.thumbnail;
        Rect rect = this.insets;
        Rect rect2 = this.letterboxInsets;
        StringBuilder sb = new StringBuilder("ThumbnailData(thumbnail=");
        sb.append(bitmap);
        sb.append(", orientation=");
        sb.append(this.orientation);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", insets=");
        sb.append(rect);
        sb.append(", letterboxInsets=");
        sb.append(rect2);
        sb.append(", reducedResolution=");
        sb.append(this.reducedResolution);
        sb.append(", isRealSnapshot=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isTranslucent=", ", windowingMode=", sb, this.isRealSnapshot, this.isTranslucent);
        ViewPager$$ExternalSyntheticOutline0.m(sb, this.windowingMode, ", appearance=", this.appearance, ", scale=");
        sb.append(this.scale);
        sb.append(", snapshotId=");
        sb.append(this.snapshotId);
        sb.append(")");
        return sb.toString();
    }

    public ThumbnailData() {
        this(null, 0, -1, new Rect(), new Rect(), false, true, false, 0, 0, 1.0f, 0L);
    }
}
