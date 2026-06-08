package androidx.constraintlayout.core.motion.utils;

import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyCache {
    public final HashMap mMap = new HashMap();

    public final float getFloatValue(Object obj, String str) {
        HashMap map;
        float[] fArr;
        if (this.mMap.containsKey(obj) && (map = (HashMap) this.mMap.get(obj)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }
}
