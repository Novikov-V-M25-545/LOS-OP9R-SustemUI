package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda65 implements Function1 {
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$1;
    public /* synthetic */ MediaKt$rememberAnimatedColorScheme$1$1 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Expandable expandable = this.f$0;
        MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$1;
        MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = this.f$2;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        SceneKey sceneKey = Media.Scenes.Default;
        MediaKt$$ExternalSyntheticLambda66 mediaKt$$ExternalSyntheticLambda66 = new MediaKt$$ExternalSyntheticLambda66(0);
        mediaKt$$ExternalSyntheticLambda66.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda66.f$1 = mediaViewModel$cards$2$1$1;
        mediaKt$$ExternalSyntheticLambda66.f$2 = mediaKt$rememberAnimatedColorScheme$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, null, ComposableLambdaKt.composableLambdaInstance(-1393340548, true, mediaKt$$ExternalSyntheticLambda66), 14);
        SceneKey sceneKey2 = Media.Scenes.Large;
        MediaKt$$ExternalSyntheticLambda66 mediaKt$$ExternalSyntheticLambda662 = new MediaKt$$ExternalSyntheticLambda66(1);
        mediaKt$$ExternalSyntheticLambda662.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda662.f$1 = mediaViewModel$cards$2$1$1;
        mediaKt$$ExternalSyntheticLambda662.f$2 = mediaKt$rememberAnimatedColorScheme$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey2, null, ComposableLambdaKt.composableLambdaInstance(832930163, true, mediaKt$$ExternalSyntheticLambda662), 14);
        SceneKey sceneKey3 = Media.Scenes.Compressed;
        MediaKt$$ExternalSyntheticLambda66 mediaKt$$ExternalSyntheticLambda663 = new MediaKt$$ExternalSyntheticLambda66(2);
        mediaKt$$ExternalSyntheticLambda663.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda663.f$1 = mediaViewModel$cards$2$1$1;
        mediaKt$$ExternalSyntheticLambda663.f$2 = mediaKt$rememberAnimatedColorScheme$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey3, null, ComposableLambdaKt.composableLambdaInstance(457096692, true, mediaKt$$ExternalSyntheticLambda663), 14);
        SceneKey sceneKey4 = Media.Scenes.Compact;
        MediaKt$$ExternalSyntheticLambda1 mediaKt$$ExternalSyntheticLambda1 = new MediaKt$$ExternalSyntheticLambda1(5);
        mediaKt$$ExternalSyntheticLambda1.f$0 = expandable;
        mediaKt$$ExternalSyntheticLambda1.f$1 = mediaViewModel$cards$2$1$1;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey4, null, ComposableLambdaKt.composableLambdaInstance(81263221, true, mediaKt$$ExternalSyntheticLambda1), 14);
        return Unit.INSTANCE;
    }
}
