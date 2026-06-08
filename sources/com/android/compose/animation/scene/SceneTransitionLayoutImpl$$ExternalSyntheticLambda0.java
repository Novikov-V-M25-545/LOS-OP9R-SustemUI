package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneTransitionLayoutImpl f$0;

    public /* synthetic */ SceneTransitionLayoutImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                sceneTransitionLayoutImpl.Scenes(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                sceneTransitionLayoutImpl.BackHandler(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 2:
                sceneTransitionLayoutImpl.Overlays(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                sceneTransitionLayoutImpl.Overlays(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
