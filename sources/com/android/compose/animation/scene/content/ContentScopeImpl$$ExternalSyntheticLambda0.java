package com.android.compose.animation.scene.content;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.SceneTransitionLayoutState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContentScopeImpl$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScopeImpl f$0;
    public /* synthetic */ SceneTransitionLayoutState f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContentScopeImpl contentScopeImpl = this.f$0;
                SceneTransitionLayoutState sceneTransitionLayoutState = this.f$1;
                Modifier modifier = this.f$2;
                Function1 function1 = this.f$4;
                int i = this.f$5;
                ((Integer) obj2).getClass();
                contentScopeImpl.NestedSceneTransitionLayoutForTesting(sceneTransitionLayoutState, modifier, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ContentScopeImpl contentScopeImpl2 = this.f$0;
                SceneTransitionLayoutState sceneTransitionLayoutState2 = this.f$1;
                Modifier modifier2 = this.f$2;
                Function1 function12 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).intValue();
                contentScopeImpl2.NestedSceneTransitionLayout(sceneTransitionLayoutState2, modifier2, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
