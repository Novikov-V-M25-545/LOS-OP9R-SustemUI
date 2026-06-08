package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticLambda59;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    public /* synthetic */ MaterialDynamicColors$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.getClass();
                DynamicColor.Builder builder = new DynamicColor.Builder();
                builder.name = "primary_palette_key_color";
                builder.palette = new ColorSpec2021$$ExternalSyntheticLambda0(16);
                builder.tone = new ColorSpec2021$$ExternalSyntheticLambda0(18);
                return builder.build();
            case 1:
                return MaterialDynamicColors.colorSpec.outline();
            case 2:
                this.f$0.getClass();
                DynamicColor.Builder builder2 = new DynamicColor.Builder();
                builder2.name = "secondary_palette_key_color";
                builder2.palette = new ColorSpec2021$$ExternalSyntheticLambda0(19);
                builder2.tone = new ColorSpec2021$$ExternalSyntheticLambda0(20);
                return builder2.build();
            case 3:
                return MaterialDynamicColors.colorSpec.outlineVariant();
            case 4:
                return MaterialDynamicColors.colorSpec.inverseSurface();
            case 5:
                return MaterialDynamicColors.colorSpec.inverseOnSurface();
            case 6:
                this.f$0.getClass();
                DynamicColor.Builder builder3 = new DynamicColor.Builder();
                builder3.name = "shadow";
                builder3.palette = new ColorSpec2021$$ExternalSyntheticLambda3(20);
                builder3.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(24);
                return builder3.build();
            case 7:
                this.f$0.getClass();
                DynamicColor.Builder builder4 = new DynamicColor.Builder();
                builder4.name = "scrim";
                builder4.palette = new ColorSpec2021$$ExternalSyntheticLambda6(7);
                builder4.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(24);
                return builder4.build();
            case 8:
                return MaterialDynamicColors.colorSpec.surfaceTint();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return MaterialDynamicColors.colorSpec.primary();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return MaterialDynamicColors.colorSpec.primaryDim();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return MaterialDynamicColors.colorSpec.surfaceBright();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return MaterialDynamicColors.colorSpec.onPrimary();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return MaterialDynamicColors.colorSpec.primaryContainer();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                this.f$0.getClass();
                DynamicColor.Builder builder5 = new DynamicColor.Builder();
                builder5.name = "tertiary_palette_key_color";
                builder5.palette = new ColorSpec2021$$ExternalSyntheticLambda3(23);
                builder5.tone = new ColorSpec2021$$ExternalSyntheticLambda3(24);
                return builder5.build();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return MaterialDynamicColors.colorSpec.onPrimaryContainer();
            case 16:
                return MaterialDynamicColors.colorSpec.primaryFixed();
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return MaterialDynamicColors.colorSpec.primaryFixedDim();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return MaterialDynamicColors.colorSpec.onPrimaryFixed();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return MaterialDynamicColors.colorSpec.onPrimaryFixedVariant();
            case 20:
                return MaterialDynamicColors.colorSpec.inversePrimary();
            case 21:
                return MaterialDynamicColors.colorSpec.secondary();
            case 22:
                return MaterialDynamicColors.colorSpec.surfaceContainerLowest();
            case 23:
                return MaterialDynamicColors.colorSpec.secondaryDim();
            case 24:
                return MaterialDynamicColors.colorSpec.onSecondary();
            case 25:
                return MaterialDynamicColors.colorSpec.secondaryContainer();
            case 26:
                this.f$0.getClass();
                DynamicColor.Builder builder6 = new DynamicColor.Builder();
                builder6.name = "neutral_palette_key_color";
                builder6.palette = new ColorSpec2021$$ExternalSyntheticLambda1(19);
                builder6.tone = new ColorSpec2021$$ExternalSyntheticLambda1(20);
                return builder6.build();
            case 27:
                return MaterialDynamicColors.colorSpec.onSecondaryContainer();
            case 28:
                return MaterialDynamicColors.colorSpec.secondaryFixed();
            default:
                return MaterialDynamicColors.colorSpec.secondaryFixedDim();
        }
    }
}
