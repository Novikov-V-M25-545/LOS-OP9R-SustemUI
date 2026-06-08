package com.android.systemui.keyguard.ui.view.layout.sections;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodBurnInLayer$_predrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ AodBurnInLayer this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        AodBurnInLayer aodBurnInLayer = this.this$0;
        aodBurnInLayer.setScaleX$androidx$constraintlayout$helper$widget$Layer(aodBurnInLayer._scaleX);
        AodBurnInLayer aodBurnInLayer2 = this.this$0;
        aodBurnInLayer2.setScaleY$androidx$constraintlayout$helper$widget$Layer(aodBurnInLayer2._scaleY);
        AodBurnInLayer aodBurnInLayer3 = this.this$0;
        aodBurnInLayer3.setTranslationX$androidx$constraintlayout$helper$widget$Layer(aodBurnInLayer3._translationX);
        AodBurnInLayer aodBurnInLayer4 = this.this$0;
        aodBurnInLayer4.setTranslationY$androidx$constraintlayout$helper$widget$Layer(aodBurnInLayer4._translationY);
        return true;
    }
}
