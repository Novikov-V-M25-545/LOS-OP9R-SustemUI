package com.android.settingslib.notification.modes;

import android.graphics.drawable.Drawable;
import android.util.Log;
import com.android.settingslib.notification.modes.ZenIcon;
import com.google.common.base.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ZenIconLoader$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenIcon.Key f$1;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        ZenIcon.Key key = this.f$1;
        switch (i) {
            case 0:
                Drawable drawable = (Drawable) obj;
                drawable.getClass();
                return new ZenIcon(key, drawable);
            default:
                Log.e("ZenIconLoader", "Error while loading mode icon " + key, (Exception) obj);
                return null;
        }
    }
}
