package com.android.systemui.util;

import android.view.View;
import com.android.systemui.animation.back.BackTransformation;
import com.android.systemui.animation.back.ScalePivotPosition;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ View f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float height;
        View view = this.f$0;
        BackTransformation backTransformation = (BackTransformation) obj;
        if (Math.abs(backTransformation.translateX) <= Float.MAX_VALUE) {
            view.setTranslationX(backTransformation.translateX);
        }
        if (Math.abs(backTransformation.translateY) <= Float.MAX_VALUE) {
            view.setTranslationY(backTransformation.translateY);
        }
        ScalePivotPosition scalePivotPosition = backTransformation.scalePivotPosition;
        if (scalePivotPosition != null) {
            int iOrdinal = scalePivotPosition.ordinal();
            if (iOrdinal != 0 && iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            int width = view.getWidth();
            float f = width / 2.0f;
            int iOrdinal2 = scalePivotPosition.ordinal();
            if (iOrdinal2 == 0) {
                height = view.getHeight() / 2.0f;
            } else {
                if (iOrdinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                height = view.getHeight();
            }
            view.setPivotX(f);
            view.setPivotY(height);
        }
        if (Math.abs(backTransformation.scale) <= Float.MAX_VALUE) {
            view.setScaleX(backTransformation.scale);
            view.setScaleY(backTransformation.scale);
        }
        return Unit.INSTANCE;
    }
}
