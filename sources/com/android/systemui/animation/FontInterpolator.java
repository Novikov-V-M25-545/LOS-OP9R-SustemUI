package com.android.systemui.animation;

import android.graphics.fonts.Font;
import android.graphics.fonts.FontVariationAxis;
import android.util.Log;
import android.util.MathUtils;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontInterpolator {
    public static final boolean DEBUG = Log.isLoggable("FontInterpolator", 3);
    public static final FontVariationAxis[] EMPTY_AXES = new FontVariationAxis[0];
    public FontCacheImpl fontCache;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static boolean canInterpolate(Font font, Font font2) {
            return font.getTtcIndex() == font2.getTtcIndex() && font.getSourceIdentifier() == font2.getSourceIdentifier();
        }
    }

    public final Font lerp(Font font, Font font2, float f, float f2) throws IOException {
        FontCacheImpl fontCacheImpl;
        int i;
        float fLerp;
        Font font3 = font;
        FontCacheImpl fontCacheImpl2 = this.fontCache;
        if (f <= 0.0f) {
            return font3;
        }
        if (f >= 1.0f) {
            return font2;
        }
        FontVariationAxis[] axes = font3.getAxes();
        if (axes == null) {
            axes = EMPTY_AXES;
        }
        FontVariationAxis[] axes2 = font2.getAxes();
        if (axes2 == null) {
            axes2 = EMPTY_AXES;
        }
        if (axes.length == 0 && axes2.length == 0) {
            return font3;
        }
        fontCacheImpl2.getClass();
        int iRoundToInt = MathKt.roundToInt(30 * f2);
        InterpKey interpKey = new InterpKey();
        interpKey.start = font3;
        interpKey.end = font2;
        interpKey.frame = iRoundToInt;
        VarHandle.storeStoreFence();
        Font font4 = (Font) fontCacheImpl2.interpCache.get(interpKey);
        boolean z = DEBUG;
        if (font4 != null) {
            if (z) {
                StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("[", f, ", ", f2, "] Interp. cache hit for ");
                sbM.append(interpKey);
                Log.d("FontInterpolator", sbM.toString());
            }
            return font4;
        }
        final int i2 = 1;
        final int i3 = 0;
        if (axes.length > 1) {
            Comparator comparator = new Comparator() { // from class: com.android.systemui.animation.FontInterpolator$lerp$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    switch (i3) {
                    }
                    return ComparisonsKt___ComparisonsJvmKt.compareValues(((FontVariationAxis) obj).getTag(), ((FontVariationAxis) obj2).getTag());
                }
            };
            if (axes.length > 1) {
                Arrays.sort(axes, comparator);
            }
        }
        if (axes2.length > 1) {
            Comparator comparator2 = new Comparator() { // from class: com.android.systemui.animation.FontInterpolator$lerp$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    switch (i2) {
                    }
                    return ComparisonsKt___ComparisonsJvmKt.compareValues(((FontVariationAxis) obj).getTag(), ((FontVariationAxis) obj2).getTag());
                }
            };
            if (axes2.length > 1) {
                Arrays.sort(axes2, comparator2);
            }
        }
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= axes.length && i4 >= axes2.length) {
                int sourceIdentifier = font3.getSourceIdentifier();
                int ttcIndex = font3.getTtcIndex();
                List listSortedWith = CollectionsKt.sortedWith(arrayList, new VarFontKey$special$$inlined$sortedBy$1());
                VarFontKey varFontKey = new VarFontKey();
                varFontKey.sourceId = sourceIdentifier;
                varFontKey.index = ttcIndex;
                varFontKey.sortedAxes = listSortedWith;
                VarHandle.storeStoreFence();
                Font font5 = (Font) fontCacheImpl2.verFontCache.get(varFontKey);
                if (font5 != null) {
                    fontCacheImpl2.interpCache.put(interpKey, font5);
                    if (z) {
                        StringBuilder sbM2 = CubicBezierEasing$$ExternalSyntheticOutline0.m("[", f, ", ", f2, "] Axis cache hit for ");
                        sbM2.append(varFontKey);
                        Log.d("FontInterpolator", sbM2.toString());
                    }
                    return font5;
                }
                Font fontBuild = new Font.Builder(font3).setFontVariationSettings((FontVariationAxis[]) arrayList.toArray(new FontVariationAxis[i3])).build();
                fontCacheImpl2.interpCache.put(interpKey, fontBuild);
                fontCacheImpl2.verFontCache.put(varFontKey, fontBuild);
                Log.e("FontInterpolator", "[" + f + ", " + f2 + "] Cache MISS for " + interpKey + " / " + varFontKey);
                return fontBuild;
            }
            String tag = i5 < axes.length ? axes[i5].getTag() : null;
            String tag2 = i4 < axes2.length ? axes2[i4].getTag() : null;
            int iCompareTo = tag == null ? 1 : tag2 == null ? -1 : tag.compareTo(tag2);
            if (iCompareTo != 0 && iCompareTo >= 0) {
                tag2.getClass();
                tag = tag2;
            } else {
                tag.getClass();
            }
            AxisDefinition axisDefinition = (AxisDefinition) GSFAxes.AXIS_MAP.get(tag.toLowerCase(Locale.ROOT));
            if (iCompareTo != 0 && axisDefinition == null) {
                throw new IllegalArgumentException("Unable to interpolate due to unknown default axes value: ".concat(tag).toString());
            }
            if (iCompareTo == 0) {
                int i6 = i4 + 1;
                fLerp = MathUtils.lerp(axes[i5].getStyleValue(), axes2[i4].getStyleValue(), f);
                i5++;
                i = i6;
                fontCacheImpl = fontCacheImpl2;
            } else if (iCompareTo < 0) {
                int i7 = i5 + 1;
                float styleValue = axes[i5].getStyleValue();
                axisDefinition.getClass();
                fontCacheImpl = fontCacheImpl2;
                float fLerp2 = MathUtils.lerp(styleValue, axisDefinition.defaultValue, f);
                i5 = i7;
                i = i4;
                fLerp = fLerp2;
            } else {
                fontCacheImpl = fontCacheImpl2;
                axisDefinition.getClass();
                i = i4 + 1;
                fLerp = MathUtils.lerp(axisDefinition.defaultValue, axes2[i4].getStyleValue(), f);
            }
            arrayList.add(new FontVariationAxis(tag, MathKt.roundToInt(fLerp / r0) * (axisDefinition != null ? axisDefinition.animationStep : 1.0f)));
            font3 = font;
            i4 = i;
            fontCacheImpl2 = fontCacheImpl;
            i3 = 0;
        }
    }
}
