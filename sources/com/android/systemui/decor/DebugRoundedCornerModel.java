package com.android.systemui.decor;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DebugRoundedCornerModel {
    public int height;
    public Path path;
    public float scaleX;
    public float scaleY;
    public int width;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugRoundedCornerModel)) {
            return false;
        }
        DebugRoundedCornerModel debugRoundedCornerModel = (DebugRoundedCornerModel) obj;
        return Intrinsics.areEqual(this.path, debugRoundedCornerModel.path) && this.width == debugRoundedCornerModel.width && this.height == debugRoundedCornerModel.height && Float.compare(this.scaleX, debugRoundedCornerModel.scaleX) == 0 && Float.compare(this.scaleY, debugRoundedCornerModel.scaleY) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.scaleY) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.height, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.width, this.path.hashCode() * 31, 31), 31), this.scaleX, 31);
    }

    public final PathDrawable toPathDrawable(Paint paint) {
        Path path = this.path;
        int i = this.width;
        int i2 = this.height;
        float f = this.scaleX;
        float f2 = this.scaleY;
        PathDrawable pathDrawable = new PathDrawable();
        pathDrawable.path = path;
        pathDrawable.width = i;
        pathDrawable.height = i2;
        pathDrawable.scaleX = f;
        pathDrawable.scaleY = f2;
        pathDrawable.paint = paint;
        VarHandle.storeStoreFence();
        return pathDrawable;
    }

    public final String toString() {
        Path path = this.path;
        int i = this.width;
        int i2 = this.height;
        float f = this.scaleX;
        float f2 = this.scaleY;
        StringBuilder sb = new StringBuilder("DebugRoundedCornerModel(path=");
        sb.append(path);
        sb.append(", width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        sb.append(", scaleX=");
        sb.append(f);
        sb.append(", scaleY=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(sb, f2, ")");
    }
}
