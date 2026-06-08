package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import com.android.launcher3.icons.ShapeRenderer;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IconShape {
    public static final IconShape EMPTY;
    public final Path path;
    public final int pathSize;
    public final Bitmap shadowLayer;
    public final ShapeRenderer shapeRenderer;

    static {
        AdaptiveIconDrawable adaptiveIconDrawable = new AdaptiveIconDrawable(new ColorDrawable(-1), null);
        adaptiveIconDrawable.setBounds(0, 0, 100, 100);
        Path iconMask = adaptiveIconDrawable.getIconMask();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(-1);
        ShapeRenderer.PathRenderer pathRenderer = new ShapeRenderer.PathRenderer(0);
        pathRenderer.path = iconMask;
        VarHandle.storeStoreFence();
        EMPTY = new IconShape(100, iconMask, bitmapCreateBitmap, pathRenderer);
    }

    public IconShape(int i, Path path, Bitmap bitmap, ShapeRenderer shapeRenderer) {
        this.pathSize = i;
        this.path = path;
        this.shadowLayer = bitmap;
        this.shapeRenderer = shapeRenderer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconShape)) {
            return false;
        }
        IconShape iconShape = (IconShape) obj;
        return this.pathSize == iconShape.pathSize && Intrinsics.areEqual(this.path, iconShape.path) && Intrinsics.areEqual(this.shadowLayer, iconShape.shadowLayer) && Intrinsics.areEqual(this.shapeRenderer, iconShape.shapeRenderer);
    }

    public final int hashCode() {
        return this.shapeRenderer.hashCode() + ((this.shadowLayer.hashCode() + ((this.path.hashCode() + (Integer.hashCode(this.pathSize) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "IconShape(pathSize=" + this.pathSize + ", path=" + this.path + ", shadowLayer=" + this.shadowLayer + ", shapeRenderer=" + this.shapeRenderer + ")";
    }
}
