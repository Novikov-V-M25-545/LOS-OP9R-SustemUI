package com.android.systemui.qs;

import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QSTileIconKt {
    public static final QSTile.Icon asQSTileIcon(Icon icon) {
        if (!(icon instanceof Icon.Loaded)) {
            if (icon instanceof Icon.Resource) {
                return QSTileImpl.ResourceIcon.get(((Icon.Resource) icon).resId);
            }
            throw new NoWhenBranchMatchedException();
        }
        Icon.Loaded loaded = (Icon.Loaded) icon;
        Integer num = loaded.resId;
        if (num == null) {
            return new QSTileImpl.DrawableIcon(loaded.drawable);
        }
        Drawable drawable = loaded.drawable;
        num.getClass();
        return new QSTileImpl.DrawableIconWithRes(num.intValue(), drawable);
    }
}
