package com.google.ux.material.libmonet.dynamiccolor;

import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ColorSpec2025$$ExternalSyntheticOutline0 {
    public static DynamicColor m(DynamicColor dynamicColor, DynamicColor dynamicColor2) {
        DynamicColor.Builder builder = dynamicColor.toBuilder();
        String str = builder.name;
        String str2 = dynamicColor2.name;
        boolean z = dynamicColor2.isBackground;
        boolean zEquals = str.equals(str2);
        ColorSpec$SpecVersion colorSpec$SpecVersion = ColorSpec$SpecVersion.SPEC_2025;
        if (!zEquals) {
            StringBuilder sb = new StringBuilder("Attempting to extend color ");
            TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, builder.name, " with color ", str2, " of different name for spec version ");
            sb.append(colorSpec$SpecVersion);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        boolean z2 = builder.isBackground;
        if (z2 != z) {
            StringBuilder sb2 = new StringBuilder("Attempting to extend color ");
            sb2.append(builder.name);
            sb2.append(" as a ");
            TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb2, builder.isBackground ? "background" : "foreground", " with color ", str2, " as a ");
            sb2.append(z ? "background" : "foreground");
            sb2.append(" for spec version ");
            sb2.append(colorSpec$SpecVersion);
            sb2.append(".");
            throw new IllegalArgumentException(sb2.toString());
        }
        DynamicColor.Builder builder2 = new DynamicColor.Builder();
        builder2.name = builder.name;
        builder2.isBackground = z2;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda0 = new DynamicColor$Builder$$ExternalSyntheticLambda0(0);
        dynamicColor$Builder$$ExternalSyntheticLambda0.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda0.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.palette = dynamicColor$Builder$$ExternalSyntheticLambda0;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda02 = new DynamicColor$Builder$$ExternalSyntheticLambda0(1);
        dynamicColor$Builder$$ExternalSyntheticLambda02.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda02.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.tone = dynamicColor$Builder$$ExternalSyntheticLambda02;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda03 = new DynamicColor$Builder$$ExternalSyntheticLambda0(2);
        dynamicColor$Builder$$ExternalSyntheticLambda03.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda03.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.chromaMultiplier = dynamicColor$Builder$$ExternalSyntheticLambda03;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda04 = new DynamicColor$Builder$$ExternalSyntheticLambda0(3);
        dynamicColor$Builder$$ExternalSyntheticLambda04.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda04.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.background = dynamicColor$Builder$$ExternalSyntheticLambda04;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda05 = new DynamicColor$Builder$$ExternalSyntheticLambda0(4);
        dynamicColor$Builder$$ExternalSyntheticLambda05.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda05.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.secondBackground = dynamicColor$Builder$$ExternalSyntheticLambda05;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda06 = new DynamicColor$Builder$$ExternalSyntheticLambda0(5);
        dynamicColor$Builder$$ExternalSyntheticLambda06.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda06.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.contrastCurve = dynamicColor$Builder$$ExternalSyntheticLambda06;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda07 = new DynamicColor$Builder$$ExternalSyntheticLambda0(6);
        dynamicColor$Builder$$ExternalSyntheticLambda07.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda07.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.toneDeltaPair = dynamicColor$Builder$$ExternalSyntheticLambda07;
        DynamicColor$Builder$$ExternalSyntheticLambda0 dynamicColor$Builder$$ExternalSyntheticLambda08 = new DynamicColor$Builder$$ExternalSyntheticLambda0(7);
        dynamicColor$Builder$$ExternalSyntheticLambda08.f$0 = builder;
        dynamicColor$Builder$$ExternalSyntheticLambda08.f$2 = dynamicColor2;
        VarHandle.storeStoreFence();
        builder2.opacity = dynamicColor$Builder$$ExternalSyntheticLambda08;
        return builder2.build();
    }
}
