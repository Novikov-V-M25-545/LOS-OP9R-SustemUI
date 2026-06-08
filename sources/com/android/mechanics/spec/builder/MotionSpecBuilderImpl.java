package com.android.mechanics.spec.builder;

import androidx.collection.MutableIntIntMap;
import androidx.collection.MutableIntList;
import androidx.collection.MutableIntLongMap;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableLongList;
import androidx.collection.MutableObjectList;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentKey;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MotionSpecBuilderImpl implements MotionBuilderContext {
    public /* synthetic */ MotionBuilderContext $$delegate_0;
    public MutableIntLongMap absoluteEffectPlacements;
    public boolean backwardInvoked;
    public Mapping baseMapping;
    public List baseSemantics;
    public MutableObjectList builders;
    public long defaultSpring;
    public boolean forwardInvoked;
    public MutableIntObjectMap placedEffects;
    public MutableIntIntMap relativeEffectPlacements;
    public long resetSpring;
    public Map segmentHandlers;

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0028, code lost:
    
        if (java.lang.Math.abs(java.lang.Math.min(com.android.mechanics.spec.builder.EffectPlacement.m889getStartimpl(r23), com.android.mechanics.spec.builder.EffectPlacement.m885getEndimpl(r23))) <= Float.MAX_VALUE) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void placeEffects_nnq2ods$appendEffect(androidx.collection.MutableLongList r16, androidx.collection.MutableIntList r17, androidx.collection.MutableLongList r18, com.android.mechanics.spec.builder.MotionSpecBuilderImpl r19, int r20, long r21, long r23) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.spec.builder.MotionSpecBuilderImpl.placeEffects_nnq2ods$appendEffect(androidx.collection.MutableLongList, androidx.collection.MutableIntList, androidx.collection.MutableLongList, com.android.mechanics.spec.builder.MotionSpecBuilderImpl, int, long, long):void");
    }

    public static final void placeEffects_nnq2ods$processEffectsPlacedAfter(MotionSpecBuilderImpl motionSpecBuilderImpl, MutableLongList mutableLongList, MutableIntList mutableIntList, MutableLongList mutableLongList2, int i, long j) {
        MutableIntIntMap mutableIntIntMap = motionSpecBuilderImpl.relativeEffectPlacements;
        if (mutableIntIntMap.findKeyIndex(i) >= 0) {
            int i2 = mutableIntIntMap.get(i);
            Object obj = motionSpecBuilderImpl.placedEffects.get(i2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Effect effect = (Effect) obj;
            if (Math.abs(Math.max(EffectPlacement.m889getStartimpl(j), EffectPlacement.m885getEndimpl(j))) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L) | (Float.floatToRawIntBits(Math.max(EffectPlacement.m889getStartimpl(j), EffectPlacement.m885getEndimpl(j))) << 32);
            EffectPlacement.m884constructorimpl(jFloatToRawIntBits);
            long jM893access$measureEffectVYxtfWs = MotionSpecBuilderImplKt.m893access$measureEffectVYxtfWs(motionSpecBuilderImpl, effect, jFloatToRawIntBits);
            placeEffects_nnq2ods$appendEffect(mutableLongList, mutableIntList, mutableLongList2, motionSpecBuilderImpl, i2, jFloatToRawIntBits, jM893access$measureEffectVYxtfWs);
            placeEffects_nnq2ods$processEffectsPlacedAfter(motionSpecBuilderImpl, mutableLongList, mutableIntList, mutableLongList2, i2, jM893access$measureEffectVYxtfWs);
        }
    }

    public static final void placeEffects_nnq2ods$processEffectsPlacedBefore(MotionSpecBuilderImpl motionSpecBuilderImpl, MutableLongList mutableLongList, MutableIntList mutableIntList, MutableLongList mutableLongList2, int i, long j) {
        int i2 = -i;
        MutableIntIntMap mutableIntIntMap = motionSpecBuilderImpl.relativeEffectPlacements;
        if (mutableIntIntMap.findKeyIndex(i2) >= 0) {
            int i3 = mutableIntIntMap.get(i2);
            Object obj = motionSpecBuilderImpl.placedEffects.get(i3);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Effect effect = (Effect) obj;
            if (Math.abs(Math.min(EffectPlacement.m889getStartimpl(j), EffectPlacement.m885getEndimpl(j))) > Float.MAX_VALUE) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Math.min(EffectPlacement.m889getStartimpl(j), EffectPlacement.m885getEndimpl(j)))) << 32) | (((long) Float.floatToRawIntBits(Float.NEGATIVE_INFINITY)) & 4294967295L);
            EffectPlacement.m884constructorimpl(jFloatToRawIntBits);
            long jM893access$measureEffectVYxtfWs = MotionSpecBuilderImplKt.m893access$measureEffectVYxtfWs(motionSpecBuilderImpl, effect, jFloatToRawIntBits);
            placeEffects_nnq2ods$processEffectsPlacedBefore(motionSpecBuilderImpl, mutableLongList, mutableIntList, mutableLongList2, i3, jM893access$measureEffectVYxtfWs);
            placeEffects_nnq2ods$appendEffect(mutableLongList, mutableIntList, mutableLongList2, motionSpecBuilderImpl, i3, jFloatToRawIntBits, jM893access$measureEffectVYxtfWs);
        }
    }

    public final void addSegmentHandler(SegmentKey segmentKey, Function4 function4) {
        Map map = this.segmentHandlers;
        if (map == null) {
            map = null;
        }
        if (map.containsKey(segmentKey)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Map map2 = this.segmentHandlers;
        (map2 != null ? map2 : null).put(segmentKey, function4);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0162  */
    /* JADX INFO: renamed from: applyEffect-Tr9_4FU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m892applyEffectTr9_4FU(int r29, long r30, long r32, com.android.mechanics.spec.BreakpointKey r34, com.android.mechanics.spec.BreakpointKey r35) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.spec.builder.MotionSpecBuilderImpl.m892applyEffectTr9_4FU(int, long, long, com.android.mechanics.spec.BreakpointKey, com.android.mechanics.spec.BreakpointKey):void");
    }

    public final void backward(Mapping mapping, List list, Function1 function1) {
        if (this.backwardInvoked) {
            throw new IllegalStateException("Cannot define backward spec more than once");
        }
        this.backwardInvoked = true;
        getReverseBuilder().prepareBuilderFn(mapping, SegmentHaptics$None.INSTANCE, list);
        function1.invoke(getReverseBuilder());
    }

    public final void forward(Mapping mapping, SegmentHaptics$None segmentHaptics$None, List list, Function1 function1) {
        if (this.forwardInvoked) {
            throw new IllegalStateException("Cannot define forward spec more than once");
        }
        this.forwardInvoked = true;
        getForwardBuilder().prepareBuilderFn(mapping, segmentHaptics$None, list);
        function1.invoke(getForwardBuilder());
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.$$delegate_0.getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.$$delegate_0.getFontScale();
    }

    public final DirectionalEffectBuilderScopeImpl getForwardBuilder() {
        MutableObjectList mutableObjectList = this.builders;
        if (mutableObjectList == null) {
            mutableObjectList = null;
        }
        return (DirectionalEffectBuilderScopeImpl) mutableObjectList.get(0);
    }

    public final DirectionalEffectBuilderScopeImpl getReverseBuilder() {
        MutableObjectList mutableObjectList = this.builders;
        if (mutableObjectList == null) {
            mutableObjectList = null;
        }
        return (DirectionalEffectBuilderScopeImpl) mutableObjectList.get(1);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public final int mo52roundToPx0680j_4(float f) {
        return this.$$delegate_0.mo52roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public final float mo53toDpGaN1DYA(long j) {
        return this.$$delegate_0.mo53toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo54toDpu2uoSUM(float f) {
        return this.$$delegate_0.mo54toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public final long mo56toDpSizekrfVVM(long j) {
        return this.$$delegate_0.mo56toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public final float mo57toPxR2X_6o(long j) {
        return this.$$delegate_0.mo57toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public final float mo58toPx0680j_4(float f) {
        return this.$$delegate_0.mo58toPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public final long mo59toSizeXkaWNTQ(long j) {
        return this.$$delegate_0.mo59toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public final long mo60toSp0xMU5do(float f) {
        return this.$$delegate_0.mo60toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public final long mo61toSpkPz2Gy4(float f) {
        return this.$$delegate_0.mo61toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo55toDpu2uoSUM(int i) {
        return this.$$delegate_0.mo55toDpu2uoSUM(i);
    }
}
