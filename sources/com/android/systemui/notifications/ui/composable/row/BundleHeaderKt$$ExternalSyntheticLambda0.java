package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilderImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BundleHeaderKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        int i2 = 1;
        int i3 = 4;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SceneTransitionsBuilder.from$default((SceneTransitionsBuilder) obj, BundleHeader$Scenes.Collapsed, BundleHeader$Scenes.Expanded, null, null, null, new BundleHeaderKt$$ExternalSyntheticLambda0(9), 60);
                break;
            case 1:
                TransitionBuilderImpl.m841scaleDrawmoWRBKg$default((TransitionBuilderImpl) obj, BundleHeader$Elements.PreviewIcon1, 0.6f, 0.6f);
                break;
            case 2:
                ((TransitionBuilderImpl) obj).fade(BundleHeader$Elements.PreviewIcon1);
                break;
            case 3:
                ((TransitionBuilderImpl) obj).fade(NotificationRowPrimitives$Elements.ExpandedNumber);
                break;
            case 4:
                TransitionBuilderImpl transitionBuilderImpl = (TransitionBuilderImpl) obj;
                ElementKey elementKey = BundleHeader$Elements.PreviewIcon2;
                TransitionBuilderImpl.m842translateVpY3zN4$default(transitionBuilderImpl, elementKey, Dp.m739constructorimpl(16), 0.0f, 4);
                TransitionBuilderImpl.m841scaleDrawmoWRBKg$default(transitionBuilderImpl, elementKey, 0.6f, 0.6f);
                break;
            case 5:
                ((TransitionBuilderImpl) obj).fade(BundleHeader$Elements.PreviewIcon2);
                break;
            case 6:
                TransitionBuilderImpl transitionBuilderImpl2 = (TransitionBuilderImpl) obj;
                ElementKey elementKey2 = BundleHeader$Elements.PreviewIcon3;
                TransitionBuilderImpl.m842translateVpY3zN4$default(transitionBuilderImpl2, elementKey2, Dp.m739constructorimpl(32), 0.0f, 4);
                TransitionBuilderImpl.m841scaleDrawmoWRBKg$default(transitionBuilderImpl2, elementKey2, 0.6f, 0.6f);
                break;
            case 7:
                ((TransitionBuilderImpl) obj).fade(BundleHeader$Elements.PreviewIcon3);
                break;
            case 8:
                ((ReusableGraphicsLayerScope) obj).m459setCompositingStrategyaDBOjCE(1);
                break;
            default:
                TransitionBuilderImpl transitionBuilderImpl3 = (TransitionBuilderImpl) obj;
                CubicBezierEasing cubicBezierEasing = EasingKt.FastOutSlowInEasing;
                transitionBuilderImpl3.spec = AnimationSpecKt.tween$default(350, 0, cubicBezierEasing, 2);
                BundleHeaderKt$$ExternalSyntheticLambda0 bundleHeaderKt$$ExternalSyntheticLambda0 = new BundleHeaderKt$$ExternalSyntheticLambda0(i2);
                VarHandle.storeStoreFence();
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl3, null, 250, cubicBezierEasing, bundleHeaderKt$$ExternalSyntheticLambda0, 1);
                EasingKt$$ExternalSyntheticLambda0 easingKt$$ExternalSyntheticLambda0 = EasingKt.LinearEasing;
                transitionBuilderImpl3.timestampRange(150, 250, easingKt$$ExternalSyntheticLambda0, new BundleHeaderKt$$ExternalSyntheticLambda0(2));
                transitionBuilderImpl3.timestampRange(150, 250, easingKt$$ExternalSyntheticLambda0, new BundleHeaderKt$$ExternalSyntheticLambda0(3));
                BundleHeaderKt$$ExternalSyntheticLambda0 bundleHeaderKt$$ExternalSyntheticLambda02 = new BundleHeaderKt$$ExternalSyntheticLambda0(i3);
                VarHandle.storeStoreFence();
                transitionBuilderImpl3.timestampRange(50, 300, cubicBezierEasing, bundleHeaderKt$$ExternalSyntheticLambda02);
                transitionBuilderImpl3.timestampRange(150, 300, easingKt$$ExternalSyntheticLambda0, new BundleHeaderKt$$ExternalSyntheticLambda0(5));
                BundleHeaderKt$$ExternalSyntheticLambda0 bundleHeaderKt$$ExternalSyntheticLambda03 = new BundleHeaderKt$$ExternalSyntheticLambda0(6);
                VarHandle.storeStoreFence();
                TransitionBuilderImpl.timestampRange$default(transitionBuilderImpl3, 100, null, cubicBezierEasing, bundleHeaderKt$$ExternalSyntheticLambda03, 2);
                transitionBuilderImpl3.timestampRange(200, 350, easingKt$$ExternalSyntheticLambda0, new BundleHeaderKt$$ExternalSyntheticLambda0(7));
                break;
        }
        return unit;
    }
}
