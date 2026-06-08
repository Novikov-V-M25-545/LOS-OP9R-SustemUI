package com.android.systemui.qs.composefragment;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import com.android.systemui.qs.composefragment.SceneKeys;
import com.android.systemui.qs.ui.composable.QuickSettingsShade$Dimensions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda38 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda38(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj;
                transitionBuilderImpl.spec = AnimationSpecKt.tween$default(500, 0, null, 6);
                Float fValueOf = Float.valueOf(0.5f);
                final int i = 0;
                TransitionBuilderImpl.fractionRange$default(transitionBuilderImpl, fValueOf, null, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.ToEditModeKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj2;
                        switch (i) {
                            case 0:
                                transitionBuilderImpl2.fade(SceneKeys.EditMode.rootElementKey);
                                break;
                            default:
                                transitionBuilderImpl2.fade(SceneKeys.QuickQuickSettings.rootElementKey);
                                transitionBuilderImpl2.fade(SceneKeys.QuickSettings.rootElementKey);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 6);
                final int i2 = 1;
                TransitionBuilderImpl.fractionRange$default(transitionBuilderImpl, null, fValueOf, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.ToEditModeKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj2;
                        switch (i2) {
                            case 0:
                                transitionBuilderImpl2.fade(SceneKeys.EditMode.rootElementKey);
                                break;
                            default:
                                transitionBuilderImpl2.fade(SceneKeys.QuickQuickSettings.rootElementKey);
                                transitionBuilderImpl2.fade(SceneKeys.QuickSettings.rootElementKey);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }, 5);
                return Unit.INSTANCE;
            default:
                return Integer.valueOf(((Density) obj).mo52roundToPx0680j_4(QuickSettingsShade$Dimensions.Padding));
        }
    }
}
