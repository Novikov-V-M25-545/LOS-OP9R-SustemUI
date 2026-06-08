package com.google.ux.material.libmonet.dynamiccolor;

import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class DynamicScheme {
    public final double contrastLevel;
    public final TonalPalette errorPalette;
    public final boolean isDark;
    public final TonalPalette neutralPalette;
    public final TonalPalette neutralVariantPalette;

    /* JADX INFO: renamed from: platform, reason: collision with root package name */
    public final Platform f69platform;
    public final TonalPalette primaryPalette;
    public final TonalPalette secondaryPalette;
    public final Hct sourceColorHct;
    public final ColorSpec$SpecVersion specVersion;
    public final TonalPalette tertiaryPalette;
    public final Variant variant;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Platform {
        public static final /* synthetic */ Platform[] $VALUES;
        public static final Platform PHONE;
        public static final Platform WATCH;

        static {
            Platform platform2 = new Platform("PHONE", 0);
            PHONE = platform2;
            Platform platform3 = new Platform("WATCH", 1);
            WATCH = platform3;
            $VALUES = new Platform[]{platform2, platform3};
        }

        public static Platform valueOf(String str) {
            return (Platform) Enum.valueOf(Platform.class, str);
        }

        public static Platform[] values() {
            return (Platform[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicScheme(Hct hct, boolean z, double d, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5) {
        Optional optionalEmpty = Optional.empty();
        this(hct, Variant.MONOCHROME, z, d, Platform.PHONE, ColorSpec$SpecVersion.SPEC_2021, tonalPalette, tonalPalette2, tonalPalette3, tonalPalette4, tonalPalette5, optionalEmpty);
    }

    public static DynamicScheme from(DynamicScheme dynamicScheme) {
        return new DynamicScheme(dynamicScheme.sourceColorHct, dynamicScheme.variant, false, 0.0d, dynamicScheme.f69platform, dynamicScheme.specVersion, dynamicScheme.primaryPalette, dynamicScheme.secondaryPalette, dynamicScheme.tertiaryPalette, dynamicScheme.neutralPalette, dynamicScheme.neutralVariantPalette, Optional.of(dynamicScheme.errorPalette));
    }

    public static double getPiecewiseValue(Hct hct, double[] dArr, double[] dArr2) {
        int iMin = Math.min(dArr.length - 1, dArr2.length);
        double d = hct.hue;
        for (int i = 0; i < iMin; i++) {
            if (d >= dArr[i] && d < dArr[i + 1]) {
                return MathUtils.sanitizeDegreesDouble(dArr2[i]);
            }
        }
        return d;
    }

    public static double getRotatedHue(Hct hct, double[] dArr, double[] dArr2) {
        double piecewiseValue = getPiecewiseValue(hct, dArr, dArr2);
        if (Math.min(dArr.length - 1, dArr2.length) <= 0) {
            piecewiseValue = 0.0d;
        }
        return MathUtils.sanitizeDegreesDouble(hct.hue + piecewiseValue);
    }

    public final String toString() {
        String strName = this.variant.name();
        String str = this.isDark ? "dark" : "light";
        String lowerCase = this.f69platform.name().toLowerCase(Locale.ENGLISH);
        String str2 = new DecimalFormat("0.0").format(this.contrastLevel);
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("Scheme: variant=", strName, ", mode=", str, ", platform=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, lowerCase, ", contrastLevel=", str2, ", seed=");
        sbM.append(this.sourceColorHct);
        sbM.append(", specVersion=");
        sbM.append(this.specVersion);
        return sbM.toString();
    }

    public DynamicScheme(Hct hct, Variant variant, boolean z, double d, Platform platform2, ColorSpec$SpecVersion colorSpec$SpecVersion, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5, Optional optional) {
        hct.getClass();
        this.sourceColorHct = hct;
        this.variant = variant;
        this.isDark = z;
        this.contrastLevel = d;
        this.f69platform = platform2;
        this.specVersion = colorSpec$SpecVersion;
        this.primaryPalette = tonalPalette;
        this.secondaryPalette = tonalPalette2;
        this.tertiaryPalette = tonalPalette3;
        this.neutralPalette = tonalPalette4;
        this.neutralVariantPalette = tonalPalette5;
        this.errorPalette = (TonalPalette) optional.orElse(TonalPalette.fromHueAndChroma(25.0d, 84.0d));
    }
}
