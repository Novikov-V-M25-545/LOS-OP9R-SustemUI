package com.android.systemui.communal.ui.viewmodel;

import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SetListener implements Request {
    public int appWidgetId;
    public CommunalAppWidgetHostView listener;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetListener)) {
            return false;
        }
        SetListener setListener = (SetListener) obj;
        return this.appWidgetId == setListener.appWidgetId && Intrinsics.areEqual(this.listener, setListener.listener);
    }

    public final int hashCode() {
        return this.listener.hashCode() + (Integer.hashCode(this.appWidgetId) * 31);
    }

    public final String toString() {
        return "SetListener(appWidgetId=" + this.appWidgetId + ", listener=" + this.listener + ")";
    }
}
