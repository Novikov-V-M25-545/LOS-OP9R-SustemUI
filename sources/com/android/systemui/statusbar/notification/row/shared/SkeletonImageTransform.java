package com.android.systemui.statusbar.notification.row.shared;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.internal.util.ContrastColorUtil;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SkeletonImageTransform extends ImageModelProvider$ImageTransform {
    public final ContrastColorUtil contrastColorUtil;

    public SkeletonImageTransform(Context context) {
        super("Skeleton");
        this.contrastColorUtil = ContrastColorUtil.getInstance(context);
    }

    @Override // com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform
    public final Drawable transformDrawable(Drawable drawable) {
        Drawable drawableMutate;
        if (!this.contrastColorUtil.isGrayscaleIcon(drawable)) {
            drawable = null;
        }
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            return null;
        }
        drawableMutate.setTint(-1);
        return drawableMutate;
    }
}
