package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.content.Content;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MovableElementKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneTransitionLayoutImpl f$0;
    public /* synthetic */ Content f$1;
    public /* synthetic */ ElementKey f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ MovableElementKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
                Content content = this.f$1;
                ElementKey elementKey = this.f$2;
                Modifier modifier = this.f$3;
                Function3 function3 = this.f$4;
                int i = this.f$5;
                ((Integer) obj2).intValue();
                MovableElementKt.Element(sceneTransitionLayoutImpl, content, elementKey, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                SceneTransitionLayoutImpl sceneTransitionLayoutImpl2 = this.f$0;
                Content content2 = this.f$1;
                ElementKey elementKey2 = this.f$2;
                Modifier modifier2 = this.f$3;
                Function3 function32 = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).intValue();
                MovableElementKt.ElementWithValues(sceneTransitionLayoutImpl2, content2, elementKey2, modifier2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
