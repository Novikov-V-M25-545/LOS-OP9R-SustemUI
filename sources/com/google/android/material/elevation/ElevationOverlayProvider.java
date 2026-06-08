package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import androidx.core.graphics.ColorUtils;
import com.android.wm.shell.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ElevationOverlayProvider {
    public static final int OVERLAY_ACCENT_COLOR_ALPHA = (int) Math.round(5.1000000000000005d);
    public final int colorSurface;
    public final float displayDensity;
    public final int elevationOverlayAccentColor;
    public final int elevationOverlayColor;
    public final boolean elevationOverlayEnabled;

    public ElevationOverlayProvider(Context context) {
        boolean zResolveBoolean = MaterialAttributes.resolveBoolean(R.attr.elevationOverlayEnabled, context, false);
        TypedValue typedValueResolve = MaterialAttributes.resolve(R.attr.elevationOverlayColor, context);
        Integer numValueOf = typedValueResolve != null ? Integer.valueOf(MaterialColors.resolveColor(context, typedValueResolve)) : null;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        TypedValue typedValueResolve2 = MaterialAttributes.resolve(R.attr.elevationOverlayAccentColor, context);
        Integer numValueOf2 = typedValueResolve2 != null ? Integer.valueOf(MaterialColors.resolveColor(context, typedValueResolve2)) : null;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        TypedValue typedValueResolve3 = MaterialAttributes.resolve(R.attr.colorSurface, context);
        Integer numValueOf3 = typedValueResolve3 != null ? Integer.valueOf(MaterialColors.resolveColor(context, typedValueResolve3)) : null;
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
        float f = context.getResources().getDisplayMetrics().density;
        this.elevationOverlayEnabled = zResolveBoolean;
        this.elevationOverlayColor = iIntValue;
        this.elevationOverlayAccentColor = iIntValue2;
        this.colorSurface = iIntValue3;
        this.displayDensity = f;
    }

    public final int compositeOverlayIfNeeded(float f, int i) {
        int i2;
        if (!this.elevationOverlayEnabled || ColorUtils.setAlphaComponent(i, 255) != this.colorSurface) {
            return i;
        }
        float fMin = (this.displayDensity <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iLayer = MaterialColors.layer(ColorUtils.setAlphaComponent(i, 255), fMin, this.elevationOverlayColor);
        if (fMin > 0.0f && (i2 = this.elevationOverlayAccentColor) != 0) {
            iLayer = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, OVERLAY_ACCENT_COLOR_ALPHA), iLayer);
        }
        return ColorUtils.setAlphaComponent(iLayer, iAlpha);
    }
}
