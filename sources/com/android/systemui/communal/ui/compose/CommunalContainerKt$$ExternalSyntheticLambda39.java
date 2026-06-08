package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.SwipeDirection;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColorsImpl;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda39 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ CommunalViewModel f$2;
    public /* synthetic */ CommunalColorsImpl f$3;
    public /* synthetic */ CommunalContent f$4;
    public /* synthetic */ AmbientStatusBarSection f$5;
    public /* synthetic */ MutableState f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map mapEmptyMap;
        MutableState mutableState = this.f$0;
        MutableState mutableState2 = this.f$1;
        CommunalViewModel communalViewModel = this.f$2;
        CommunalColorsImpl communalColorsImpl = this.f$3;
        CommunalContent communalContent = this.f$4;
        AmbientStatusBarSection ambientStatusBarSection = this.f$5;
        MutableState mutableState3 = this.f$6;
        SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
        SceneKey sceneKey = CommunalScenes.Blank;
        if (((Boolean) mutableState.getValue()).booleanValue()) {
            Swipe.Companion companion = Swipe.Companion;
            Pair pair = new Pair(new Swipe(SwipeDirection.Start, 1, Edge.End), UserActionResult.Companion.invoke$default(CommunalScenes.Communal, CommunalTransitionKeys.Swipe, 4));
            mapEmptyMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey, mapEmptyMap, ComposableSingletons$CommunalContainerKt.lambda$527296330, 12);
        SceneKey sceneKey2 = CommunalScenes.Communal;
        Map mapMapOf = MapsKt.mapOf(new Pair(Swipe.End, UserActionResult.Companion.invoke$default(sceneKey, ((Boolean) mutableState2.getValue()).booleanValue() ? CommunalTransitionKeys.SwipeInLandscape : CommunalTransitionKeys.Swipe, 4)), new Pair(Swipe.Up, UserActionResult.Companion.invoke$default(sceneKey, CommunalTransitionKeys.SwipeUp, 4)));
        CommunalContainerKt$$ExternalSyntheticLambda41 communalContainerKt$$ExternalSyntheticLambda41 = new CommunalContainerKt$$ExternalSyntheticLambda41();
        communalContainerKt$$ExternalSyntheticLambda41.f$0 = communalViewModel;
        communalContainerKt$$ExternalSyntheticLambda41.f$1 = communalColorsImpl;
        communalContainerKt$$ExternalSyntheticLambda41.f$2 = communalContent;
        communalContainerKt$$ExternalSyntheticLambda41.f$3 = ambientStatusBarSection;
        communalContainerKt$$ExternalSyntheticLambda41.f$4 = mutableState3;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey2, mapMapOf, ComposableLambdaKt.composableLambdaInstance(-641980941, true, communalContainerKt$$ExternalSyntheticLambda41), 12);
        return Unit.INSTANCE;
    }
}
