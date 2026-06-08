package com.android.systemui.controls.management;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import com.android.systemui.controls.CustomIconCache;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class FavoritesModel$elements$1$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Icon icon;
        String str = (String) obj2;
        CustomIconCache customIconCache = (CustomIconCache) this.receiver;
        if (!Intrinsics.areEqual((ComponentName) obj, customIconCache.currentComponent)) {
            return null;
        }
        synchronized (customIconCache.cache) {
            icon = (Icon) customIconCache.cache.get(str);
        }
        return icon;
    }
}
