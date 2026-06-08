package com.android.systemui.monet;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import com.google.ux.material.libmonet.dynamiccolor.ToneDeltaPair;
import com.google.ux.material.libmonet.dynamiccolor.TonePolarity;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda24 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomDynamicColors f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return CustomDynamicColors.widgetBackground();
            case 1:
                return CustomDynamicColors.widgetBackground();
            case 2:
                return this.f$0.shadeActive();
            case 3:
                CustomDynamicColors customDynamicColors = this.f$0;
                return new ToneDeltaPair(customDynamicColors.onShadeActive(), customDynamicColors.onShadeActiveVariant(), 20.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 4:
                CustomDynamicColors customDynamicColors2 = this.f$0;
                return new ToneDeltaPair(customDynamicColors2.clockHour(), customDynamicColors2.clockMinute(), 10.0d, TonePolarity.DARKER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 5:
                return this.f$0.themeAppRing();
            case 6:
                CustomDynamicColors customDynamicColors3 = this.f$0;
                return new ToneDeltaPair(customDynamicColors3.themeNotif(), customDynamicColors3.themeAppRing(), 5.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case 7:
                this.f$0.mMdc.getClass();
                return MaterialDynamicColors.colorSpec.surfaceContainerHigh();
            case 8:
                this.f$0.mMdc.getClass();
                return MaterialDynamicColors.colorSpec.surfaceContainerLow();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return CustomDynamicColors.widgetBackground();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                this.f$0.mMdc.getClass();
                return MaterialDynamicColors.colorSpec.surfaceContainerLow();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return CustomDynamicColors.underSurface();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                CustomDynamicColors customDynamicColors4 = this.f$0;
                return new ToneDeltaPair(customDynamicColors4.shadeActive(), customDynamicColors4.shadeInactive(), 30.0d, TonePolarity.LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return this.f$0.shadeActive();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                this.f$0.mMdc.getClass();
                return MaterialDynamicColors.colorSpec.surfaceContainerLow();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                this.f$0.mMdc.getClass();
                return MaterialDynamicColors.colorSpec.surfaceContainerLow();
            case 16:
                return this.f$0.shadeInactive();
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                CustomDynamicColors customDynamicColors5 = this.f$0;
                return new ToneDeltaPair(customDynamicColors5.onShadeInactive(), customDynamicColors5.onShadeInactiveVariant(), 10.0d, TonePolarity.RELATIVE_LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return CustomDynamicColors.underSurface();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return CustomDynamicColors.themeApp();
            case 20:
                return this.f$0.shadeInactive();
            case 21:
                return CustomDynamicColors.underSurface();
            case 22:
                CustomDynamicColors customDynamicColors6 = this.f$0;
                return new ToneDeltaPair(customDynamicColors6.shadeInactive(), customDynamicColors6.shadeDisabled(), 15.0d, TonePolarity.LIGHTER, ToneDeltaPair.DeltaConstraint.FARTHER);
            default:
                return CustomDynamicColors.widgetBackground();
        }
    }
}
