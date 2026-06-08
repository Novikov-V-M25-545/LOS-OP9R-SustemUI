package com.android.systemui.monet;

import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TonalPalette {
    public static final List SHADE_KEYS = Arrays.asList(0, 10, 50, 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000);
    public final List allShades;
    public final com.google.ux.material.libmonet.palettes.TonalPalette mMaterialTonalPalette;

    public TonalPalette(com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette) {
        this.mMaterialTonalPalette = tonalPalette;
        List list = SHADE_KEYS;
        Stream stream = list.stream();
        TonalPalette$$ExternalSyntheticLambda0 tonalPalette$$ExternalSyntheticLambda0 = new TonalPalette$$ExternalSyntheticLambda0(0);
        tonalPalette$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.allShades = (List) stream.map(tonalPalette$$ExternalSyntheticLambda0).collect(Collectors.toList());
        Stream stream2 = list.stream();
        TonalPalette$$ExternalSyntheticLambda1 tonalPalette$$ExternalSyntheticLambda1 = new TonalPalette$$ExternalSyntheticLambda1();
        TonalPalette$$ExternalSyntheticLambda0 tonalPalette$$ExternalSyntheticLambda02 = new TonalPalette$$ExternalSyntheticLambda0(1);
        tonalPalette$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
    }

    public final int getS800() {
        return ((Integer) this.allShades.get(10)).intValue();
    }
}
