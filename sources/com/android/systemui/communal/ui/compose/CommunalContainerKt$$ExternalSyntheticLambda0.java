package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.app.viewcapture.data.ViewNode;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CommunalContainerKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                SceneKey sceneKey = CommunalScenes.Communal;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey, (28 & 2) != 0 ? null : null, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda9(0));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey, (28 & 2) != 0 ? null : CommunalTransitionKeys.FromOccluded, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(1));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey, (28 & 2) != 0 ? null : CommunalTransitionKeys.FromAod, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(2));
                TransitionKey transitionKey = CommunalTransitionKeys.Swipe;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey, (28 & 2) != 0 ? null : transitionKey, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(3));
                SceneKey sceneKey2 = CommunalScenes.Blank;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey2, (28 & 2) != 0 ? null : null, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(4));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey2, (28 & 2) != 0 ? null : CommunalTransitionKeys.SwipeUp, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(5));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey2, (28 & 2) != 0 ? null : CommunalTransitionKeys.SwipeInLandscape, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(6));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey2, (28 & 2) != 0 ? null : transitionKey, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(7));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey2, (28 & 2) != 0 ? null : CommunalTransitionKeys.ToEditMode, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(8));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, sceneKey, (28 & 2) != 0 ? null : CommunalTransitionKeys.FromEditMode, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(9));
                break;
            case 1:
                TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj;
                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl, 250, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(23), 6);
                break;
            case 2:
                TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl2.spec = AnimationSpecKt.tween$default(Duration.m2664toIntimpl(FromAodTransitionInteractor.TO_GLANCEABLE_HUB_DURATION, DurationUnit.MILLISECONDS), 0, null, 6);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl2, 167, null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(27), 6);
                break;
            case 3:
                TransitionBuilderImpl transitionBuilderImpl3 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl3.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.translate$default(transitionBuilderImpl3, Communal$Elements.Grid, Edge.End);
                transitionBuilderImpl3.distance = CommunalContainerKt$sceneTransitionsV2$1$4$1.INSTANCE;
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl3, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(18), 4);
                break;
            case 4:
                TransitionBuilderImpl transitionBuilderImpl4 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl4.spec = AnimationSpecKt.tween$default(Duration.m2664toIntimpl(FromPrimaryBouncerTransitionInteractor.TO_GONE_DURATION, DurationUnit.MILLISECONDS), 0, null, 6);
                transitionBuilderImpl4.fade(AllElements.INSTANCE);
                break;
            case 5:
                TransitionBuilderImpl transitionBuilderImpl5 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl5.spec = AnimationSpecKt.tween$default(Duration.m2664toIntimpl(FromGlanceableHubTransitionInteractor.TO_LOCKSCREEN_DURATION, DurationUnit.MILLISECONDS), 0, null, 6);
                transitionBuilderImpl5.fade(AllElements.INSTANCE);
                break;
            case 6:
                TransitionBuilderImpl transitionBuilderImpl6 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl6.spec = AnimationSpecKt.tween$default(Duration.m2664toIntimpl(FromGlanceableHubTransitionInteractor.TO_LOCKSCREEN_DURATION, DurationUnit.MILLISECONDS), 0, null, 6);
                TransitionBuilderImpl.translate$default(transitionBuilderImpl6, Communal$Elements.Grid, Edge.End);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl6, null, 167, null, new CommunalContainerKt$$ExternalSyntheticLambda0(19), 5);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl6, 167, 500, null, new CommunalContainerKt$$ExternalSyntheticLambda0(20), 4);
                break;
            case 7:
                TransitionBuilderImpl transitionBuilderImpl7 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl7.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.translate$default(transitionBuilderImpl7, Communal$Elements.Grid, Edge.End);
                break;
            case 8:
                TransitionBuilderImpl transitionBuilderImpl8 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl8.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                transitionBuilderImpl8.fade(AllElements.INSTANCE);
                break;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                TransitionBuilderImpl transitionBuilderImpl9 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl9.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                transitionBuilderImpl9.fade(AllElements.INSTANCE);
                break;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                TransitionBuilderImpl transitionBuilderImpl10 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl10.spec = AnimationSpecKt.tween$default(250, 0, null, 6);
                transitionBuilderImpl10.fade(AllElements.INSTANCE);
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                SceneTransitionsBuilder sceneTransitionsBuilder2 = (SceneTransitionsBuilder) obj;
                SceneKey sceneKey3 = CommunalScenes.Communal;
                TransitionKey transitionKey2 = CommunalTransitionKeys.SimpleFade;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).transition(null, sceneKey3, (28 & 2) != 0 ? null : transitionKey2, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(10));
                SceneKey sceneKey4 = CommunalScenes.Blank;
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).transition(null, sceneKey4, (28 & 2) != 0 ? null : transitionKey2, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(12));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).transition(null, sceneKey3, (28 & 2) != 0 ? null : null, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(13));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).transition(null, sceneKey4, (28 & 2) != 0 ? null : null, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(14));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).transition(null, sceneKey4, (28 & 2) != 0 ? null : CommunalTransitionKeys.ToEditMode, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(15));
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder2).transition(null, sceneKey3, (28 & 2) != 0 ? null : CommunalTransitionKeys.FromEditMode, (28 & 4) != 0 ? null : null, null, new CommunalContainerKt$$ExternalSyntheticLambda0(16));
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                TransitionBuilderImpl transitionBuilderImpl11 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl11.spec = AnimationSpecKt.tween$default(Duration.m2664toIntimpl(FromPrimaryBouncerTransitionInteractor.TO_GONE_DURATION, DurationUnit.MILLISECONDS), 0, null, 6);
                transitionBuilderImpl11.fade(AllElements.INSTANCE);
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                TransitionBuilderImpl transitionBuilderImpl12 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl12.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.translate$default(transitionBuilderImpl12, Communal$Elements.Grid, Edge.End);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl12, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(17), 4);
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                TransitionBuilderImpl transitionBuilderImpl13 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl13.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.translate$default(transitionBuilderImpl13, Communal$Elements.Grid, Edge.End);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl13, null, 167, null, new CommunalContainerKt$$ExternalSyntheticLambda0(25), 5);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl13, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(26), 4);
                break;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                TransitionBuilderImpl transitionBuilderImpl14 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl14.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl14, null, 250, null, new CommunalContainerKt$$ExternalSyntheticLambda0(24), 5);
                transitionBuilderImpl14.fade(Communal$Elements.Scrim);
                break;
            case 16:
                TransitionBuilderImpl transitionBuilderImpl15 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl15.spec = AnimationSpecKt.tween$default(1000, 0, null, 6);
                TransitionBuilderImpl.m842translateVpY3zN4$default(transitionBuilderImpl15, Communal$Elements.Grid, 0.0f, Dimensions.SlideOffsetY, 2);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl15, null, 167, null, new CommunalContainerKt$$ExternalSyntheticLambda0(21), 5);
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl15, 167, 334, null, new CommunalContainerKt$$ExternalSyntheticLambda0(22), 4);
                break;
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                ((TransitionBuilderImpl) obj).fade(AllElements.INSTANCE);
                break;
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                ((TransitionBuilderImpl) obj).fade(Communal$Elements.StatusBar);
                break;
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                TransitionBuilderImpl transitionBuilderImpl16 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl16.fade(Communal$Elements.Grid);
                transitionBuilderImpl16.fade(Communal$Elements.IndicationArea);
                transitionBuilderImpl16.fade(Communal$Elements.LockIcon);
                transitionBuilderImpl16.fade(Communal$Elements.StatusBar);
                break;
            case 20:
                ((TransitionBuilderImpl) obj).fade(Communal$Elements.Scrim);
                break;
            case 21:
                TransitionBuilderImpl transitionBuilderImpl17 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl17.fade(Communal$Elements.IndicationArea);
                transitionBuilderImpl17.fade(Communal$Elements.LockIcon);
                transitionBuilderImpl17.fade(Communal$Elements.Scrim);
                break;
            case 22:
                ((TransitionBuilderImpl) obj).fade(Communal$Elements.Grid);
                break;
            case 23:
                ((TransitionBuilderImpl) obj).fade(AllElements.INSTANCE);
                break;
            case 24:
                TransitionBuilderImpl transitionBuilderImpl18 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl18.fade(Communal$Elements.Grid);
                transitionBuilderImpl18.fade(Communal$Elements.IndicationArea);
                transitionBuilderImpl18.fade(Communal$Elements.LockIcon);
                break;
            case 25:
                TransitionBuilderImpl transitionBuilderImpl19 = (TransitionBuilderImpl) obj;
                transitionBuilderImpl19.fade(Communal$Elements.Grid);
                transitionBuilderImpl19.fade(Communal$Elements.IndicationArea);
                transitionBuilderImpl19.fade(Communal$Elements.LockIcon);
                break;
            case 26:
                ((TransitionBuilderImpl) obj).fade(Communal$Elements.Scrim);
                break;
            case 27:
                ((TransitionBuilderImpl) obj).fade(AllElements.INSTANCE);
                break;
            default:
                SemanticsPropertiesKt.disabled((SemanticsConfiguration) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
