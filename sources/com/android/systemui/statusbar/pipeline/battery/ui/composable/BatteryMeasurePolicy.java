package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.foundation.ImageKt$Image$1$1$$ExternalSyntheticLambda0;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryFrame;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class LayoutId {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Attribution extends LayoutId {
            public BatteryGlyph wrapped;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Attribution) && Intrinsics.areEqual(this.wrapped, ((Attribution) obj).wrapped);
            }

            public final int hashCode() {
                return this.wrapped.hashCode();
            }

            public final String toString() {
                return "Attribution(wrapped=" + this.wrapped + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Cap extends LayoutId {
            public static final Cap INSTANCE = new Cap();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Cap);
            }

            public final int hashCode() {
                return 2140287660;
            }

            public final String toString() {
                return "Cap";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Frame extends LayoutId {
            public static final Frame INSTANCE = new Frame();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Frame);
            }

            public final int hashCode() {
                return -469627449;
            }

            public final String toString() {
                return "Frame";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class FrameCircle extends LayoutId {
            public static final FrameCircle INSTANCE = new FrameCircle();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FrameCircle);
            }

            public final int hashCode() {
                return -1563556489;
            }

            public final String toString() {
                return "FrameCircle";
            }
        }
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        LayoutId.FrameCircle frameCircle;
        Placeable placeableMo549measureBRTryo0;
        Object obj;
        Object obj2;
        char c;
        Placeable placeableMo549measureBRTryo02;
        Object obj3;
        int size = list.size();
        int i = 0;
        while (true) {
            frameCircle = LayoutId.FrameCircle.INSTANCE;
            placeableMo549measureBRTryo0 = null;
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            Measurable measurable = (Measurable) obj;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), LayoutId.Frame.INSTANCE) || Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), frameCircle)) {
                break;
            }
            i++;
        }
        Measurable measurable2 = (Measurable) obj;
        if (measurable2 == null) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
        }
        float fM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j) / 13.0f;
        PathSpec pathSpec = BatteryFrame.bodyPathSpec;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(pathSpec.viewportWidth * fM725getMaxHeightimpl)) << 32) | (((long) Float.floatToRawIntBits(pathSpec.viewportHeight * fM725getMaxHeightimpl)) & 4294967295L);
        int iRoundToInt = Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), frameCircle) ? MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))) : MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        int iRoundToInt2 = Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), frameCircle) ? MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))) : MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
        int i2 = (int) (jFloatToRawIntBits & 4294967295L);
        Placeable placeableMo549measureBRTryo03 = measurable2.mo549measureBRTryo0(Constraints.m718copyZbe2FdA(iRoundToInt, iRoundToInt2, MathKt.roundToInt(Float.intBitsToFloat(i2)), MathKt.roundToInt(Float.intBitsToFloat(i2))));
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj2), LayoutId.Cap.INSTANCE)) {
                break;
            }
            i3++;
        }
        Measurable measurable3 = (Measurable) obj2;
        if (measurable3 != null) {
            PathSpec pathSpec2 = BatteryFrame.capPathSpec;
            c = ' ';
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(pathSpec2.viewportHeight * fM725getMaxHeightimpl)) & 4294967295L) | (((long) Float.floatToRawIntBits(pathSpec2.viewportWidth * fM725getMaxHeightimpl)) << 32);
            int iRoundToInt3 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)));
            int iRoundToInt4 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)));
            placeableMo549measureBRTryo02 = measurable3.mo549measureBRTryo0(Constraints.m718copyZbe2FdA(iRoundToInt3, iRoundToInt3, iRoundToInt4, iRoundToInt4));
        } else {
            c = ' ';
            placeableMo549measureBRTryo02 = null;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (LayoutIdKt.getLayoutId((Measurable) obj3) instanceof LayoutId.Attribution) {
                break;
            }
            i4++;
        }
        Measurable measurable4 = (Measurable) obj3;
        if (measurable4 != null) {
            BatteryGlyph batteryGlyph = ((LayoutId.Attribution) LayoutIdKt.getLayoutId(measurable4)).wrapped;
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(batteryGlyph.getWidth() * fM725getMaxHeightimpl)) << c) | (((long) Float.floatToRawIntBits(batteryGlyph.getHeight() * fM725getMaxHeightimpl)) & 4294967295L);
            int iRoundToInt5 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> c)));
            int iRoundToInt6 = MathKt.roundToInt(Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)));
            placeableMo549measureBRTryo0 = measurable4.mo549measureBRTryo0(Constraints.m718copyZbe2FdA(iRoundToInt5, iRoundToInt5, iRoundToInt6, iRoundToInt6));
        }
        int iRoundToInt7 = placeableMo549measureBRTryo03.width;
        if (placeableMo549measureBRTryo0 != null) {
            iRoundToInt7 += MathKt.roundToInt(((double) placeableMo549measureBRTryo0.width) * 0.8d);
        } else if (placeableMo549measureBRTryo02 != null) {
            iRoundToInt7 += MathKt.roundToInt(fM725getMaxHeightimpl) + placeableMo549measureBRTryo02.width;
        }
        int iRoundToInt8 = MathKt.roundToInt(Float.intBitsToFloat(i2));
        BatteryMeasurePolicy$$ExternalSyntheticLambda0 batteryMeasurePolicy$$ExternalSyntheticLambda0 = new BatteryMeasurePolicy$$ExternalSyntheticLambda0();
        batteryMeasurePolicy$$ExternalSyntheticLambda0.f$0 = measureScope;
        batteryMeasurePolicy$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
        batteryMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo02;
        batteryMeasurePolicy$$ExternalSyntheticLambda0.f$3 = fM725getMaxHeightimpl;
        batteryMeasurePolicy$$ExternalSyntheticLambda0.f$4 = placeableMo549measureBRTryo03;
        batteryMeasurePolicy$$ExternalSyntheticLambda0.f$5 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iRoundToInt7, iRoundToInt8, null, batteryMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }
}
