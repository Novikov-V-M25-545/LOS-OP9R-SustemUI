package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutImpl$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        Modifier modifier = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        sceneTransitionLayoutImpl.Content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
