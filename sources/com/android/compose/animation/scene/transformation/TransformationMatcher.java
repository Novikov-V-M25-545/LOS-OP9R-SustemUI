package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.transformation.Transformation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransformationMatcher {
    public final Transformation.Factory factory;
    public final ElementMatcher matcher;
    public final TransformationRange range;

    public TransformationMatcher(ElementMatcher elementMatcher, Transformation.Factory factory, TransformationRange transformationRange) {
        this.matcher = elementMatcher;
        this.factory = factory;
        this.range = transformationRange;
    }
}
