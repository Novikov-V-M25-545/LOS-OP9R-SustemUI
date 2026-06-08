package com.android.systemui.qs.external;

import android.graphics.drawable.Drawable;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomTile$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ Drawable f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        Drawable.ConstantState constantState;
        Drawable drawable = this.f$0;
        if (drawable == null || (constantState = drawable.getConstantState()) == null) {
            return null;
        }
        return new QSTileImpl.DrawableIcon(constantState.newDrawable());
    }
}
