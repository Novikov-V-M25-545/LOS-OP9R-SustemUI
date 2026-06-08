package com.android.compose.gesture.effect;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import com.android.compose.ui.util.HorizontalSpaceVectorConverter;
import com.android.compose.ui.util.SpaceVectorConverter;
import com.android.compose.ui.util.VerticalSpaceVectorConverter;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseContentOverscrollEffect implements OverscrollEffect {
    public Animatable animatable;
    public CoroutineScope animationScope;
    public AnimationSpec animationSpec;
    public SpaceVectorConverter lastConverter;

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToFling-BMRW4eQ */
    public final Object mo24applyToFlingBMRW4eQ(long j, Function2 function2, ContinuationImpl continuationImpl) {
        SpaceVectorConverter spaceVectorConverterConverterOrNull = converterOrNull(Velocity.m777getXimpl(j), Velocity.m778getYimpl(j));
        Unit unit = Unit.INSTANCE;
        if (spaceVectorConverterConverterOrNull != null) {
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuationImpl, new BaseContentOverscrollEffect$applyToFling$3(function2, j, this, spaceVectorConverterConverterOrNull, null));
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            if (objCoroutineScope == coroutineSingletons) {
                return objCoroutineScope;
            }
        }
        return unit;
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: applyToScroll-Rhakbz0 */
    public final long mo25applyToScrollRhakbz0(long j, int i, Function1 function1) {
        long jMo828toOffsettuRUvjQ$1;
        CoroutineScope coroutineScope = this.animationScope;
        SpaceVectorConverter spaceVectorConverterConverterOrNull = converterOrNull(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (4294967295L & j)));
        if (spaceVectorConverterConverterOrNull == null) {
            return ((Offset) function1.invoke(Offset.m379boximpl(j))).packedValue;
        }
        float fMo826toFloatk4lQ0M$1 = spaceVectorConverterConverterOrNull.mo826toFloatk4lQ0M$1(j);
        float fFloatValue = ((Number) this.animatable.internalState.value$delegate.getValue()).floatValue();
        boolean z = Math.signum(fMo826toFloatk4lQ0M$1) == Math.signum(fFloatValue);
        if (Math.abs(fFloatValue) <= 0.0f || z) {
            fMo826toFloatk4lQ0M$1 = 0.0f;
        } else {
            float f = fFloatValue + fMo826toFloatk4lQ0M$1;
            if (Math.signum(fFloatValue) == Math.signum(f)) {
                BuildersKt.launch$default(coroutineScope, null, null, new BaseContentOverscrollEffect$applyToScroll$consumedByPreScroll$2(this, f, null), 3);
            } else {
                BuildersKt.launch$default(coroutineScope, null, null, new BaseContentOverscrollEffect$applyToScroll$consumedByPreScroll$1(this, null), 3);
                fMo826toFloatk4lQ0M$1 = -fFloatValue;
            }
        }
        long jMo828toOffsettuRUvjQ$12 = spaceVectorConverterConverterOrNull.mo828toOffsettuRUvjQ$1(fMo826toFloatk4lQ0M$1);
        long jM383minusMKHz9U = Offset.m383minusMKHz9U(j, jMo828toOffsettuRUvjQ$12);
        long j2 = ((Offset) function1.invoke(Offset.m379boximpl(jM383minusMKHz9U))).packedValue;
        float fMo826toFloatk4lQ0M$12 = spaceVectorConverterConverterOrNull.mo826toFloatk4lQ0M$1(Offset.m383minusMKHz9U(jM383minusMKHz9U, j2));
        if (Math.abs(fMo826toFloatk4lQ0M$12) <= 0.0f || i != 1) {
            jMo828toOffsettuRUvjQ$1 = 0;
        } else {
            BuildersKt.launch$default(coroutineScope, null, null, new BaseContentOverscrollEffect$applyToScroll$consumedByPostScroll$1(this, fFloatValue, fMo826toFloatk4lQ0M$12, null), 3);
            jMo828toOffsettuRUvjQ$1 = spaceVectorConverterConverterOrNull.mo828toOffsettuRUvjQ$1(fMo826toFloatk4lQ0M$12);
        }
        return Offset.m384plusMKHz9U(Offset.m384plusMKHz9U(jMo828toOffsettuRUvjQ$12, j2), jMo828toOffsettuRUvjQ$1);
    }

    public final SpaceVectorConverter converterOrNull(float f, float f2) {
        SpaceVectorConverter spaceVectorConverter;
        if (f != 0.0f && f2 != 0.0f) {
            throw new IllegalStateException("BaseContentOverscrollEffect only supports single orientation scrolls and velocities");
        }
        if (f == 0.0f && f2 == 0.0f) {
            spaceVectorConverter = this.lastConverter;
            if (spaceVectorConverter == null) {
                return null;
            }
        } else {
            spaceVectorConverter = f == 0.0f ? VerticalSpaceVectorConverter.INSTANCE : HorizontalSpaceVectorConverter.INSTANCE;
        }
        SpaceVectorConverter spaceVectorConverter2 = this.lastConverter;
        if (spaceVectorConverter2 == null) {
            this.lastConverter = spaceVectorConverter;
            return spaceVectorConverter;
        }
        if (Intrinsics.areEqual(spaceVectorConverter2, spaceVectorConverter)) {
            return spaceVectorConverter;
        }
        throw new IllegalStateException("BaseContentOverscrollEffect should always be used in the same orientation");
    }

    public final float getOverscrollDistance() {
        return ((Number) this.animatable.internalState.value$delegate.getValue()).floatValue();
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean isInProgress() {
        return getOverscrollDistance() != 0.0f || this.animatable.isRunning();
    }
}
