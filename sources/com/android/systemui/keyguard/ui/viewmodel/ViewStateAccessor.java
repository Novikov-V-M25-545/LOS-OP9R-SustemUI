package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewStateAccessor {
    public final Function0 alpha;
    public final ViewStateAccessor$$ExternalSyntheticLambda0 translationX;
    public final ViewStateAccessor$$ExternalSyntheticLambda0 translationY;

    public ViewStateAccessor(Function0 function0) {
        ViewStateAccessor$$ExternalSyntheticLambda0 viewStateAccessor$$ExternalSyntheticLambda0 = new ViewStateAccessor$$ExternalSyntheticLambda0();
        ViewStateAccessor$$ExternalSyntheticLambda0 viewStateAccessor$$ExternalSyntheticLambda02 = new ViewStateAccessor$$ExternalSyntheticLambda0();
        this.alpha = function0;
        this.translationY = viewStateAccessor$$ExternalSyntheticLambda0;
        this.translationX = viewStateAccessor$$ExternalSyntheticLambda02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewStateAccessor)) {
            return false;
        }
        ViewStateAccessor viewStateAccessor = (ViewStateAccessor) obj;
        return this.alpha.equals(viewStateAccessor.alpha) && this.translationY.equals(viewStateAccessor.translationY) && this.translationX.equals(viewStateAccessor.translationX);
    }

    public final int hashCode() {
        return this.translationX.hashCode() + ((this.translationY.hashCode() + (this.alpha.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ViewStateAccessor(alpha=" + this.alpha + ", translationY=" + this.translationY + ", translationX=" + this.translationX + ")";
    }
}
