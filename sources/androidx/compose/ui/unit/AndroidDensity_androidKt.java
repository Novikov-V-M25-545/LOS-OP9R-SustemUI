package androidx.compose.ui.unit;

import android.content.Context;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidDensity_androidKt {
    public static final DensityWithConverter Density(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        FontScaleConverter fontScaleConverterForScale = FontScaleConverterFactory.forScale(f);
        FontScaleConverter fontScaleConverter = fontScaleConverterForScale;
        if (fontScaleConverterForScale == null) {
            LinearFontScaleConverter linearFontScaleConverter = new LinearFontScaleConverter();
            linearFontScaleConverter.fontScale = f;
            VarHandle.storeStoreFence();
            fontScaleConverter = linearFontScaleConverter;
        }
        DensityWithConverter densityWithConverter = new DensityWithConverter();
        densityWithConverter.density = f2;
        densityWithConverter.fontScale = f;
        densityWithConverter.converter = fontScaleConverter;
        VarHandle.storeStoreFence();
        return densityWithConverter;
    }
}
