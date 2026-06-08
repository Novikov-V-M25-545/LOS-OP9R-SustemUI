package com.android.systemui.shared.clocks;

import android.content.res.Resources;
import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.animation.GSFAxes;
import com.android.systemui.customization.clocks.ClockContext;
import com.android.systemui.customization.clocks.utils.FontUtils;
import com.android.systemui.plugins.keyguard.ui.clocks.AxisPresetConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.AxisType;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockConfig;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListeners;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFontAxis;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.android.systemui.plugins.keyguard.ui.clocks.ThemeConfig;
import com.android.systemui.shared.clocks.FlexClockFaceController;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockController implements ClockController {
    public static final List BASE_PRESETS;
    public static final List FONT_AXES;
    public static final ClockAxisStyle LEGACY_FLEX_SETTINGS;
    public ClockContext clockCtx;
    public Lazy config$delegate;
    public ClockEventListeners eventListeners;
    public FlexClockController$events$1 events;
    public FlexClockFaceController largeClock;
    public FlexClockFaceController smallClock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static AxisPresetConfig.Group buildPresetGroup(Resources resources, boolean z) {
            float f;
            if (z) {
                AxisDefinition axisDefinition = GSFAxes.WEIGHT;
                f = 100.0f;
            } else {
                AxisDefinition axisDefinition2 = GSFAxes.WEIGHT;
                f = 0.0f;
            }
            List<ClockAxisStyle> list = FlexClockController.BASE_PRESETS;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ClockAxisStyle clockAxisStyle : list) {
                FlexClockController$Companion$$ExternalSyntheticLambda0 flexClockController$Companion$$ExternalSyntheticLambda0 = new FlexClockController$Companion$$ExternalSyntheticLambda0();
                flexClockController$Companion$$ExternalSyntheticLambda0.f$0 = f;
                VarHandle.storeStoreFence();
                arrayList.add(clockAxisStyle.copy(flexClockController$Companion$$ExternalSyntheticLambda0));
            }
            return new AxisPresetConfig.Group(arrayList, resources.getDrawable(R.drawable.clock_default_thumbnail, null));
        }

        public static List getDefaultAxes(ClockSettings clockSettings) {
            return Intrinsics.areEqual(clockSettings.getClockId(), "DIGITAL_CLOCK_FLEX") ? ClockFontAxis.Companion.merge(FlexClockController.FONT_AXES, FlexClockController.LEGACY_FLEX_SETTINGS) : FlexClockController.FONT_AXES;
        }
    }

    static {
        AxisDefinition axisDefinition = GSFAxes.WEIGHT;
        AxisType axisType = AxisType.Float;
        ClockFontAxis clockAxis = FontUtils.toClockAxis(axisDefinition, axisType, Float.valueOf(500.0f), "Weight", "Glyph Weight");
        AxisDefinition axisDefinition2 = GSFAxes.WIDTH;
        Float fValueOf = Float.valueOf(100.0f);
        ClockFontAxis clockAxis2 = FontUtils.toClockAxis(axisDefinition2, axisType, fValueOf, "Width", "Glyph Width");
        AxisDefinition axisDefinition3 = GSFAxes.ROUND;
        AxisType axisType2 = AxisType.Boolean;
        FONT_AXES = Arrays.asList(clockAxis, clockAxis2, FontUtils.toClockAxis(axisDefinition3, axisType2, fValueOf, "Round", "Glyph Roundness"), FontUtils.toClockAxis(GSFAxes.SLANT, axisType2, Float.valueOf(0.0f), "Slant", "Glyph Slant"));
        final int i = 0;
        LEGACY_FLEX_SETTINGS = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = i;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle = (ClockAxisStyle) obj;
                switch (i2) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 600.0f);
                        clockAxisStyle.put("wdth", 100.0f);
                        clockAxisStyle.put("ROND", 100.0f);
                        clockAxisStyle.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 800.0f);
                        clockAxisStyle.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 700.0f);
                        clockAxisStyle.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 600.0f);
                        clockAxisStyle.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 500.0f);
                        clockAxisStyle.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 400.0f);
                        clockAxisStyle.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 300.0f);
                        clockAxisStyle.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle.put("wght", 200.0f);
                        clockAxisStyle.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i2 = 1;
        ClockAxisStyle clockAxisStyle = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i2;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle2 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 600.0f);
                        clockAxisStyle2.put("wdth", 100.0f);
                        clockAxisStyle2.put("ROND", 100.0f);
                        clockAxisStyle2.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 800.0f);
                        clockAxisStyle2.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 700.0f);
                        clockAxisStyle2.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 600.0f);
                        clockAxisStyle2.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 500.0f);
                        clockAxisStyle2.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 400.0f);
                        clockAxisStyle2.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 300.0f);
                        clockAxisStyle2.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle2.put("wght", 200.0f);
                        clockAxisStyle2.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i3 = 2;
        ClockAxisStyle clockAxisStyle2 = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i3;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle22 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        clockAxisStyle22.put("ROND", 100.0f);
                        clockAxisStyle22.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 800.0f);
                        clockAxisStyle22.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 700.0f);
                        clockAxisStyle22.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 500.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 400.0f);
                        clockAxisStyle22.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 300.0f);
                        clockAxisStyle22.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 200.0f);
                        clockAxisStyle22.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i4 = 3;
        ClockAxisStyle clockAxisStyle3 = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i4;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle22 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        clockAxisStyle22.put("ROND", 100.0f);
                        clockAxisStyle22.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 800.0f);
                        clockAxisStyle22.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 700.0f);
                        clockAxisStyle22.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 500.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 400.0f);
                        clockAxisStyle22.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 300.0f);
                        clockAxisStyle22.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 200.0f);
                        clockAxisStyle22.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i5 = 4;
        ClockAxisStyle clockAxisStyle4 = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i5;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle22 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        clockAxisStyle22.put("ROND", 100.0f);
                        clockAxisStyle22.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 800.0f);
                        clockAxisStyle22.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 700.0f);
                        clockAxisStyle22.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 500.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 400.0f);
                        clockAxisStyle22.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 300.0f);
                        clockAxisStyle22.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 200.0f);
                        clockAxisStyle22.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i6 = 5;
        ClockAxisStyle clockAxisStyle5 = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i6;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle22 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        clockAxisStyle22.put("ROND", 100.0f);
                        clockAxisStyle22.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 800.0f);
                        clockAxisStyle22.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 700.0f);
                        clockAxisStyle22.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 500.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 400.0f);
                        clockAxisStyle22.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 300.0f);
                        clockAxisStyle22.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 200.0f);
                        clockAxisStyle22.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i7 = 6;
        ClockAxisStyle clockAxisStyle6 = new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i7;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle22 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        clockAxisStyle22.put("ROND", 100.0f);
                        clockAxisStyle22.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 800.0f);
                        clockAxisStyle22.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 700.0f);
                        clockAxisStyle22.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 500.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 400.0f);
                        clockAxisStyle22.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 300.0f);
                        clockAxisStyle22.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 200.0f);
                        clockAxisStyle22.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        });
        final int i8 = 7;
        List<ClockAxisStyle> listAsList = Arrays.asList(clockAxisStyle, clockAxisStyle2, clockAxisStyle3, clockAxisStyle4, clockAxisStyle5, clockAxisStyle6, new ClockAxisStyle(new Function1() { // from class: com.android.systemui.shared.clocks.FlexClockController$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i22 = i8;
                Unit unit = Unit.INSTANCE;
                ClockAxisStyle clockAxisStyle22 = (ClockAxisStyle) obj;
                switch (i22) {
                    case 0:
                        AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        clockAxisStyle22.put("ROND", 100.0f);
                        clockAxisStyle22.put("slnt", 0.0f);
                        break;
                    case 1:
                        AxisDefinition axisDefinition5 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 800.0f);
                        clockAxisStyle22.put("wdth", 30.0f);
                        break;
                    case 2:
                        AxisDefinition axisDefinition6 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 700.0f);
                        clockAxisStyle22.put("wdth", 55.0f);
                        break;
                    case 3:
                        AxisDefinition axisDefinition7 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 600.0f);
                        clockAxisStyle22.put("wdth", 80.0f);
                        break;
                    case 4:
                        AxisDefinition axisDefinition8 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 500.0f);
                        clockAxisStyle22.put("wdth", 100.0f);
                        break;
                    case 5:
                        AxisDefinition axisDefinition9 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 400.0f);
                        clockAxisStyle22.put("wdth", 108.0f);
                        break;
                    case 6:
                        AxisDefinition axisDefinition10 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 300.0f);
                        clockAxisStyle22.put("wdth", 116.0f);
                        break;
                    default:
                        AxisDefinition axisDefinition11 = GSFAxes.WEIGHT;
                        clockAxisStyle22.put("wght", 200.0f);
                        clockAxisStyle22.put("wdth", 120.0f);
                        break;
                }
                return unit;
            }
        }));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsList, 10));
        for (ClockAxisStyle clockAxisStyle7 : listAsList) {
            AxisDefinition axisDefinition4 = GSFAxes.WEIGHT;
            clockAxisStyle7.put("slnt", 0.0f);
            clockAxisStyle7.put("ROND", 0.0f);
            arrayList.add(clockAxisStyle7);
        }
        BASE_PRESETS = arrayList;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final ClockConfig getConfig() {
        return (ClockConfig) this.config$delegate.getValue();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final ClockEventListeners getEventListeners() {
        return this.eventListeners;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final ClockEvents getEvents() {
        return this.events;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final ClockFaceController getLargeClock() {
        return this.largeClock;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final ClockFaceController getSmallClock() {
        return this.smallClock;
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final void initialize(boolean z, float f, float f2) {
        FlexClockFaceController flexClockFaceController = this.smallClock;
        FlexClockViewController flexClockViewController = flexClockFaceController.layerController;
        FlexClockController$initialize$1$1 flexClockController$initialize$1$1 = new FlexClockController$initialize$1$1(0);
        flexClockController$initialize$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        flexClockViewController.setOnViewBoundsChanged(flexClockController$initialize$1$1);
        FlexClockViewController flexClockViewController2 = flexClockFaceController.layerController;
        FlexClockController$initialize$1$1 flexClockController$initialize$1$12 = new FlexClockController$initialize$1$1(1);
        flexClockController$initialize$1$12.this$0 = this;
        VarHandle.storeStoreFence();
        flexClockViewController2.setOnViewMaxSizeChanged(flexClockController$initialize$1$12);
        FlexClockFaceController.FlexClockFaceEvents flexClockFaceEvents = flexClockFaceController.events;
        flexClockFaceEvents.onThemeChanged(ThemeConfig.copy$default(flexClockFaceController.theme, z, null, 2, null));
        FlexClockFaceController$animations$1 flexClockFaceController$animations$1 = flexClockFaceController.animations;
        ClockSettings clockSettings = this.clockCtx.settings;
        flexClockFaceController$animations$1.onFontAxesChanged(clockSettings.getAxes());
        flexClockFaceController$animations$1.doze(f);
        flexClockFaceController$animations$1.fold(f2);
        flexClockFaceEvents.onTimeTick();
        FlexClockFaceController flexClockFaceController2 = this.largeClock;
        FlexClockViewController flexClockViewController3 = flexClockFaceController2.layerController;
        FlexClockController$initialize$1$1 flexClockController$initialize$1$13 = new FlexClockController$initialize$1$1(2);
        flexClockController$initialize$1$13.this$0 = this;
        VarHandle.storeStoreFence();
        flexClockViewController3.setOnViewBoundsChanged(flexClockController$initialize$1$13);
        FlexClockViewController flexClockViewController4 = flexClockFaceController2.layerController;
        FlexClockController$initialize$1$1 flexClockController$initialize$1$14 = new FlexClockController$initialize$1$1(3);
        flexClockController$initialize$1$14.this$0 = this;
        VarHandle.storeStoreFence();
        flexClockViewController4.setOnViewMaxSizeChanged(flexClockController$initialize$1$14);
        FlexClockFaceController.FlexClockFaceEvents flexClockFaceEvents2 = flexClockFaceController2.events;
        flexClockFaceEvents2.onThemeChanged(ThemeConfig.copy$default(flexClockFaceController2.theme, z, null, 2, null));
        FlexClockFaceController$animations$1 flexClockFaceController$animations$12 = flexClockFaceController2.animations;
        flexClockFaceController$animations$12.onFontAxesChanged(clockSettings.getAxes());
        flexClockFaceController$animations$12.doze(f);
        flexClockFaceController$animations$12.fold(f2);
        flexClockFaceEvents2.onTimeTick();
    }

    @Override // com.android.systemui.plugins.keyguard.ui.clocks.ClockController
    public final void dump(PrintWriter printWriter) {
    }
}
