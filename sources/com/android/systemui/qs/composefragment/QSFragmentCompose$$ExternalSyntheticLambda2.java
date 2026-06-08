package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.spatial.RelativeLayoutBounds;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import com.android.app.viewcapture.data.ViewNode;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilderImpl;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.systemui.qs.composefragment.SceneKeys;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.util.animation.UniqueObjectHostView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel;
        int i = this.$r8$classId;
        int i2 = 4;
        final int i3 = 2;
        final int i4 = 0;
        final int i5 = 1;
        Unit unit = Unit.INSTANCE;
        QSFragmentCompose qSFragmentCompose = this.f$0;
        switch (i) {
            case 0:
                long jMo555localToScreenMKHz9U = ((LayoutCoordinates) obj).mo555localToScreenMKHz9U(0L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo555localToScreenMKHz9U >> 32));
                float fMo551getSizeYbymL2g = ((int) (r1.mo551getSizeYbymL2g() >> 32)) + fIntBitsToFloat;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jMo555localToScreenMKHz9U & 4294967295L));
                float fMo551getSizeYbymL2g2 = ((int) (4294967295L & r1.mo551getSizeYbymL2g())) + fIntBitsToFloat2;
                QSFragmentComposeViewModel qSFragmentComposeViewModel2 = qSFragmentCompose.viewModel;
                qSFragmentComposeViewModel = qSFragmentComposeViewModel2 != null ? qSFragmentComposeViewModel2 : null;
                if (qSFragmentComposeViewModel.usingMedia) {
                    qSFragmentComposeViewModel.qsMediaHost.currentClipping.set((int) fIntBitsToFloat, (int) fIntBitsToFloat2, (int) fMo551getSizeYbymL2g, (int) fMo551getSizeYbymL2g2);
                }
                return unit;
            case 1:
                TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel3 = qSFragmentCompose.viewModel;
                QSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$1 qSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$1 = new QSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$1(0, new QSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$2(qSFragmentComposeViewModel3 == null ? null : qSFragmentComposeViewModel3, QSFragmentComposeViewModel.class, "animateTilesExpansion", "getAnimateTilesExpansion()Z", 0), KProperty0.class, "get", "get()Ljava/lang/Object;", 0);
                TransitionBuilderImpl.fractionRange$default(transitionBuilderImpl, Float.valueOf(0.43f), null, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj2;
                        switch (i4) {
                            case 0:
                                transitionBuilderImpl2.fade(QuickSettings$Elements.QuickSettingsContent);
                                break;
                            case 1:
                                transitionBuilderImpl2.fade(QuickSettings$Elements.FooterActions);
                                break;
                            default:
                                transitionBuilderImpl2.fade(SceneKeys.QqsTileElementMatcher);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                TransitionBuilderImpl.fractionRange$default(transitionBuilderImpl, Float.valueOf(0.9f), null, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj2;
                        switch (i5) {
                            case 0:
                                transitionBuilderImpl2.fade(QuickSettings$Elements.QuickSettingsContent);
                                break;
                            case 1:
                                transitionBuilderImpl2.fade(QuickSettings$Elements.FooterActions);
                                break;
                            default:
                                transitionBuilderImpl2.fade(SceneKeys.QqsTileElementMatcher);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                ElementKey elementKey = QuickSettings$Elements.QuickSettingsContent;
                ElementKey elementKey2 = QuickSettings$Elements.GridAnchor;
                transitionBuilderImpl.anchoredTranslate(elementKey, elementKey2);
                TransitionBuilderImpl.sharedElement$default(transitionBuilderImpl, QuickSettings$Elements.TileElementMatcher, ((Boolean) qSFragmentCompose$CollapsableQuickSettingsSTL$sceneState$2$1$1$1.invoke()).booleanValue(), null, 4);
                TransitionBuilderImpl.sharedElement$default(transitionBuilderImpl, QuickSettings$Elements.BrightnessSlider, false, null, 6);
                TransitionBuilderImpl.fractionRange$default(transitionBuilderImpl, null, Float.valueOf(0.5f), null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj2;
                        switch (i3) {
                            case 0:
                                transitionBuilderImpl2.fade(QuickSettings$Elements.QuickSettingsContent);
                                break;
                            case 1:
                                transitionBuilderImpl2.fade(QuickSettings$Elements.FooterActions);
                                break;
                            default:
                                transitionBuilderImpl2.fade(SceneKeys.QqsTileElementMatcher);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 5);
                transitionBuilderImpl.anchoredTranslate(SceneKeys.QqsTileElementMatcher, elementKey2);
                return unit;
            case 2:
                UniqueObjectHostView uniqueObjectHostView = (UniqueObjectHostView) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel4 = qSFragmentCompose.viewModel;
                uniqueObjectHostView.setTranslationY(((Number) (qSFragmentComposeViewModel4 != null ? qSFragmentComposeViewModel4 : null).qsMediaTranslationY$delegate.getValue()).floatValue());
                return unit;
            case 3:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel5 = qSFragmentCompose.viewModel;
                reusableGraphicsLayerScope.setAlpha(((Number) (qSFragmentComposeViewModel5 != null ? qSFragmentComposeViewModel5 : null).viewAlpha$delegate.getValue()).floatValue());
                return unit;
            case 4:
                SceneTransitionsBuilder sceneTransitionsBuilder = (SceneTransitionsBuilder) obj;
                SceneKey sceneKey = SceneKeys.QuickQuickSettings;
                SceneKey sceneKey2 = SceneKeys.QuickSettings;
                QSFragmentCompose$$ExternalSyntheticLambda2 qSFragmentCompose$$ExternalSyntheticLambda2 = new QSFragmentCompose$$ExternalSyntheticLambda2(i5);
                qSFragmentCompose$$ExternalSyntheticLambda2.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionsBuilder.from$default(sceneTransitionsBuilder, sceneKey, sceneKey2, null, null, null, qSFragmentCompose$$ExternalSyntheticLambda2, 60);
                ((SceneTransitionsBuilderImpl) sceneTransitionsBuilder).transition(null, SceneKeys.EditMode, (28 & 2) != 0 ? null : null, (28 & 4) != 0 ? null : null, null, new QSFragmentCompose$$ExternalSyntheticLambda38(0));
                return unit;
            case 5:
                SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
                SceneKey sceneKey3 = SceneKeys.QuickSettings;
                QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda1 = new QSFragmentCompose$$ExternalSyntheticLambda1(i5);
                qSFragmentCompose$$ExternalSyntheticLambda1.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey3, null, ComposableLambdaKt.composableLambdaInstance(-1771293803, true, qSFragmentCompose$$ExternalSyntheticLambda1), 6);
                SceneKey sceneKey4 = SceneKeys.QuickQuickSettings;
                QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda12 = new QSFragmentCompose$$ExternalSyntheticLambda1(i3);
                qSFragmentCompose$$ExternalSyntheticLambda12.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey4, null, ComposableLambdaKt.composableLambdaInstance(2092391116, true, qSFragmentCompose$$ExternalSyntheticLambda12), 6);
                SceneKey sceneKey5 = SceneKeys.EditMode;
                QSFragmentCompose$$ExternalSyntheticLambda1 qSFragmentCompose$$ExternalSyntheticLambda13 = new QSFragmentCompose$$ExternalSyntheticLambda1(i2);
                qSFragmentCompose$$ExternalSyntheticLambda13.f$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKey5, null, ComposableLambdaKt.composableLambdaInstance(-56009715, true, qSFragmentCompose$$ExternalSyntheticLambda13), 14);
                return unit;
            case 6:
                QSFragmentComposeViewModel qSFragmentComposeViewModel6 = qSFragmentCompose.viewModel;
                qSFragmentComposeViewModel = qSFragmentComposeViewModel6 != null ? qSFragmentComposeViewModel6 : null;
                float translationScaleY = qSFragmentComposeViewModel.getTranslationScaleY() * (((Number) qSFragmentComposeViewModel.qqsBottomPadding$delegate.getValue()).intValue() + (((Number) qSFragmentComposeViewModel.qsScrollHeight$delegate.getValue()).intValue() - qSFragmentComposeViewModel.getQqsHeight()));
                if (qSFragmentComposeViewModel.getStatusBarState() != 1 || ((Boolean) qSFragmentComposeViewModel.showCollapsedOnKeyguard$delegate.getValue()).booleanValue()) {
                    translationScaleY = 0.0f;
                }
                return IntOffset.m748boximpl((((long) 0) << 32) | (((long) Math.round(translationScaleY)) & 4294967295L));
            case 7:
                RelativeLayoutBounds relativeLayoutBounds = (RelativeLayoutBounds) obj;
                long j = relativeLayoutBounds.topLeft;
                long j2 = relativeLayoutBounds.bottomRight;
                qSFragmentCompose.bottomBarPositionInRoot = new IntRect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2);
                return unit;
            case 8:
                QSFragmentComposeViewModel qSFragmentComposeViewModel7 = qSFragmentCompose.viewModel;
                return Integer.valueOf((qSFragmentComposeViewModel7 != null ? qSFragmentComposeViewModel7 : null).getQqsHeaderHeight());
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                StateFlowImpl stateFlowImpl = qSFragmentCompose.qqsVisible;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 qSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1 = new QSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1();
                qSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1.this$0 = qSFragmentCompose;
                VarHandle.storeStoreFence();
                return qSFragmentCompose$QuickQuickSettingsElement$lambda$43$lambda$42$$inlined$onDispose$1;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                IntSize intSize = (IntSize) obj;
                QSFragmentComposeViewModel qSFragmentComposeViewModel8 = qSFragmentCompose.viewModel;
                (qSFragmentComposeViewModel8 != null ? qSFragmentComposeViewModel8 : null).qsScrollHeight$delegate.setValue(Integer.valueOf((int) (intSize.packedValue & 4294967295L)));
                return unit;
            default:
                return Integer.valueOf(qSFragmentCompose.bottomContentPadding$delegate.getIntValue());
        }
    }
}
