package com.android.systemui.plugins.keyguard.ui.clocks;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClockAxisStyle {
    private final Map settings;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final String KEY_AXIS_KEY = "key";
    private static final String KEY_AXIS_VALUE = "value";

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClockAxisStyle fromJson(JSONArray jSONArray) throws JSONException {
            ClockAxisStyle clockAxisStyle = new ClockAxisStyle(null, 1, 0 == true ? 1 : 0);
            int length = jSONArray.length() - 1;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    if (jSONObject != null) {
                        clockAxisStyle.put(jSONObject.getString(ClockAxisStyle.KEY_AXIS_KEY), (float) jSONObject.getDouble(ClockAxisStyle.KEY_AXIS_VALUE));
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            return clockAxisStyle;
        }

        public final JSONArray toJson(ClockAxisStyle clockAxisStyle) throws JSONException {
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry : clockAxisStyle.settings.entrySet()) {
                String str = (String) entry.getKey();
                float fFloatValue = ((Number) entry.getValue()).floatValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(ClockAxisStyle.KEY_AXIS_KEY, str);
                jSONObject.put(ClockAxisStyle.KEY_AXIS_VALUE, Float.valueOf(fFloatValue));
                jSONArray.put(jSONObject);
            }
            return jSONArray;
        }

        private Companion() {
        }
    }

    public ClockAxisStyle(Function1 function1) {
        this.settings = new LinkedHashMap();
        function1.invoke(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ClockAxisStyle clockAxisStyle) {
        return Unit.INSTANCE;
    }

    public final ClockAxisStyle copy(Function1 function1) {
        ClockAxisStyle clockAxisStyle = new ClockAxisStyle(this);
        function1.invoke(clockAxisStyle);
        return clockAxisStyle;
    }

    public final ClockAxisStyle copyWith(ClockAxisStyle clockAxisStyle) {
        ClockAxisStyle clockAxisStyle2 = new ClockAxisStyle(this);
        for (Map.Entry entry : clockAxisStyle.settings.entrySet()) {
            clockAxisStyle2.set((String) entry.getKey(), ((Number) entry.getValue()).floatValue());
        }
        return clockAxisStyle2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClockAxisStyle) {
            return Intrinsics.areEqual(this.settings, ((ClockAxisStyle) obj).settings);
        }
        return false;
    }

    public final Float get(String str) {
        return (Float) this.settings.get(str);
    }

    public final Iterable getItems() {
        return this.settings.entrySet();
    }

    public final boolean isEmpty() {
        return this.settings.isEmpty();
    }

    public final void put(String str, float f) {
        this.settings.put(str, Float.valueOf(f));
    }

    public final void set(String str, float f) {
        put(str, f);
    }

    public final String toFVar() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : this.settings.entrySet()) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("'" + entry.getKey() + "' " + ((int) ((Number) entry.getValue()).floatValue()));
        }
        return sb.toString();
    }

    public /* synthetic */ ClockAxisStyle(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ClockAxisStyle$$ExternalSyntheticLambda0() : function1);
    }

    public ClockAxisStyle(ClockAxisStyle clockAxisStyle) {
        this.settings = new LinkedHashMap(clockAxisStyle.settings);
    }

    public ClockAxisStyle(Map map) {
        this.settings = new LinkedHashMap(map);
    }

    public ClockAxisStyle(String str, float f) {
        this.settings = MapsKt.mutableMapOf(new Pair(str, Float.valueOf(f)));
    }

    public ClockAxisStyle(List list) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity < 16 ? 16 : iMapCapacity);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ClockFontAxis clockFontAxis = (ClockFontAxis) it.next();
            Pair pair = new Pair(clockFontAxis.getKey(), Float.valueOf(clockFontAxis.getCurrentValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.settings = new LinkedHashMap(linkedHashMap);
    }
}
