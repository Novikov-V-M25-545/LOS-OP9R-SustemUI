package androidx.compose.material.ripple;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.foundation.interaction.PressInteraction$Press;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommonRippleNode extends RippleNode {
    public MutableScatterMap ripples;

    /* JADX INFO: renamed from: androidx.compose.material.ripple.CommonRippleNode$addRipple$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ PressInteraction$Press $interaction;
        final /* synthetic */ RippleAnimation $rippleAnimation;
        int label;
        final /* synthetic */ CommonRippleNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RippleAnimation rippleAnimation, CommonRippleNode commonRippleNode, PressInteraction$Press pressInteraction$Press, Continuation continuation) {
            super(2, continuation);
            this.$rippleAnimation = rippleAnimation;
            this.this$0 = commonRippleNode;
            this.$interaction = pressInteraction$Press;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$rippleAnimation, this.this$0, this.$interaction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.Unit] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RippleAnimation rippleAnimation = this.$rippleAnimation;
                    this.label = 1;
                    if (rippleAnimation.animate(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.ripples.remove(this.$interaction);
                DrawModifierNodeKt.invalidateDraw(this.this$0);
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                this.this$0.ripples.remove(this.$interaction);
                DrawModifierNodeKt.invalidateDraw(this.this$0);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    @Override // androidx.compose.material.ripple.RippleNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addRipple(androidx.compose.foundation.interaction.PressInteraction$Press r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            androidx.collection.MutableScatterMap r2 = r0.ripples
            java.lang.Object[] r3 = r2.keys
            java.lang.Object[] r4 = r2.values
            long[] r5 = r2.metadata
            int r6 = r5.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L5b
            r8 = 0
        L12:
            r9 = r5[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L56
            int r11 = r8 - r6
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = 0
        L2c:
            if (r13 >= r11) goto L54
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L50
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r4[r14]
            androidx.compose.material.ripple.RippleAnimation r14 = (androidx.compose.material.ripple.RippleAnimation) r14
            androidx.compose.foundation.interaction.PressInteraction$Press r15 = (androidx.compose.foundation.interaction.PressInteraction$Press) r15
            androidx.compose.runtime.ParcelableSnapshotMutableState r15 = r14.finishRequested$delegate
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r15.setValue(r7)
            kotlinx.coroutines.CompletableDeferredImpl r7 = r14.finishSignalDeferred
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            r7.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r14)
        L50:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L2c
        L54:
            if (r11 != r12) goto L5b
        L56:
            if (r8 == r6) goto L5b
            int r8 = r8 + 1
            goto L12
        L5b:
            boolean r3 = r0.bounded
            r4 = 0
            if (r3 == 0) goto L67
            long r5 = r1.pressPosition
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m379boximpl(r5)
            goto L68
        L67:
            r5 = r4
        L68:
            androidx.compose.material.ripple.RippleAnimation r6 = new androidx.compose.material.ripple.RippleAnimation
            float r7 = r0.targetRadius
            r6.<init>()
            r6.origin = r5
            r6.radius = r7
            r6.bounded = r3
            r3 = 0
            r5 = 1008981770(0x3c23d70a, float:0.01)
            androidx.compose.animation.core.Animatable r7 = androidx.compose.animation.core.AnimatableKt.Animatable(r3, r5)
            r6.animatedAlpha = r7
            androidx.compose.animation.core.Animatable r7 = androidx.compose.animation.core.AnimatableKt.Animatable(r3, r5)
            r6.animatedRadiusPercent = r7
            androidx.compose.animation.core.Animatable r3 = androidx.compose.animation.core.AnimatableKt.Animatable(r3, r5)
            r6.animatedCenterPercent = r3
            kotlinx.coroutines.CompletableDeferredImpl r3 = new kotlinx.coroutines.CompletableDeferredImpl
            r5 = 1
            r3.<init>(r5)
            r3.initParentJob(r4)
            r6.finishSignalDeferred = r3
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3)
            r6.finishedFadingIn$delegate = r5
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3)
            r6.finishRequested$delegate = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r2.set(r1, r6)
            kotlinx.coroutines.CoroutineScope r2 = r0.getCoroutineScope()
            androidx.compose.material.ripple.CommonRippleNode$addRipple$2 r3 = new androidx.compose.material.ripple.CommonRippleNode$addRipple$2
            r3.<init>(r6, r0, r1, r4)
            r1 = 3
            kotlinx.coroutines.BuildersKt.launch$default(r2, r4, r4, r3, r1)
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.CommonRippleNode.addRipple(androidx.compose.foundation.interaction.PressInteraction$Press):void");
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public final void drawRipples(LayoutNodeDrawScope layoutNodeDrawScope) {
        CanvasDrawScope canvasDrawScope;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr;
        int i;
        int i2;
        int i3;
        int i4;
        CanvasDrawScope canvasDrawScope2;
        Object[] objArr3;
        Object[] objArr4;
        long[] jArr2;
        int i5;
        CommonRippleNode commonRippleNode = this;
        CanvasDrawScope canvasDrawScope3 = layoutNodeDrawScope.canvasDrawScope;
        commonRippleNode.rippleAlpha.invoke();
        MutableScatterMap mutableScatterMap = commonRippleNode.ripples;
        Object[] objArr5 = mutableScatterMap.keys;
        Object[] objArr6 = mutableScatterMap.values;
        long[] jArr3 = mutableScatterMap.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j = jArr3[i6];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8;
                int i8 = 8 - ((~(i6 - length)) >>> 31);
                long j2 = j;
                int i9 = 0;
                while (i9 < i8) {
                    if ((j2 & 255) < 128) {
                        int i10 = (i6 << 3) + i9;
                        Object obj = objArr5[i10];
                        RippleAnimation rippleAnimation = (RippleAnimation) objArr6[i10];
                        long jMo260invoke0d7_KjU = commonRippleNode.color.mo260invoke0d7_KjU();
                        long jColor = ColorKt.Color(Color.m441getRedimpl(jMo260invoke0d7_KjU), Color.m440getGreenimpl(jMo260invoke0d7_KjU), Color.m438getBlueimpl(jMo260invoke0d7_KjU), 0.1f, Color.m439getColorSpaceimpl(jMo260invoke0d7_KjU));
                        AnimationState animationState = rippleAnimation.animatedCenterPercent.internalState;
                        if (rippleAnimation.startRadius == null) {
                            long jMo504getSizeNHjbRc = canvasDrawScope3.mo504getSizeNHjbRc();
                            float f = RippleAnimationKt.BoundedRippleExtraRadius;
                            rippleAnimation.startRadius = Float.valueOf(Math.max(Size.m402getWidthimpl(jMo504getSizeNHjbRc), Size.m400getHeightimpl(jMo504getSizeNHjbRc)) * 0.3f);
                        }
                        if (rippleAnimation.origin == null) {
                            rippleAnimation.origin = Offset.m379boximpl(canvasDrawScope3.mo503getCenterF1C5BW0());
                        }
                        if (rippleAnimation.targetCenter == null) {
                            rippleAnimation.targetCenter = Offset.m379boximpl(OffsetKt.Offset(Size.m402getWidthimpl(canvasDrawScope3.mo504getSizeNHjbRc()) / 2.0f, Size.m400getHeightimpl(canvasDrawScope3.mo504getSizeNHjbRc()) / 2.0f));
                        }
                        float fFloatValue = (!((Boolean) rippleAnimation.finishRequested$delegate.getValue()).booleanValue() || ((Boolean) rippleAnimation.finishedFadingIn$delegate.getValue()).booleanValue()) ? ((Number) rippleAnimation.animatedAlpha.internalState.value$delegate.getValue()).floatValue() : 1.0f;
                        Float f2 = rippleAnimation.startRadius;
                        f2.getClass();
                        float fLerp = MathHelpersKt.lerp(f2.floatValue(), rippleAnimation.radius, ((Number) rippleAnimation.animatedRadiusPercent.internalState.value$delegate.getValue()).floatValue());
                        Offset offset = rippleAnimation.origin;
                        offset.getClass();
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (offset.packedValue >> 32));
                        Offset offset2 = rippleAnimation.targetCenter;
                        offset2.getClass();
                        int i11 = i6;
                        float fLerp2 = MathHelpersKt.lerp(fIntBitsToFloat, Float.intBitsToFloat((int) (offset2.packedValue >> 32)), ((Number) animationState.value$delegate.getValue()).floatValue());
                        Offset offset3 = rippleAnimation.origin;
                        offset3.getClass();
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (offset3.packedValue & 4294967295L));
                        Offset offset4 = rippleAnimation.targetCenter;
                        offset4.getClass();
                        int i12 = i9;
                        long jOffset = OffsetKt.Offset(fLerp2, MathHelpersKt.lerp(fIntBitsToFloat2, Float.intBitsToFloat((int) (offset4.packedValue & 4294967295L)), ((Number) animationState.value$delegate.getValue()).floatValue()));
                        long jColor2 = ColorKt.Color(Color.m441getRedimpl(jColor), Color.m440getGreenimpl(jColor), Color.m438getBlueimpl(jColor), Color.m437getAlphaimpl(jColor) * fFloatValue, Color.m439getColorSpaceimpl(jColor));
                        if (rippleAnimation.bounded) {
                            float fM402getWidthimpl = Size.m402getWidthimpl(canvasDrawScope3.mo504getSizeNHjbRc());
                            float fM400getHeightimpl = Size.m400getHeightimpl(canvasDrawScope3.mo504getSizeNHjbRc());
                            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope3.drawContext;
                            long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
                            canvasDrawScope$drawContext$1.getCanvas().save();
                            canvasDrawScope$drawContext$1.transform.m488clipRectN_I0leg(0.0f, 0.0f, fM402getWidthimpl, fM400getHeightimpl, 1);
                            objArr3 = objArr5;
                            i2 = i11;
                            i3 = i12;
                            canvasDrawScope2 = canvasDrawScope3;
                            i5 = i8;
                            i4 = 8;
                            objArr4 = objArr6;
                            jArr2 = jArr3;
                            DrawScope.m492drawCircleVaOC9Bg$default(layoutNodeDrawScope, jColor2, fLerp, jOffset, 0.0f, null, 0, 120);
                            SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jM485getSizeNHjbRc);
                        } else {
                            objArr3 = objArr5;
                            objArr4 = objArr6;
                            jArr2 = jArr3;
                            i2 = i11;
                            i3 = i12;
                            canvasDrawScope2 = canvasDrawScope3;
                            i5 = i8;
                            i4 = 8;
                            DrawScope.m492drawCircleVaOC9Bg$default(layoutNodeDrawScope, jColor2, fLerp, jOffset, 0.0f, null, 0, 120);
                        }
                    } else {
                        i2 = i6;
                        i3 = i9;
                        i4 = i7;
                        canvasDrawScope2 = canvasDrawScope3;
                        objArr3 = objArr5;
                        objArr4 = objArr6;
                        jArr2 = jArr3;
                        i5 = i8;
                    }
                    j2 >>= i4;
                    i9 = i3 + 1;
                    i7 = i4;
                    i8 = i5;
                    canvasDrawScope3 = canvasDrawScope2;
                    objArr5 = objArr3;
                    objArr6 = objArr4;
                    jArr3 = jArr2;
                    i6 = i2;
                    commonRippleNode = this;
                }
                int i13 = i6;
                canvasDrawScope = canvasDrawScope3;
                objArr = objArr5;
                objArr2 = objArr6;
                jArr = jArr3;
                if (i8 != i7) {
                    return;
                } else {
                    i = i13;
                }
            } else {
                canvasDrawScope = canvasDrawScope3;
                objArr = objArr5;
                objArr2 = objArr6;
                jArr = jArr3;
                i = i6;
            }
            if (i == length) {
                return;
            }
            i6 = i + 1;
            commonRippleNode = this;
            canvasDrawScope3 = canvasDrawScope;
            objArr5 = objArr;
            objArr6 = objArr2;
            jArr3 = jArr;
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.ripples.clear();
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public final void removeRipple(PressInteraction$Press pressInteraction$Press) {
        RippleAnimation rippleAnimation = (RippleAnimation) this.ripples.get(pressInteraction$Press);
        if (rippleAnimation != null) {
            rippleAnimation.finishRequested$delegate.setValue(Boolean.TRUE);
            rippleAnimation.finishSignalDeferred.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
        }
    }
}
