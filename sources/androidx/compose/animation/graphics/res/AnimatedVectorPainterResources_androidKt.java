package androidx.compose.animation.graphics.res;

import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.animation.graphics.vector.AnimatedVectorTarget;
import androidx.compose.animation.graphics.vector.Animator;
import androidx.compose.animation.graphics.vector.StateVectorConfig;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimatedVectorPainterResources_androidKt {

    /* JADX INFO: renamed from: androidx.compose.animation.graphics.res.AnimatedVectorPainterResources_androidKt$rememberAnimatedVectorPainter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function4 {
        public /* synthetic */ AnimatedImageVector $animatedImageVector;
        public /* synthetic */ boolean $atEnd;
        public /* synthetic */ Function4 $render;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            ((Number) obj).floatValue();
            ((Number) obj2).floatValue();
            Composer composer = (Composer) obj3;
            int iIntValue = ((Number) obj4).intValue();
            AnimatedImageVector animatedImageVector = this.$animatedImageVector;
            if (composer.shouldExecute((iIntValue & 129) != 128, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter.<anonymous> (AnimatedVectorPainterResources.android.kt:67)");
                }
                Transition transitionUpdateTransition = TransitionKt.updateTransition(Boolean.valueOf(this.$atEnd), animatedImageVector.imageVector.name, composer, 0, 0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                composer.startReplaceGroup(-285052687);
                ArrayList arrayList = (ArrayList) animatedImageVector.targets;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    AnimatedVectorTarget animatedVectorTarget = (AnimatedVectorTarget) arrayList.get(i);
                    Animator animator = animatedVectorTarget.animator;
                    String str = animatedVectorTarget.name;
                    int i2 = animatedImageVector.totalDuration;
                    animator.getClass();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.animation.graphics.vector.Animator.createVectorConfig (Animator.kt:57)");
                    }
                    composer.startReplaceGroup(-675540367);
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        objRememberedValue = new StateVectorConfig();
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    StateVectorConfig stateVectorConfig = (StateVectorConfig) objRememberedValue;
                    animator.Configure(transitionUpdateTransition, stateVectorConfig, i2, composer, 0);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    StateVectorConfig stateVectorConfig2 = (StateVectorConfig) linkedHashMap.get(str);
                    if (stateVectorConfig2 != null) {
                        State state = stateVectorConfig.rotationState;
                        if (state != null) {
                            stateVectorConfig2.rotationState = state;
                        }
                        State state2 = stateVectorConfig.pivotXState;
                        if (state2 != null) {
                            stateVectorConfig2.pivotXState = state2;
                        }
                        State state3 = stateVectorConfig.pivotYState;
                        if (state3 != null) {
                            stateVectorConfig2.pivotYState = state3;
                        }
                        State state4 = stateVectorConfig.scaleXState;
                        if (state4 != null) {
                            stateVectorConfig2.scaleXState = state4;
                        }
                        State state5 = stateVectorConfig.scaleYState;
                        if (state5 != null) {
                            stateVectorConfig2.scaleYState = state5;
                        }
                        State state6 = stateVectorConfig.translateXState;
                        if (state6 != null) {
                            stateVectorConfig2.translateXState = state6;
                        }
                        State state7 = stateVectorConfig.translateYState;
                        if (state7 != null) {
                            stateVectorConfig2.translateYState = state7;
                        }
                        State state8 = stateVectorConfig.pathDataState;
                        if (state8 != null) {
                            stateVectorConfig2.pathDataState = state8;
                        }
                        State state9 = stateVectorConfig.fillColorState;
                        if (state9 != null) {
                            stateVectorConfig2.fillColorState = state9;
                        }
                        State state10 = stateVectorConfig.strokeColorState;
                        if (state10 != null) {
                            stateVectorConfig2.strokeColorState = state10;
                        }
                        State state11 = stateVectorConfig.strokeWidthState;
                        if (state11 != null) {
                            stateVectorConfig2.strokeWidthState = state11;
                        }
                        State state12 = stateVectorConfig.strokeAlphaState;
                        if (state12 != null) {
                            stateVectorConfig2.strokeAlphaState = state12;
                        }
                        State state13 = stateVectorConfig.fillAlphaState;
                        if (state13 != null) {
                            stateVectorConfig2.fillAlphaState = state13;
                        }
                        State state14 = stateVectorConfig.trimPathStartState;
                        if (state14 != null) {
                            stateVectorConfig2.trimPathStartState = state14;
                        }
                        State state15 = stateVectorConfig.trimPathEndState;
                        if (state15 != null) {
                            stateVectorConfig2.trimPathEndState = state15;
                        }
                        State state16 = stateVectorConfig.trimPathOffsetState;
                        if (state16 != null) {
                            stateVectorConfig2.trimPathOffsetState = state16;
                        }
                    } else {
                        linkedHashMap.put(str, stateVectorConfig);
                    }
                }
                composer.endReplaceGroup();
                this.$render.invoke(animatedImageVector.imageVector.root, linkedHashMap, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    public static final VectorPainter rememberAnimatedVectorPainter(AnimatedImageVector animatedImageVector, boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter (AnimatedVectorPainterResources.android.kt:44)");
        }
        ComposableLambda composableLambda = ComposableSingletons$AnimatedVectorPainterResources_androidKt.f0lambda$869223072;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter (AnimatedVectorPainterResources.android.kt:56)");
        }
        ImageVector imageVector = animatedImageVector.imageVector;
        float f = imageVector.defaultWidth;
        float f2 = imageVector.defaultHeight;
        float f3 = imageVector.viewportWidth;
        float f4 = imageVector.viewportHeight;
        String str = imageVector.name;
        long j = imageVector.tintColor;
        int i2 = imageVector.tintBlendMode;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$atEnd = z;
        anonymousClass1.$animatedImageVector = animatedImageVector;
        anonymousClass1.$render = composableLambda;
        VarHandle.storeStoreFence();
        VectorPainter vectorPainterM519rememberVectorPaintervIP8VLU = VectorPainterKt.m519rememberVectorPaintervIP8VLU(f, f2, f3, f4, str, j, i2, ComposableLambdaKt.rememberComposableLambda(-1895266590, true, anonymousClass1, composer, 54), composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return vectorPainterM519rememberVectorPaintervIP8VLU;
    }
}
