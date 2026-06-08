package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Maybe;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.MapBuilderEntries;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MapPatchKt {
    public static final Map mapPatchFromFullDiff(Map map, Map map2) {
        Object objM2299boximpl;
        Set setMinus = SetsKt.minus(map.keySet(), (Iterable) map2.keySet());
        MapBuilder mapBuilder = new MapBuilder();
        Iterator it = map2.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            objM2299boximpl = Maybe.Absent.INSTANCE;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!map.containsKey(key) || !Intrinsics.areEqual(value, map.get(key))) {
                objM2299boximpl = Maybe.Present.m2299boximpl(value);
            }
            if (objM2299boximpl instanceof Maybe.Present) {
                mapBuilder.put(entry.getKey(), ((Maybe.Present) objM2299boximpl).value);
            }
        }
        MapBuilder mapBuilderBuild = mapBuilder.build();
        HashMap map3 = new HashMap();
        Iterator it2 = setMinus.iterator();
        while (it2.hasNext()) {
            map3.put(it2.next(), objM2299boximpl);
        }
        for (Map.Entry entry2 : (MapBuilderEntries) mapBuilderBuild.entrySet()) {
            map3.put(entry2.getKey(), Maybe.Present.m2299boximpl(entry2.getValue()));
        }
        return map3;
    }
}
