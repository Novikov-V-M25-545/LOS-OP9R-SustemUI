package com.android.systemui.monet;

import com.android.app.viewcapture.data.ViewNode;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CustomDynamicColors f$0;

    public /* synthetic */ CustomDynamicColors$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return CustomDynamicColors.widgetBackground();
            case 1:
                return this.f$0.onShadeInactiveVariant();
            case 2:
                return this.f$0.clockHour();
            case 3:
                return this.f$0.shadeDisabled();
            case 4:
                this.f$0.getClass();
                DynamicColor.Builder builder = new DynamicColor.Builder();
                builder.name = "overview_background";
                builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(27);
                builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(28);
                builder.isBackground = true;
                return builder.build();
            case 5:
                return this.f$0.clockMinute();
            case 6:
                CustomDynamicColors customDynamicColors = this.f$0;
                customDynamicColors.getClass();
                DynamicColor.Builder builder2 = new DynamicColor.Builder();
                builder2.name = "clock_second";
                builder2.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(20);
                builder2.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(21);
                builder2.isBackground = false;
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(23);
                customDynamicColors$$ExternalSyntheticLambda24.f$0 = customDynamicColors;
                VarHandle.storeStoreFence();
                builder2.background = customDynamicColors$$ExternalSyntheticLambda24;
                builder2.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(22);
                return builder2.build();
            case 7:
                CustomDynamicColors customDynamicColors2 = this.f$0;
                customDynamicColors2.getClass();
                DynamicColor.Builder builder3 = new DynamicColor.Builder();
                builder3.name = "weather_temp";
                builder3.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(29);
                builder3.tone = new CustomDynamicColors$$ExternalSyntheticLambda99(0);
                builder3.isBackground = false;
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(1);
                customDynamicColors$$ExternalSyntheticLambda242.f$0 = customDynamicColors2;
                VarHandle.storeStoreFence();
                builder3.background = customDynamicColors$$ExternalSyntheticLambda242;
                builder3.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(1);
                return builder3.build();
            case 8:
                return CustomDynamicColors.themeApp();
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                CustomDynamicColors customDynamicColors3 = this.f$0;
                customDynamicColors3.getClass();
                DynamicColor.Builder builder4 = new DynamicColor.Builder();
                builder4.name = "on_theme_app";
                builder4.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(11);
                builder4.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(12);
                builder4.isBackground = false;
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda243 = new CustomDynamicColors$$ExternalSyntheticLambda24(19);
                customDynamicColors$$ExternalSyntheticLambda243.f$0 = customDynamicColors3;
                VarHandle.storeStoreFence();
                builder4.background = customDynamicColors$$ExternalSyntheticLambda243;
                builder4.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(13);
                return builder4.build();
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return this.f$0.themeAppRing();
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                CustomDynamicColors customDynamicColors4 = this.f$0;
                customDynamicColors4.getClass();
                DynamicColor.Builder builder5 = new DynamicColor.Builder();
                builder5.name = "brand_b";
                builder5.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(0);
                builder5.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(1);
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda244 = new CustomDynamicColors$$ExternalSyntheticLambda24(14);
                customDynamicColors$$ExternalSyntheticLambda244.f$0 = customDynamicColors4;
                VarHandle.storeStoreFence();
                builder5.background = customDynamicColors$$ExternalSyntheticLambda244;
                builder5.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(2);
                return builder5.build();
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return this.f$0.themeNotif();
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                CustomDynamicColors customDynamicColors5 = this.f$0;
                customDynamicColors5.getClass();
                DynamicColor.Builder builder6 = new DynamicColor.Builder();
                builder6.name = "brand_a";
                builder6.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(3);
                builder6.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(4);
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda245 = new CustomDynamicColors$$ExternalSyntheticLambda24(15);
                customDynamicColors$$ExternalSyntheticLambda245.f$0 = customDynamicColors5;
                VarHandle.storeStoreFence();
                builder6.background = customDynamicColors$$ExternalSyntheticLambda245;
                builder6.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(5);
                return builder6.build();
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                CustomDynamicColors customDynamicColors6 = this.f$0;
                customDynamicColors6.getClass();
                DynamicColor.Builder builder7 = new DynamicColor.Builder();
                builder7.name = "brand_c";
                builder7.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(13);
                builder7.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(14);
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda246 = new CustomDynamicColors$$ExternalSyntheticLambda24(8);
                customDynamicColors$$ExternalSyntheticLambda246.f$0 = customDynamicColors6;
                VarHandle.storeStoreFence();
                builder7.background = customDynamicColors$$ExternalSyntheticLambda246;
                builder7.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(15);
                return builder7.build();
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                CustomDynamicColors customDynamicColors7 = this.f$0;
                customDynamicColors7.getClass();
                DynamicColor.Builder builder8 = new DynamicColor.Builder();
                builder8.name = "brand_d";
                builder8.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(19);
                builder8.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(20);
                CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda247 = new CustomDynamicColors$$ExternalSyntheticLambda24(10);
                customDynamicColors$$ExternalSyntheticLambda247.f$0 = customDynamicColors7;
                VarHandle.storeStoreFence();
                builder8.background = customDynamicColors$$ExternalSyntheticLambda247;
                builder8.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(21);
                return builder8.build();
            case 16:
                return CustomDynamicColors.underSurface();
            case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                return this.f$0.shadeActive();
            case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                return this.f$0.onShadeActive();
            case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                return this.f$0.onShadeActiveVariant();
            case 20:
                return this.f$0.shadeInactive();
            default:
                return this.f$0.onShadeInactive();
        }
    }
}
