package com.google.ux.material.libmonet.palettes;

import com.android.systemui.plugins.DarkIconDispatcher;
import com.google.ux.material.libmonet.hct.Hct;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TonalPalette {
    public final Map cache = new HashMap();
    public final double chroma;
    public final double hue;
    public final Hct keyColor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class KeyColor {
        public Map chromaCache;
        public double hue;
        public double requestedChroma;

        public final double maxChroma(int i) {
            if (this.chromaCache.get(Integer.valueOf(i)) == null) {
                this.chromaCache.put(Integer.valueOf(i), Double.valueOf(Hct.from(this.hue, 200.0d, i).chroma));
            }
            return ((Double) this.chromaCache.get(Integer.valueOf(i))).doubleValue();
        }
    }

    public TonalPalette(double d, double d2, Hct hct) {
        this.hue = d;
        this.chroma = d2;
        this.keyColor = hct;
    }

    public static TonalPalette fromHueAndChroma(double d, double d2) {
        Hct hctFrom;
        KeyColor keyColor = new KeyColor();
        keyColor.chromaCache = new HashMap();
        keyColor.hue = d;
        keyColor.requestedChroma = d2;
        VarHandle.storeStoreFence();
        int i = 100;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                hctFrom = Hct.from(keyColor.hue, keyColor.requestedChroma, i2);
                break;
            }
            int i3 = (i2 + i) / 2;
            int i4 = i3 + 1;
            boolean z = keyColor.maxChroma(i3) < keyColor.maxChroma(i4);
            if (keyColor.maxChroma(i3) >= keyColor.requestedChroma - 0.01d) {
                if (Math.abs(i2 - 50) < Math.abs(i - 50)) {
                    i = i3;
                } else {
                    if (i2 == i3) {
                        hctFrom = Hct.from(keyColor.hue, keyColor.requestedChroma, i2);
                        break;
                    }
                    i2 = i3;
                }
            } else if (z) {
                i2 = i4;
            } else {
                i = i3;
            }
        }
        return new TonalPalette(d, d2, hctFrom);
    }

    public final int tone(int i) {
        Integer numValueOf = (Integer) this.cache.get(Integer.valueOf(i));
        if (numValueOf == null) {
            if (i == 99 && Hct.isYellow(this.hue)) {
                int neVar = tone(98);
                int neVar2 = tone(100);
                numValueOf = Integer.valueOf((Math.round(((neVar & 255) + (neVar2 & 255)) / 2.0f) & 255) | ((Math.round((((neVar >>> 16) & 255) + ((neVar2 >>> 16) & 255)) / 2.0f) & 255) << 16) | DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT | ((Math.round((((neVar >>> 8) & 255) + ((neVar2 >>> 8) & 255)) / 2.0f) & 255) << 8));
            } else {
                numValueOf = Integer.valueOf(Hct.from(this.hue, this.chroma, i).argb);
            }
            this.cache.put(Integer.valueOf(i), numValueOf);
        }
        return numValueOf.intValue();
    }
}
