package com.android.systemui.communal.ui.viewmodel;

import android.util.SizeF;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UpdateSize implements Request {
    public SizeF size;
    public CommunalAppWidgetHostView view;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateSize)) {
            return false;
        }
        UpdateSize updateSize = (UpdateSize) obj;
        return this.size.equals(updateSize.size) && Intrinsics.areEqual(this.view, updateSize.view);
    }

    public final int hashCode() {
        return this.view.hashCode() + (this.size.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateSize(size=" + this.size + ", view=" + this.view + ")";
    }
}
