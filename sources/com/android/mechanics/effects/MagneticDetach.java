package com.android.mechanics.effects;

import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import com.android.mechanics.haptics.BreakpointHaptics$None;
import com.android.mechanics.haptics.SegmentHaptics$None;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.ChangeSegmentHandlers;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.Effect;
import com.android.mechanics.spec.builder.EffectPlacemenType;
import com.android.mechanics.spec.builder.EffectPlacement;
import com.android.mechanics.spec.builder.MotionBuilderContext;
import com.android.mechanics.spec.builder.MotionSpecBuilderImpl;
import com.android.mechanics.spring.SpringParametersKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MagneticDetach implements Effect {
    public float attachPosition;
    public float attachScale;
    public long attachSpring;
    public float detachPosition;
    public long detachSpring;
    public SemanticKey semanticAttachedValue;
    public SemanticKey semanticState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Defaults {
        public static final SemanticKey AttachDetachState = new SemanticKey(new Object(), State.class.getSimpleName());
        public static final SemanticKey AttachedValue = new SemanticKey(new Object(), "Float");
        public static final float DetachPosition = Dp.m739constructorimpl(80);
        public static final float AttachPosition = Dp.m739constructorimpl(40);
        public static final long Spring = SpringParametersKt.SpringParameters(800.0f, 0.95f);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State Attached;
        public static final State Detached;

        static {
            State state = new State("Attached", 0);
            Attached = state;
            State state2 = new State("Detached", 1);
            Detached = state2;
            State[] stateArr = {state, state2};
            $VALUES = stateArr;
            EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    @Override // com.android.mechanics.spec.builder.Effect
    /* JADX INFO: renamed from: createSpec-5bR-uw0, reason: not valid java name */
    public final void mo872createSpec5bRuw0(MotionSpecBuilderImpl motionSpecBuilderImpl, float f, BreakpointKey breakpointKey, float f2, BreakpointKey breakpointKey2, long j) {
        MotionBuilderContext motionBuilderContext = motionSpecBuilderImpl.$$delegate_0;
        Mapping mapping = motionSpecBuilderImpl.baseMapping;
        float f3 = this.attachScale;
        SemanticKey semanticKey = this.semanticAttachedValue;
        SemanticKey semanticKey2 = this.semanticState;
        float f4 = this.attachPosition;
        EffectPlacemenType effectPlacemenTypeM890getTypeimpl = EffectPlacement.m890getTypeimpl(j);
        EffectPlacemenType effectPlacemenType = EffectPlacemenType.Before;
        Function4 function4 = ChangeSegmentHandlers.DirectionChangePreservesCurrentValue;
        Function4 function42 = ChangeSegmentHandlers.PreventDirectionChangeWithinCurrentSegment;
        SegmentHaptics$None segmentHaptics$None = SegmentHaptics$None.INSTANCE;
        if (effectPlacemenTypeM890getTypeimpl == effectPlacemenType) {
            float map = mapping.map(f2);
            float map2 = mapping.map(f);
            float fMo58toPx0680j_4 = f2 - motionBuilderContext.mo58toPx0680j_4(f4);
            float map3 = mapping.map(fMo58toPx0680j_4);
            List listAsList = Arrays.asList(SemanticValueKt.with(semanticKey2, State.Attached), SemanticValueKt.with(semanticKey, Float.valueOf(map)));
            List listAsList2 = Arrays.asList(SemanticValueKt.with(semanticKey2, State.Detached), SemanticValueKt.with(semanticKey, null));
            float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(map2, map, 0.3f, map);
            float fM2 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(map3, map, f3, map);
            BreakpointKey breakpointKey3 = new BreakpointKey("attach", 2);
            Mapping.Companion.getClass();
            Mapping mappingLinear = Mapping.Companion.Linear(f, fM, f2, map);
            MagneticDetach$$ExternalSyntheticLambda0 magneticDetach$$ExternalSyntheticLambda0 = new MagneticDetach$$ExternalSyntheticLambda0();
            magneticDetach$$ExternalSyntheticLambda0.f$0 = this;
            magneticDetach$$ExternalSyntheticLambda0.f$1 = listAsList2;
            VarHandle.storeStoreFence();
            motionSpecBuilderImpl.backward(mappingLinear, listAsList, magneticDetach$$ExternalSyntheticLambda0);
            MagneticDetach$$ExternalSyntheticLambda1 magneticDetach$$ExternalSyntheticLambda1 = new MagneticDetach$$ExternalSyntheticLambda1();
            magneticDetach$$ExternalSyntheticLambda1.f$0 = this;
            magneticDetach$$ExternalSyntheticLambda1.f$1 = fMo58toPx0680j_4;
            magneticDetach$$ExternalSyntheticLambda1.f$2 = fM2;
            magneticDetach$$ExternalSyntheticLambda1.f$3 = map;
            magneticDetach$$ExternalSyntheticLambda1.f$4 = breakpointKey3;
            magneticDetach$$ExternalSyntheticLambda1.f$5 = listAsList;
            VarHandle.storeStoreFence();
            motionSpecBuilderImpl.forward(mapping, segmentHaptics$None, listAsList2, magneticDetach$$ExternalSyntheticLambda1);
            SegmentKey segmentKey = new SegmentKey(breakpointKey, breakpointKey2, InputDirection.Min);
            InputDirection inputDirection = InputDirection.Max;
            SegmentKey segmentKey2 = new SegmentKey(breakpointKey, breakpointKey3, inputDirection);
            SegmentKey segmentKey3 = new SegmentKey(breakpointKey3, breakpointKey2, inputDirection);
            motionSpecBuilderImpl.addSegmentHandler(segmentKey, function42);
            motionSpecBuilderImpl.addSegmentHandler(segmentKey2, function42);
            motionSpecBuilderImpl.addSegmentHandler(segmentKey3, function4);
            return;
        }
        EffectPlacement.m890getTypeimpl(j);
        float map4 = mapping.map(f);
        float map5 = mapping.map(f2);
        float fMo58toPx0680j_42 = motionBuilderContext.mo58toPx0680j_4(f4) + f;
        float map6 = mapping.map(fMo58toPx0680j_42);
        List listAsList3 = Arrays.asList(SemanticValueKt.with(semanticKey2, State.Attached), SemanticValueKt.with(semanticKey, Float.valueOf(map4)));
        List listAsList4 = Arrays.asList(SemanticValueKt.with(semanticKey2, State.Detached), SemanticValueKt.with(semanticKey, null));
        float fM3 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(map5, map4, 0.3f, map4);
        float fM4 = AndroidFlingSpline$$ExternalSyntheticOutline0.m(map6, map4, f3, map4);
        BreakpointKey breakpointKey4 = new BreakpointKey("attach", 2);
        Mapping.Companion.getClass();
        Mapping mappingLinear2 = Mapping.Companion.Linear(f, map4, f2, fM3);
        MagneticDetach$$ExternalSyntheticLambda2 magneticDetach$$ExternalSyntheticLambda2 = new MagneticDetach$$ExternalSyntheticLambda2();
        magneticDetach$$ExternalSyntheticLambda2.f$0 = this;
        magneticDetach$$ExternalSyntheticLambda2.f$1 = listAsList4;
        BreakpointHaptics$None breakpointHaptics$None = BreakpointHaptics$None.INSTANCE;
        magneticDetach$$ExternalSyntheticLambda2.f$2 = breakpointHaptics$None;
        VarHandle.storeStoreFence();
        motionSpecBuilderImpl.forward(mappingLinear2, segmentHaptics$None, listAsList3, magneticDetach$$ExternalSyntheticLambda2);
        Mapping mappingLinear3 = Mapping.Companion.Linear(f, map4, fMo58toPx0680j_42, fM4);
        MagneticDetach$$ExternalSyntheticLambda3 magneticDetach$$ExternalSyntheticLambda3 = new MagneticDetach$$ExternalSyntheticLambda3();
        magneticDetach$$ExternalSyntheticLambda3.f$0 = this;
        magneticDetach$$ExternalSyntheticLambda3.f$1 = motionSpecBuilderImpl;
        magneticDetach$$ExternalSyntheticLambda3.f$2 = fMo58toPx0680j_42;
        magneticDetach$$ExternalSyntheticLambda3.f$3 = breakpointKey4;
        magneticDetach$$ExternalSyntheticLambda3.f$4 = listAsList4;
        magneticDetach$$ExternalSyntheticLambda3.f$5 = breakpointHaptics$None;
        VarHandle.storeStoreFence();
        motionSpecBuilderImpl.backward(mappingLinear3, listAsList3, magneticDetach$$ExternalSyntheticLambda3);
        SegmentKey segmentKey4 = new SegmentKey(breakpointKey, breakpointKey2, InputDirection.Max);
        InputDirection inputDirection2 = InputDirection.Min;
        SegmentKey segmentKey5 = new SegmentKey(breakpointKey4, breakpointKey2, inputDirection2);
        SegmentKey segmentKey6 = new SegmentKey(breakpointKey, breakpointKey4, inputDirection2);
        motionSpecBuilderImpl.addSegmentHandler(segmentKey4, function42);
        motionSpecBuilderImpl.addSegmentHandler(segmentKey5, function42);
        motionSpecBuilderImpl.addSegmentHandler(segmentKey6, function4);
    }

    public final float intrinsicSize(MotionSpecBuilderImpl motionSpecBuilderImpl) {
        return motionSpecBuilderImpl.$$delegate_0.mo58toPx0680j_4(this.detachPosition);
    }
}
