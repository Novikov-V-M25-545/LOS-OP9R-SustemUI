package com.android.systemui.statusbar.notification.row.shared;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageModelProvider$IdentityImageTransform extends ImageModelProvider$ImageTransform {
    public static final ImageModelProvider$IdentityImageTransform INSTANCE = new ImageModelProvider$IdentityImageTransform("Identity");

    @Override // com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform
    public final Drawable transformDrawable(Drawable drawable) {
        return drawable;
    }
}
