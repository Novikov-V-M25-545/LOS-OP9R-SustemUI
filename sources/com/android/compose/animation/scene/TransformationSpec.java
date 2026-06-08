package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpecKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface TransformationSpec {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final TransformationSpecImpl Empty = new TransformationSpecImpl(AnimationSpecKt.snap$default(), null, EmptyList.INSTANCE);
        public static final TransformationSpec$Companion$$ExternalSyntheticLambda0 EmptyProvider = new TransformationSpec$Companion$$ExternalSyntheticLambda0();
    }
}
