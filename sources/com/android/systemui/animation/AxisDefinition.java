package com.android.systemui.animation;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AxisDefinition {
    public final float animationStep;
    public final float defaultValue;
    public final float maxValue;
    public final float minValue;
    public final String tag;

    public AxisDefinition(String str, float f, float f2, float f3, float f4) {
        this.tag = str;
        this.minValue = f;
        this.defaultValue = f2;
        this.maxValue = f3;
        this.animationStep = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AxisDefinition)) {
            return false;
        }
        AxisDefinition axisDefinition = (AxisDefinition) obj;
        return Intrinsics.areEqual(this.tag, axisDefinition.tag) && Float.compare(this.minValue, axisDefinition.minValue) == 0 && Float.compare(this.defaultValue, axisDefinition.defaultValue) == 0 && Float.compare(this.maxValue, axisDefinition.maxValue) == 0 && Float.compare(this.animationStep, axisDefinition.animationStep) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.animationStep) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(this.tag.hashCode() * 31, this.minValue, 31), this.defaultValue, 31), this.maxValue, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AxisDefinition(tag=");
        sb.append(this.tag);
        sb.append(", minValue=");
        sb.append(this.minValue);
        sb.append(", defaultValue=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sb, this.defaultValue, ", maxValue=", this.maxValue, ", animationStep=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(sb, this.animationStep, ")");
    }
}
