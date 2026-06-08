package com.google.ux.material.libmonet.dynamiccolor;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda3 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    public /* synthetic */ MaterialDynamicColors$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return MaterialDynamicColors.colorSpec.surfaceContainerLow();
            case 1:
                return MaterialDynamicColors.colorSpec.onSecondaryFixed();
            case 2:
                return MaterialDynamicColors.colorSpec.onSecondaryFixedVariant();
            case 3:
                return MaterialDynamicColors.colorSpec.tertiary();
            case 4:
                return MaterialDynamicColors.colorSpec.tertiaryDim();
            case 5:
                return MaterialDynamicColors.colorSpec.onTertiary();
            case 6:
                return MaterialDynamicColors.colorSpec.tertiaryContainer();
            case 7:
                return MaterialDynamicColors.colorSpec.onTertiaryContainer();
            case 8:
                this.f$0.getClass();
                DynamicColor.Builder builder = new DynamicColor.Builder();
                builder.name = "neutral_variant_palette_key_color";
                builder.palette = new ColorSpec2021$$ExternalSyntheticLambda14(5);
                builder.tone = new ColorSpec2021$$ExternalSyntheticLambda14(6);
                return builder.build();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return MaterialDynamicColors.colorSpec.tertiaryFixed();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return MaterialDynamicColors.colorSpec.tertiaryFixedDim();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return MaterialDynamicColors.colorSpec.onTertiaryFixed();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return MaterialDynamicColors.colorSpec.onTertiaryFixedVariant();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return MaterialDynamicColors.colorSpec.error();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return MaterialDynamicColors.colorSpec.surfaceContainer();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return MaterialDynamicColors.colorSpec.errorDim();
            case 16:
                return MaterialDynamicColors.colorSpec.onError();
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return MaterialDynamicColors.colorSpec.errorContainer();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return MaterialDynamicColors.colorSpec.onErrorContainer();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return MaterialDynamicColors.colorSpec.controlActivated();
            case 20:
                this.f$0.getClass();
                DynamicColor.Builder builder2 = new DynamicColor.Builder();
                builder2.name = "error_palette_key_color";
                builder2.palette = new ColorSpec2021$$ExternalSyntheticLambda1(2);
                builder2.tone = new ColorSpec2021$$ExternalSyntheticLambda1(3);
                return builder2.build();
            case 21:
                return MaterialDynamicColors.colorSpec.controlNormal();
            case 22:
                this.f$0.getClass();
                DynamicColor.Builder builder3 = new DynamicColor.Builder();
                builder3.name = "control_highlight";
                builder3.palette = new ColorSpec2021$$ExternalSyntheticLambda6(8);
                builder3.tone = new ColorSpec2021$$ExternalSyntheticLambda6(9);
                builder3.opacity = new ColorSpec2021$$ExternalSyntheticLambda6(10);
                return builder3.build();
            case 23:
                return MaterialDynamicColors.colorSpec.textPrimaryInverse();
            case 24:
                this.f$0.getClass();
                DynamicColor.Builder builder4 = new DynamicColor.Builder();
                builder4.name = "text_secondary_and_tertiary_inverse";
                builder4.palette = new ColorSpec2021$$ExternalSyntheticLambda6(15);
                builder4.tone = new ColorSpec2021$$ExternalSyntheticLambda6(16);
                return builder4.build();
            case 25:
                return MaterialDynamicColors.colorSpec.surfaceContainerHigh();
            case 26:
                this.f$0.getClass();
                DynamicColor.Builder builder5 = new DynamicColor.Builder();
                builder5.name = "text_primary_inverse_disable_only";
                builder5.palette = new ColorSpec2021$$ExternalSyntheticLambda6(17);
                builder5.tone = new ColorSpec2021$$ExternalSyntheticLambda6(18);
                return builder5.build();
            case 27:
                this.f$0.getClass();
                DynamicColor.Builder builder6 = new DynamicColor.Builder();
                builder6.name = "text_secondary_and_tertiary_inverse_disabled";
                builder6.palette = new ColorSpec2021$$ExternalSyntheticLambda0(21);
                builder6.tone = new ColorSpec2021$$ExternalSyntheticLambda0(22);
                return builder6.build();
            case 28:
                this.f$0.getClass();
                DynamicColor.Builder builder7 = new DynamicColor.Builder();
                builder7.name = "text_hint_inverse";
                builder7.palette = new ColorSpec2021$$ExternalSyntheticLambda14(9);
                builder7.tone = new ColorSpec2021$$ExternalSyntheticLambda14(10);
                return builder7.build();
            default:
                return MaterialDynamicColors.colorSpec.background();
        }
    }
}
