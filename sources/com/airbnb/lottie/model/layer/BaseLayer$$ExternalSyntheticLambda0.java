package com.airbnb.lottie.model.layer;

import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BaseLayer$$ExternalSyntheticLambda0 implements BaseKeyframeAnimation.AnimationListener {
    public /* synthetic */ BaseLayer f$0;

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        BaseLayer baseLayer = this.f$0;
        boolean z = baseLayer.inOutAnimation.getFloatValue() == 1.0f;
        if (z != baseLayer.visible) {
            baseLayer.visible = z;
            baseLayer.lottieDrawable.invalidateSelf();
        }
    }
}
