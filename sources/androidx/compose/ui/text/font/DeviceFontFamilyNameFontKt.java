package androidx.compose.ui.text.font;

import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceFontFamilyNameFontKt {
    /* JADX INFO: renamed from: Font-vxs03AY$default, reason: not valid java name */
    public static DeviceFontFamilyNameFont m688Fontvxs03AY$default(String str, FontWeight fontWeight, int i) {
        if ((i & 2) != 0) {
            fontWeight = FontWeight.Normal;
        }
        FontVariation$Settings fontVariation$Settings = new FontVariation$Settings();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(OpaqueKey$$ExternalSyntheticOutline0.m(ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("'", str2, "' must be unique. Actual [ ["), CollectionsKt.joinToString$default(list, null, null, null, null, 63), ']').toString());
            }
            CollectionsKt__MutableCollectionsKt.addAll(list, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        fontVariation$Settings.settings = arrayList2;
        if (arrayList2.size() > 0) {
            arrayList2.get(0).getClass();
            throw new ClassCastException();
        }
        VarHandle.storeStoreFence();
        DeviceFontFamilyNameFont deviceFontFamilyNameFont = new DeviceFontFamilyNameFont();
        deviceFontFamilyNameFont.variationSettings = fontVariation$Settings;
        deviceFontFamilyNameFont.familyName = str;
        deviceFontFamilyNameFont.weight = fontWeight;
        VarHandle.storeStoreFence();
        return deviceFontFamilyNameFont;
    }
}
