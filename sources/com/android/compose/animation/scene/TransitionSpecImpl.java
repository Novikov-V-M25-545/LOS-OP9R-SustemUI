package com.android.compose.animation.scene;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionSpecImpl {
    public final Integer cuj;
    public final ContentKey from;
    public final TransitionKey key;
    public final Function1 previewTransformationSpec;
    public final Function1 reversePreviewTransformationSpec;
    public final ContentKey to;
    public final Function1 transformationSpec;

    public TransitionSpecImpl(TransitionKey transitionKey, ContentKey contentKey, ContentKey contentKey2, Integer num, Function1 function1, Function1 function12, Function1 function13) {
        this.key = transitionKey;
        this.from = contentKey;
        this.to = contentKey2;
        this.cuj = num;
        this.previewTransformationSpec = function1;
        this.reversePreviewTransformationSpec = function12;
        this.transformationSpec = function13;
    }
}
