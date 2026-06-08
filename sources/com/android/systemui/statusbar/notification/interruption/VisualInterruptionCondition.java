package com.android.systemui.statusbar.notification.interruption;

import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VisualInterruptionCondition implements VisualInterruptionSuppressor {
    public final String reason;
    public final Set types;

    public VisualInterruptionCondition(Set set, String str) {
        this.types = set;
        this.reason = str;
    }

    public abstract boolean shouldSuppress();
}
