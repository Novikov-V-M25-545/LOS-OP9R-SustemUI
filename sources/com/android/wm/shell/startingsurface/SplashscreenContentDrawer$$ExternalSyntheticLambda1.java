package com.android.wm.shell.startingsurface;

import android.content.res.TypedArray;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashscreenContentDrawer$$ExternalSyntheticLambda1 implements UnaryOperator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TypedArray f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        TypedArray typedArray = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(typedArray.getColor(56, ((Integer) obj).intValue()));
            case 1:
                return typedArray.getDrawable(57);
            case 2:
                return typedArray.getDrawable(59);
            case 3:
                return Integer.valueOf(typedArray.getColor(60, ((Integer) obj).intValue()));
            default:
                return Integer.valueOf(typedArray.getResourceId(47, ((Integer) obj).intValue()));
        }
    }
}
