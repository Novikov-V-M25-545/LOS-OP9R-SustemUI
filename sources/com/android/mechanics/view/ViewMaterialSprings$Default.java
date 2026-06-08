package com.android.mechanics.view;

import com.android.mechanics.spec.builder.MaterialSprings;
import com.android.mechanics.spring.SpringParametersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewMaterialSprings$Default {
    public static final MaterialSprings Spatial = new MaterialSprings(SpringParametersKt.SpringParameters(700.0f, 0.9f), SpringParametersKt.SpringParameters(1400.0f, 0.9f), SpringParametersKt.SpringParameters(300.0f, 0.9f), 1.0f);
    public static final MaterialSprings Effects = new MaterialSprings(SpringParametersKt.SpringParameters(1600.0f, 1.0f), SpringParametersKt.SpringParameters(3800.0f, 1.0f), SpringParametersKt.SpringParameters(800.0f, 1.0f), 0.01f);
}
