package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import com.android.systemui.statusbar.notification.row.ImageResult;
import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RowImageInflaterImpl implements RowImageInflater {
    public ImageModelIndex previousIndex;
    public List providedImages;
    public boolean reinflating;
    public boolean wasUsed;

    public static ImageResult load(LazyImage lazyImage, Context context) {
        IconData iconData = lazyImage.icon;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "LazyImage.load");
        }
        try {
            ImageModelProvider$ImageTransform imageModelProvider$ImageTransform = lazyImage.transform;
            Drawable drawableLoadDrawable = iconData.toIcon().loadDrawable(context);
            if (drawableLoadDrawable == null) {
                return new ImageResult.Empty("Icon.loadDrawable() returned null for " + iconData);
            }
            Drawable drawableTransformDrawable = imageModelProvider$ImageTransform.transformDrawable(drawableLoadDrawable);
            if (drawableTransformDrawable != null) {
                ImageResult.Image image = new ImageResult.Image();
                image.drawable = drawableTransformDrawable;
                VarHandle.storeStoreFence();
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                return image;
            }
            ImageResult.Empty empty = new ImageResult.Empty("Transform " + imageModelProvider$ImageTransform.key + " returned null");
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            return empty;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.RowImageInflater
    public final ImageModelIndex getNewImageIndex() {
        if (!this.wasUsed) {
            return this.previousIndex;
        }
        List list = this.providedImages;
        ImageModelIndex imageModelIndex = new ImageModelIndex();
        imageModelIndex.images = new ArrayList(list);
        VarHandle.storeStoreFence();
        return imageModelIndex;
    }

    @Override // com.android.systemui.statusbar.notification.row.RowImageInflater
    public final void loadImagesSynchronously(Context context) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "RowImageInflater.loadImageDrawablesSync");
        }
        try {
            for (LazyImage lazyImage : this.providedImages) {
                if (lazyImage.result == null) {
                    lazyImage.result = load(lazyImage, context);
                }
            }
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
