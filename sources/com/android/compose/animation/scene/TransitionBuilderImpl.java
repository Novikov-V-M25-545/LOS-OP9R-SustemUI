package com.android.compose.animation.scene;

import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.AnchoredTranslate;
import com.android.compose.animation.scene.transformation.DrawScale;
import com.android.compose.animation.scene.transformation.EdgeTranslate;
import com.android.compose.animation.scene.transformation.Fade;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import com.android.compose.animation.scene.transformation.TransformationRange;
import com.android.compose.animation.scene.transformation.Translate;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionBuilderImpl {
    public UserActionDistance distance;
    public Lazy durationMillis$delegate;
    public TransformationRange range;
    public TweenSpec spec;
    public List transformationMatchers;
    public TransitionState.Transition transition;

    public static void fractionRange$default(TransitionBuilderImpl transitionBuilderImpl, Float f, Float f2, Easing easing, Function1 function1, int i) {
        if ((i & 1) != 0) {
            f = null;
        }
        if ((i & 2) != 0) {
            f2 = null;
        }
        if ((i & 4) != 0) {
            easing = EasingKt.LinearEasing;
        }
        transitionBuilderImpl.getClass();
        transitionBuilderImpl.range = new TransformationRange(f != null ? f.floatValue() : Float.MIN_VALUE, f2 != null ? f2.floatValue() : Float.MIN_VALUE, easing);
        function1.invoke(transitionBuilderImpl);
        transitionBuilderImpl.range = null;
    }

    /* JADX INFO: renamed from: scaleDraw-moWRBKg$default, reason: not valid java name */
    public static void m841scaleDrawmoWRBKg$default(TransitionBuilderImpl transitionBuilderImpl, ElementKey elementKey, float f, float f2) {
        transitionBuilderImpl.getClass();
        DrawScale.Factory factory = new DrawScale.Factory();
        factory.scaleX = f;
        factory.scaleY = f2;
        VarHandle.storeStoreFence();
        transitionBuilderImpl.addTransformation(elementKey, factory);
    }

    public static void sharedElement$default(TransitionBuilderImpl transitionBuilderImpl, ElementMatcher elementMatcher, boolean z, ContentKey contentKey, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            contentKey = null;
        }
        TransitionState.Transition transition = transitionBuilderImpl.transition;
        if (contentKey != null) {
            ContentKey contentKey2 = transition.fromContent;
            ContentKey contentKey3 = transition.toContent;
            if (!contentKey.equals(contentKey2) && !contentKey.equals(contentKey3)) {
                String str = contentKey.debugName;
                String str2 = transition.fromContent.debugName;
                throw new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("elevateInContent (", str, ") should be either fromContent (", str2, ") or toContent ("), contentKey3.debugName, ")").toString());
            }
        }
        SharedElementTransformation.Factory factory = new SharedElementTransformation.Factory();
        factory.matcher = elementMatcher;
        factory.enabled = z;
        factory.elevateInContent = contentKey;
        VarHandle.storeStoreFence();
        transitionBuilderImpl.addTransformation(elementMatcher, factory);
    }

    public static void timestampRange$default(TransitionBuilderImpl transitionBuilderImpl, Integer num, Integer num2, Easing easing, Function1 function1, int i) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            easing = EasingKt.LinearEasing;
        }
        transitionBuilderImpl.timestampRange(num, num2, easing, function1);
    }

    public static void translate$default(TransitionBuilderImpl transitionBuilderImpl, ElementKey elementKey, Edge edge) {
        transitionBuilderImpl.getClass();
        EdgeTranslate.Factory factory = new EdgeTranslate.Factory();
        factory.edge = edge;
        factory.startsOutsideLayoutBounds = true;
        VarHandle.storeStoreFence();
        transitionBuilderImpl.addTransformation(elementKey, factory);
    }

    /* JADX INFO: renamed from: translate-VpY3zN4$default, reason: not valid java name */
    public static void m842translateVpY3zN4$default(TransitionBuilderImpl transitionBuilderImpl, ElementMatcher elementMatcher, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = Dp.m739constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f2 = Dp.m739constructorimpl(0);
        }
        transitionBuilderImpl.getClass();
        Translate.Factory factory = new Translate.Factory();
        factory.x = f;
        factory.y = f2;
        VarHandle.storeStoreFence();
        transitionBuilderImpl.addTransformation(elementMatcher, factory);
    }

    public final void addTransformation(ElementMatcher elementMatcher, Transformation.Factory factory) {
        List list = this.transformationMatchers;
        TransformationRange transformationRange = this.range;
        if (transformationRange == null) {
            transformationRange = null;
        }
        list.add(new TransformationMatcher(elementMatcher, factory, transformationRange));
    }

    public final void anchoredTranslate(ElementMatcher elementMatcher, ElementKey elementKey) {
        AnchoredTranslate.Factory factory = new AnchoredTranslate.Factory();
        factory.anchor = elementKey;
        VarHandle.storeStoreFence();
        addTransformation(elementMatcher, factory);
    }

    public final void fade(ElementMatcher elementMatcher) {
        addTransformation(elementMatcher, Fade.Factory.INSTANCE);
    }

    public final int getDurationMillis() {
        return ((Number) this.durationMillis$delegate.getValue()).intValue();
    }

    public final void timestampRange(Integer num, Integer num2, Easing easing, Function1 function1) {
        if (num != null && (num.intValue() < 0 || num.intValue() > getDurationMillis())) {
            throw new IllegalStateException(("invalid start value: startMillis=" + num + " durationMillis=" + getDurationMillis()).toString());
        }
        if (num2 == null || (num2.intValue() >= 0 && num2.intValue() <= getDurationMillis())) {
            Float fValueOf = num != null ? Float.valueOf(num.intValue() / getDurationMillis()) : null;
            Float fValueOf2 = num2 != null ? Float.valueOf(num2.intValue() / getDurationMillis()) : null;
            this.range = new TransformationRange(fValueOf != null ? fValueOf.floatValue() : Float.MIN_VALUE, fValueOf2 != null ? fValueOf2.floatValue() : Float.MIN_VALUE, easing);
            function1.invoke(this);
            this.range = null;
            return;
        }
        throw new IllegalStateException(("invalid end value: endMillis=" + num + " durationMillis=" + getDurationMillis()).toString());
    }
}
