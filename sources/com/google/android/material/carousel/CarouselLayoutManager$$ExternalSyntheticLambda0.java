package com.google.android.material.carousel;

import android.view.View;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CarouselLayoutManager$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ CarouselLayoutManager f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        CarouselLayoutManager carouselLayoutManager = this.f$0;
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        CarouselLayoutManager$$ExternalSyntheticLambda1 carouselLayoutManager$$ExternalSyntheticLambda1 = new CarouselLayoutManager$$ExternalSyntheticLambda1();
        carouselLayoutManager$$ExternalSyntheticLambda1.f$0 = carouselLayoutManager;
        VarHandle.storeStoreFence();
        view.post(carouselLayoutManager$$ExternalSyntheticLambda1);
    }
}
