package com.android.settingslib.notification.modes;

import android.graphics.drawable.Drawable;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.base.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ZenIconLoader$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ ZenIconLoader f$0;
    public /* synthetic */ ZenIcon.Key f$1;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        ZenIconLoader zenIconLoader = this.f$0;
        ZenIcon.Key key = this.f$1;
        Drawable drawable = (Drawable) obj;
        synchronized (zenIconLoader.mCache) {
            zenIconLoader.mCache.put(key, drawable != null ? drawable : ZenIconLoader.MISSING);
        }
        return drawable;
    }
}
