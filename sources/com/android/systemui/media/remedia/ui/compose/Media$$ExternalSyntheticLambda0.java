package com.android.systemui.media.remedia.ui.compose;

import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.systemui.media.remedia.ui.compose.Media;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Media$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Media$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                SceneKey sceneKey = Media.Scenes.Default;
                SceneKey sceneKey2 = Media.Scenes.Compact;
                int i2 = 1;
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, sceneKey, sceneKey2, null, null, null, new Media$$ExternalSyntheticLambda0(i2), 60);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, sceneKey, Media.Scenes.Large, null, null, null, new Media$$ExternalSyntheticLambda0(i2), 60);
                SceneKey sceneKey3 = Media.Scenes.Compressed;
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, sceneKey, sceneKey3, null, null, null, new Media$$ExternalSyntheticLambda0(2), 60);
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, sceneKey2, sceneKey3, null, null, null, new Media$$ExternalSyntheticLambda0(3), 60);
                break;
            case 1:
                SceneTransitions sceneTransitions = Media.Transitions;
                break;
            case 2:
                ((TransitionBuilderImpl) obj).fade(Media.Elements.SeekBarSlider);
                break;
            default:
                ((TransitionBuilderImpl) obj).fade(Media.Elements.SeekBarSlider);
                break;
        }
        return unit;
    }
}
