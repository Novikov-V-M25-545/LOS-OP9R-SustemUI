package com.android.systemui.shared.clocks.view;

import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.animation.GSFAxes;
import com.android.systemui.customization.clocks.view.DigitalClockTextView;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockTextView extends DigitalClockTextView {
    public static final Pair AOD_WEIGHT_AXIS;
    public static final Companion Companion = null;
    public static final Pair FLEX_AOD_LARGE_WEIGHT_AXIS;
    public static final Pair FLEX_AOD_SMALL_WEIGHT_AXIS;
    public static final Pair FLEX_AOD_WIDTH_AXIS;
    public static final Pair FLEX_LS_WEIGHT_AXIS;
    public static final Pair FLEX_LS_WIDTH_AXIS;
    public static final Pair FLEX_ROUND_AXIS;
    public static final Pair LS_WEIGHT_AXIS;
    public static final Pair ROUND_AXIS;
    public static final Pair SLANT_AXIS;
    public static final Pair WIDTH_AXIS;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final ClockAxisStyle access$fromAxes(Pair... pairArr) {
            Companion companion = FlexClockTextView.Companion;
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(new Pair(((AxisDefinition) pair.component1()).tag, Float.valueOf(((Number) pair.component2()).floatValue())));
            }
            return new ClockAxisStyle(MapsKt.toMap(arrayList));
        }
    }

    static {
        AxisDefinition axisDefinition = GSFAxes.WEIGHT;
        LS_WEIGHT_AXIS = new Pair(axisDefinition, Float.valueOf(400.0f));
        AOD_WEIGHT_AXIS = new Pair(axisDefinition, Float.valueOf(200.0f));
        AxisDefinition axisDefinition2 = GSFAxes.WEIGHT;
        AxisDefinition axisDefinition3 = GSFAxes.WIDTH;
        WIDTH_AXIS = new Pair(axisDefinition3, Float.valueOf(85.0f));
        AxisDefinition axisDefinition4 = GSFAxes.ROUND;
        Float fValueOf = Float.valueOf(0.0f);
        ROUND_AXIS = new Pair(axisDefinition4, fValueOf);
        SLANT_AXIS = new Pair(GSFAxes.SLANT, fValueOf);
        FLEX_LS_WEIGHT_AXIS = new Pair(axisDefinition, Float.valueOf(600.0f));
        FLEX_AOD_LARGE_WEIGHT_AXIS = new Pair(axisDefinition, Float.valueOf(74.0f));
        FLEX_AOD_SMALL_WEIGHT_AXIS = new Pair(axisDefinition, Float.valueOf(133.0f));
        Float fValueOf2 = Float.valueOf(100.0f);
        FLEX_LS_WIDTH_AXIS = new Pair(axisDefinition3, fValueOf2);
        FLEX_AOD_WIDTH_AXIS = new Pair(axisDefinition3, Float.valueOf(43.0f));
        FLEX_ROUND_AXIS = new Pair(axisDefinition4, fValueOf2);
    }

    public static DigitalClockTextView.FontVariations buildFontVariations(ClockAxisStyle clockAxisStyle, ClockAxisStyle clockAxisStyle2) {
        String fVar = clockAxisStyle.toFVar();
        String fVar2 = clockAxisStyle2.toFVar();
        String fVar3 = DigitalClockTextView.buildAnimationTargetVariation(DigitalClockTextView.FIDGET_DISTS, clockAxisStyle).toFVar();
        List list = DigitalClockTextView.CHARGE_DISTS;
        String fVar4 = DigitalClockTextView.buildAnimationTargetVariation(list, clockAxisStyle).toFVar();
        String fVar5 = DigitalClockTextView.buildAnimationTargetVariation(list, clockAxisStyle2).toFVar();
        DigitalClockTextView.FontVariations fontVariations = new DigitalClockTextView.FontVariations();
        fontVariations.lockscreen = fVar;
        fontVariations.doze = fVar2;
        fontVariations.chargeLockscreen = fVar4;
        fontVariations.chargeDoze = fVar5;
        fontVariations.fidget = fVar3;
        VarHandle.storeStoreFence();
        return fontVariations;
    }

    public final ClockAxisStyle getFixedAodAxes() {
        return !Intrinsics.areEqual(this.clockCtx.settings.getClockId(), "DIGITAL_CLOCK_FLEX") ? Companion.access$fromAxes(AOD_WEIGHT_AXIS, WIDTH_AXIS) : this.isLargeClock ? Companion.access$fromAxes(FLEX_AOD_LARGE_WEIGHT_AXIS, FLEX_AOD_WIDTH_AXIS) : Companion.access$fromAxes(FLEX_AOD_SMALL_WEIGHT_AXIS, FLEX_AOD_WIDTH_AXIS);
    }
}
