package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.DurationBasedAnimationSpec;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnterExitTransitionKt {
    public static final SpringSpec DefaultOffsetAnimationSpec;
    public static final SpringSpec DefaultSizeAnimationSpec;
    public static final TwoWayConverterImpl TransformOriginVectorConverter = VectorConvertersKt.TwoWayConverter(new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long j = ((TransformOrigin) obj).packedValue;
            return new AnimationVector2D(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AnimationVector2D animationVector2D = (AnimationVector2D) obj;
            return TransformOrigin.m463boximpl(TransformOriginKt.TransformOrigin(animationVector2D.v1, animationVector2D.v2));
        }
    });
    public static final SpringSpec DefaultAlphaAndScaleSpring = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);

    static {
        long j = 1;
        long j2 = (j & 4294967295L) | (j << 32);
        DefaultOffsetAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m748boximpl(j2), 1);
        DefaultSizeAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl(j2), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0372  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.Modifier createModifier(androidx.compose.animation.core.Transition r22, androidx.compose.animation.EnterTransition r23, androidx.compose.animation.ExitTransition r24, java.lang.String r25, androidx.compose.runtime.Composer r26, int r27) {
        /*
            Method dump skipped, instruction units count: 1011
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt.createModifier(androidx.compose.animation.core.Transition, androidx.compose.animation.EnterTransition, androidx.compose.animation.ExitTransition, java.lang.String, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    public static EnterTransitionImpl expandHorizontally$default(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, int i) {
        if ((i & 1) != 0) {
            long j = 1;
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        if ((i & 2) != 0) {
            horizontal = Alignment.Companion.getEnd();
        }
        final EnterExitTransitionKt$expandHorizontally$1 enterExitTransitionKt$expandHorizontally$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((Number) obj).intValue();
                return 0;
            }
        };
        return expandIn(finiteAnimationSpec, toAlignment(horizontal), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandHorizontally$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((IntSize) obj).packedValue;
                return IntSize.m760boximpl((((long) ((Number) enterExitTransitionKt$expandHorizontally$1.invoke(Integer.valueOf((int) (j2 >> 32)))).intValue()) << 32) | (((long) ((int) (j2 & 4294967295L))) & 4294967295L));
            }
        }, true);
    }

    public static final EnterTransitionImpl expandIn(FiniteAnimationSpec finiteAnimationSpec, BiasAlignment biasAlignment, Function1 function1, boolean z) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, new ChangeSize(finiteAnimationSpec, biasAlignment, function1, z), (Scale) null, (Map) null, 59));
    }

    public static EnterTransitionImpl expandIn$default() {
        long j = 1;
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        Alignment.Companion.getClass();
        return expandIn(springSpecSpring$default, Alignment.Companion.BottomEnd, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.expandIn.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((IntSize) obj).packedValue;
                long j3 = 0;
                return IntSize.m760boximpl((j3 & 4294967295L) | (j3 << 32));
            }
        }, true);
    }

    public static EnterTransitionImpl expandVertically$default(TweenSpec tweenSpec, Alignment.Vertical vertical, final Function1 function1, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            long j = 1;
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        if ((i & 2) != 0) {
            vertical = Alignment.Companion.getBottom();
        }
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    ((Number) obj).intValue();
                    return 0;
                }
            };
        }
        return expandIn(finiteAnimationSpecSpring$default, toAlignment(vertical), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$expandVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((IntSize) obj).packedValue;
                int i2 = (int) (j2 >> 32);
                return IntSize.m760boximpl((((long) ((Number) function1.invoke(Integer.valueOf((int) (j2 & 4294967295L)))).intValue()) & 4294967295L) | (((long) i2) << 32));
            }
        }, z);
    }

    public static EnterTransitionImpl fadeIn$default(DurationBasedAnimationSpec durationBasedAnimationSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = durationBasedAnimationSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        return new EnterTransitionImpl(new TransitionData(new Fade(finiteAnimationSpecSpring$default), (Slide) null, (ChangeSize) null, (Scale) null, (Map) null, 62));
    }

    public static ExitTransitionImpl fadeOut$default(DurationBasedAnimationSpec durationBasedAnimationSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = durationBasedAnimationSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        return new ExitTransitionImpl(new TransitionData(new Fade(finiteAnimationSpecSpring$default), (Slide) null, (ChangeSize) null, (Scale) null, (Map) null, 62));
    }

    /* JADX INFO: renamed from: scaleIn-L8ZKh-E$default, reason: not valid java name */
    public static EnterTransitionImpl m8scaleInL8ZKhE$default(TweenSpec tweenSpec, float f, long j, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            j = TransformOrigin.Center;
        }
        return new EnterTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, new Scale(f, j, finiteAnimationSpecSpring$default), (Map) null, 55));
    }

    /* JADX INFO: renamed from: scaleOut-L8ZKh-E$default, reason: not valid java name */
    public static ExitTransitionImpl m9scaleOutL8ZKhE$default(TweenSpec tweenSpec, float f, long j, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            j = TransformOrigin.Center;
        }
        return new ExitTransitionImpl(new TransitionData((Fade) null, (Slide) null, (ChangeSize) null, new Scale(f, j, finiteAnimationSpecSpring$default), (Map) null, 55));
    }

    public static ExitTransitionImpl shrinkHorizontally$default(FiniteAnimationSpec finiteAnimationSpec, Alignment.Horizontal horizontal, int i) {
        if ((i & 1) != 0) {
            long j = 1;
            finiteAnimationSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        if ((i & 2) != 0) {
            horizontal = Alignment.Companion.getEnd();
        }
        final EnterExitTransitionKt$shrinkHorizontally$1 enterExitTransitionKt$shrinkHorizontally$1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((Number) obj).intValue();
                return 0;
            }
        };
        return shrinkOut(finiteAnimationSpec, toAlignment(horizontal), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkHorizontally$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((IntSize) obj).packedValue;
                return IntSize.m760boximpl((((long) ((Number) enterExitTransitionKt$shrinkHorizontally$1.invoke(Integer.valueOf((int) (j2 >> 32)))).intValue()) << 32) | (((long) ((int) (j2 & 4294967295L))) & 4294967295L));
            }
        }, true);
    }

    public static final ExitTransitionImpl shrinkOut(FiniteAnimationSpec finiteAnimationSpec, BiasAlignment biasAlignment, Function1 function1, boolean z) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, (Slide) null, new ChangeSize(finiteAnimationSpec, biasAlignment, function1, z), (Scale) null, (Map) null, 59));
    }

    public static ExitTransitionImpl shrinkOut$default() {
        long j = 1;
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        Alignment.Companion.getClass();
        return shrinkOut(springSpecSpring$default, Alignment.Companion.BottomEnd, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((IntSize) obj).packedValue;
                long j3 = 0;
                return IntSize.m760boximpl((j3 & 4294967295L) | (j3 << 32));
            }
        }, true);
    }

    public static ExitTransitionImpl shrinkVertically$default(TweenSpec tweenSpec, Alignment.Vertical vertical, final Function1 function1, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            long j = 1;
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        if ((i & 2) != 0) {
            vertical = Alignment.Companion.getBottom();
        }
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    ((Number) obj).intValue();
                    return 0;
                }
            };
        }
        return shrinkOut(finiteAnimationSpecSpring$default, toAlignment(vertical), new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt$shrinkVertically$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = ((IntSize) obj).packedValue;
                int i2 = (int) (j2 >> 32);
                return IntSize.m760boximpl((((long) ((Number) function1.invoke(Integer.valueOf((int) (j2 & 4294967295L)))).intValue()) & 4294967295L) | (((long) i2) << 32));
            }
        }, z);
    }

    public static final EnterTransitionImpl slideInVertically(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return new EnterTransitionImpl(new TransitionData((Fade) null, new Slide(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideInVertically.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m748boximpl((((long) ((Number) function1.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue & 4294967295L)))).intValue()) & 4294967295L) | (((long) 0) << 32));
            }
        }), (ChangeSize) null, (Scale) null, (Map) null, 61));
    }

    public static EnterTransitionImpl slideInVertically$default(TweenSpec tweenSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            long j = 1;
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m748boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        return slideInVertically(finiteAnimationSpecSpring$default, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf((-((Number) obj).intValue()) / 2);
            }
        });
    }

    public static final ExitTransitionImpl slideOutVertically(FiniteAnimationSpec finiteAnimationSpec, final Function1 function1) {
        return new ExitTransitionImpl(new TransitionData((Fade) null, new Slide(finiteAnimationSpec, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IntOffset.m748boximpl((((long) ((Number) function1.invoke(Integer.valueOf((int) (((IntSize) obj).packedValue & 4294967295L)))).intValue()) & 4294967295L) | (((long) 0) << 32));
            }
        }), (ChangeSize) null, (Scale) null, (Map) null, 61));
    }

    public static ExitTransitionImpl slideOutVertically$default(TweenSpec tweenSpec, int i) {
        FiniteAnimationSpec finiteAnimationSpecSpring$default = tweenSpec;
        if ((i & 1) != 0) {
            long j = 1;
            finiteAnimationSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m748boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        return slideOutVertically(finiteAnimationSpecSpring$default, new Function1() { // from class: androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf((-((Number) obj).intValue()) / 2);
            }
        });
    }

    public static final BiasAlignment toAlignment(Alignment.Horizontal horizontal) {
        Alignment.Companion companion = Alignment.Companion;
        return Intrinsics.areEqual(horizontal, companion.getStart()) ? Alignment.Companion.CenterStart : Intrinsics.areEqual(horizontal, companion.getEnd()) ? Alignment.Companion.CenterEnd : Alignment.Companion.Center;
    }

    public static final BiasAlignment toAlignment(Alignment.Vertical vertical) {
        Alignment.Companion companion = Alignment.Companion;
        return Intrinsics.areEqual(vertical, companion.getTop()) ? Alignment.Companion.TopCenter : Intrinsics.areEqual(vertical, companion.getBottom()) ? Alignment.Companion.BottomCenter : Alignment.Companion.Center;
    }
}
