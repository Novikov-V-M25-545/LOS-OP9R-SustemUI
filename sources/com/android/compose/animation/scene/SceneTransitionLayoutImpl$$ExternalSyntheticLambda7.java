package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.ContentEffects;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SceneTransitionLayoutImpl$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneTransitionLayoutImpl f$0;

    public /* synthetic */ SceneTransitionLayoutImpl$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.f$0;
        ContentKey contentKey = (ContentKey) obj;
        switch (i) {
            case 0:
                return ((ContentEffects) sceneTransitionLayoutImpl.content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKey).horizontalEffects$delegate.getValue()).gestureEffect;
            default:
                return ((ContentEffects) sceneTransitionLayoutImpl.content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKey).verticalEffects$delegate.getValue()).gestureEffect;
        }
    }
}
