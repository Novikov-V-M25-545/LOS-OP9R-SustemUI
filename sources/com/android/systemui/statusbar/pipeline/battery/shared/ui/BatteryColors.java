package com.android.systemui.statusbar.pipeline.battery.shared.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface BatteryColors {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DarkTheme implements BatteryColors {
        public static final long highAlphaBg;
        public static final long lowAlphaBg;
        public final long attribution = Color.White;
        public final long backgroundOnly = lowAlphaBg;
        public final long backgroundWithGlyph = highAlphaBg;
        public final long glyph;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Charging extends DarkTheme {
            public static final Charging INSTANCE = new Charging();
            public static final long fill = ColorKt.Color(4279815239L);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Charging);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return 697650351;
            }

            public final String toString() {
                return "Charging";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Default extends DarkTheme {
            public static final Default INSTANCE = new Default();
            public static final long fill = Color.White;

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Default);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -2081248189;
            }

            public final String toString() {
                return "Default";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Error extends DarkTheme {
            public static final Error INSTANCE = new Error();
            public static final long fill = ColorKt.Color(4294905345L);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Error);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -1140506486;
            }

            public final String toString() {
                return "Error";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PowerSave extends DarkTheme {
            public static final PowerSave INSTANCE = new PowerSave();
            public static final long fill = ColorKt.Color(4294953239L);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PowerSave);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -572452444;
            }

            public final String toString() {
                return "PowerSave";
            }
        }

        static {
            long j = Color.White;
            lowAlphaBg = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.45f, Color.m439getColorSpaceimpl(j));
            highAlphaBg = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.55f, Color.m439getColorSpaceimpl(j));
        }

        public DarkTheme() {
            long j = Color.Black;
            this.glyph = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.75f, Color.m439getColorSpaceimpl(j));
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getAttribution-0d7_KjU */
        public final long mo2583getAttribution0d7_KjU() {
            return this.attribution;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getBackgroundOnly-0d7_KjU */
        public final long mo2584getBackgroundOnly0d7_KjU() {
            return this.backgroundOnly;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getBackgroundWithGlyph-0d7_KjU */
        public final long mo2585getBackgroundWithGlyph0d7_KjU() {
            return this.backgroundWithGlyph;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getGlyph-0d7_KjU */
        public final long mo2587getGlyph0d7_KjU() {
            return this.glyph;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class LightTheme implements BatteryColors {
        public static final long highAlphaBg;
        public static final long lowAlphaBg;
        public final long attribution;
        public final long backgroundOnly;
        public final long backgroundWithGlyph;
        public final long glyph;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Charging extends LightTheme {
            public static final Charging INSTANCE = new Charging();
            public static final long fill = ColorKt.Color(4279815239L);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Charging);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -290372183;
            }

            public final String toString() {
                return "Charging";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Default extends LightTheme {
            public static final Default INSTANCE = new Default();
            public static final long backgroundWithGlyph;
            public static final long fill;
            public static final long glyph;

            static {
                long j = Color.White;
                glyph = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.9f, Color.m439getColorSpaceimpl(j));
                fill = Color.Black;
                backgroundWithGlyph = LightTheme.highAlphaBg;
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Default);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getBackgroundWithGlyph-0d7_KjU */
            public final long mo2585getBackgroundWithGlyph0d7_KjU() {
                return backgroundWithGlyph;
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors.LightTheme, com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getGlyph-0d7_KjU */
            public final long mo2587getGlyph0d7_KjU() {
                return glyph;
            }

            public final int hashCode() {
                return -1420383223;
            }

            public final String toString() {
                return "Default";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Error extends LightTheme {
            public static final Error INSTANCE = new Error();
            public static final long fill = ColorKt.Color(4294905345L);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Error);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return 567441872;
            }

            public final String toString() {
                return "Error";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class PowerSave extends LightTheme {
            public static final PowerSave INSTANCE = new PowerSave();
            public static final long fill = ColorKt.Color(4294953239L);

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof PowerSave);
            }

            @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
            /* JADX INFO: renamed from: getFill-0d7_KjU */
            public final long mo2586getFill0d7_KjU() {
                return fill;
            }

            public final int hashCode() {
                return -1136379926;
            }

            public final String toString() {
                return "PowerSave";
            }
        }

        static {
            long j = Color.Black;
            lowAlphaBg = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.2f, Color.m439getColorSpaceimpl(j));
            highAlphaBg = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.55f, Color.m439getColorSpaceimpl(j));
        }

        public LightTheme() {
            long j = Color.Black;
            this.attribution = j;
            this.glyph = ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.75f, Color.m439getColorSpaceimpl(j));
            long j2 = lowAlphaBg;
            this.backgroundOnly = j2;
            this.backgroundWithGlyph = j2;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getAttribution-0d7_KjU */
        public final long mo2583getAttribution0d7_KjU() {
            return this.attribution;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getBackgroundOnly-0d7_KjU */
        public final long mo2584getBackgroundOnly0d7_KjU() {
            return this.backgroundOnly;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getBackgroundWithGlyph-0d7_KjU */
        public long mo2585getBackgroundWithGlyph0d7_KjU() {
            return this.backgroundWithGlyph;
        }

        @Override // com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors
        /* JADX INFO: renamed from: getGlyph-0d7_KjU */
        public long mo2587getGlyph0d7_KjU() {
            return this.glyph;
        }
    }

    /* JADX INFO: renamed from: getAttribution-0d7_KjU, reason: not valid java name */
    long mo2583getAttribution0d7_KjU();

    /* JADX INFO: renamed from: getBackgroundOnly-0d7_KjU, reason: not valid java name */
    long mo2584getBackgroundOnly0d7_KjU();

    /* JADX INFO: renamed from: getBackgroundWithGlyph-0d7_KjU, reason: not valid java name */
    long mo2585getBackgroundWithGlyph0d7_KjU();

    /* JADX INFO: renamed from: getFill-0d7_KjU, reason: not valid java name */
    long mo2586getFill0d7_KjU();

    /* JADX INFO: renamed from: getGlyph-0d7_KjU, reason: not valid java name */
    long mo2587getGlyph0d7_KjU();
}
