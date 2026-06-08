package com.android.wm.shell.windowdecor.common;

import android.graphics.Region;
import android.window.DesktopExperienceFlags;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowDecorationGestureExclusionTracker$exclusionRegions$1 extends HashMap {
    final /* synthetic */ WindowDecorationGestureExclusionTracker this$0;

    public WindowDecorationGestureExclusionTracker$exclusionRegions$1(WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker) {
        this.this$0 = windowDecorationGestureExclusionTracker;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Integer) {
            return super.containsKey((Integer) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Region) {
            return super.containsValue((Region) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        int iIntValue = ((Number) obj).intValue();
        if (!DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
            return this.this$0.exclusionRegion;
        }
        Region region = (Region) super.get(Integer.valueOf(iIntValue));
        return region == null ? new Region() : region;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Integer) ? obj2 : (Region) super.getOrDefault((Integer) obj, (Region) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof Integer) {
            return (Region) super.remove((Integer) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof Integer) && (obj2 instanceof Region)) {
            return super.remove((Integer) obj, (Region) obj2);
        }
        return false;
    }
}
