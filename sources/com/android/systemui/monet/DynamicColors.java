package com.android.systemui.monet;

import android.util.Pair;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DynamicColors {
    public static List generateSysUINames(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DynamicColor dynamicColor = (DynamicColor) ((Supplier) it.next()).get();
            String str = dynamicColor.name;
            if (str.contains("_palette_key_color")) {
                str = "palette_key_color_" + str.replace("_palette_key_color", "");
            }
            arrayList.add(new Pair(str, dynamicColor));
        }
        arrayList.sort(Comparator.comparing(new DynamicColors$$ExternalSyntheticLambda0(5)));
        return arrayList;
    }
}
