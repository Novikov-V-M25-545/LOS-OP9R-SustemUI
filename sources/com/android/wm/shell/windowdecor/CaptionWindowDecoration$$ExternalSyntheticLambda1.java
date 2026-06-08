package com.android.wm.shell.windowdecor;

import android.content.Context;
import com.android.wm.shell.R;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CaptionWindowDecoration$$ExternalSyntheticLambda1 implements BiFunction {
    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return Integer.valueOf(WindowDecoration.loadDimensionPixelSize(R.dimen.freeform_decor_caption_height, ((Context) obj).getResources()));
    }
}
