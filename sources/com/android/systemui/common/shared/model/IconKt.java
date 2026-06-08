package com.android.systemui.common.shared.model;

import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IconKt {
    public static Icon.Loaded asIcon$default(Drawable drawable, ContentDescription.Loaded loaded, Integer num, int i) {
        if ((i & 1) != 0) {
            loaded = null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return new Icon.Loaded(drawable, loaded, num, (String) null);
    }
}
