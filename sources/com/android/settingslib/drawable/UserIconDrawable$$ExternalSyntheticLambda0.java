package com.android.settingslib.drawable;

import android.R;
import android.content.Context;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UserIconDrawable$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ Context f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        Context context = this.f$0;
        return context.getResources().getDrawableForDensity(R.drawable.ic_dialog_close_pressed_holo, context.getResources().getDisplayMetrics().densityDpi, context.getTheme());
    }
}
