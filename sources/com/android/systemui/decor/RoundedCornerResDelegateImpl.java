package com.android.systemui.decor;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.DisplayUtils;
import android.util.Size;
import android.view.RoundedCorners;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedCornerResDelegateImpl implements RoundedCornerResDelegate, Dumpable {
    public Drawable bottomRoundedDrawable;
    public Size bottomRoundedSize;
    public String displayUniqueId;
    public boolean hasBottom;
    public boolean hasTop;
    public float physicalPixelDisplaySizeRatio;
    public int reloadToken;
    public Resources res;
    public Drawable topRoundedDrawable;
    public Size topRoundedSize;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("RoundedCornerResDelegate state:");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  hasTop=", this.hasTop);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  hasBottom=", this.hasBottom);
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m(this.topRoundedSize.getWidth(), this.topRoundedSize.getHeight(), "  topRoundedSize(w,h)=(", ",", ")"));
        printWriter.println(MutableVectorKt$$ExternalSyntheticOutline0.m(this.bottomRoundedSize.getWidth(), this.bottomRoundedSize.getHeight(), "  bottomRoundedSize(w,h)=(", ",", ")"));
        printWriter.println("  physicalPixelDisplaySizeRatio=" + this.physicalPixelDisplaySizeRatio);
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final Drawable getBottomRoundedDrawable() {
        return this.bottomRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final Size getBottomRoundedSize() {
        return this.bottomRoundedSize;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final boolean getHasBottom() {
        return this.hasBottom;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final boolean getHasTop() {
        return this.hasTop;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final Drawable getTopRoundedDrawable() {
        return this.topRoundedDrawable;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final Size getTopRoundedSize() {
        return this.topRoundedSize;
    }

    public final void reloadMeasures() {
        Drawable drawable = this.topRoundedDrawable;
        if (drawable != null) {
            this.topRoundedSize = new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        Drawable drawable2 = this.bottomRoundedDrawable;
        if (drawable2 != null) {
            this.bottomRoundedSize = new Size(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        }
        if (this.physicalPixelDisplaySizeRatio == 1.0f) {
            return;
        }
        if (this.topRoundedSize.getWidth() != 0) {
            this.topRoundedSize = new Size((int) ((this.physicalPixelDisplaySizeRatio * this.topRoundedSize.getWidth()) + 0.5f), (int) ((this.physicalPixelDisplaySizeRatio * this.topRoundedSize.getHeight()) + 0.5f));
        }
        if (this.bottomRoundedSize.getWidth() != 0) {
            this.bottomRoundedSize = new Size((int) ((this.physicalPixelDisplaySizeRatio * this.bottomRoundedSize.getWidth()) + 0.5f), (int) ((this.physicalPixelDisplaySizeRatio * this.bottomRoundedSize.getHeight()) + 0.5f));
        }
    }

    public final void reloadRes() {
        int displayUniqueIdConfigIndex = DisplayUtils.getDisplayUniqueIdConfigIndex(this.res, this.displayUniqueId);
        boolean z = RoundedCorners.getRoundedCornerRadius(this.res, this.displayUniqueId) > 0;
        this.hasTop = z || RoundedCorners.getRoundedCornerTopRadius(this.res, this.displayUniqueId) > 0;
        this.hasBottom = z || RoundedCorners.getRoundedCornerBottomRadius(this.res, this.displayUniqueId) > 0;
        TypedArray typedArrayObtainTypedArray = this.res.obtainTypedArray(R.array.config_roundedCornerTopDrawableArray);
        Drawable drawable = (displayUniqueIdConfigIndex < 0 || displayUniqueIdConfigIndex >= typedArrayObtainTypedArray.length()) ? this.res.getDrawable(R.drawable.rounded_corner_top, null) : typedArrayObtainTypedArray.getDrawable(displayUniqueIdConfigIndex);
        typedArrayObtainTypedArray.recycle();
        this.topRoundedDrawable = drawable;
        TypedArray typedArrayObtainTypedArray2 = this.res.obtainTypedArray(R.array.config_roundedCornerBottomDrawableArray);
        Drawable drawable2 = (displayUniqueIdConfigIndex < 0 || displayUniqueIdConfigIndex >= typedArrayObtainTypedArray2.length()) ? this.res.getDrawable(R.drawable.rounded_corner_bottom, null) : typedArrayObtainTypedArray2.getDrawable(displayUniqueIdConfigIndex);
        typedArrayObtainTypedArray2.recycle();
        this.bottomRoundedDrawable = drawable2;
    }

    @Override // com.android.systemui.decor.RoundedCornerResDelegate
    public final void updateDisplayUniqueId(Integer num, String str) {
        if (Intrinsics.areEqual(this.displayUniqueId, str)) {
            if (num == null || this.reloadToken == num.intValue()) {
                return;
            }
            this.reloadToken = num.intValue();
            reloadMeasures();
            return;
        }
        this.displayUniqueId = str;
        if (num != null) {
            this.reloadToken = num.intValue();
        }
        reloadRes();
        reloadMeasures();
    }
}
