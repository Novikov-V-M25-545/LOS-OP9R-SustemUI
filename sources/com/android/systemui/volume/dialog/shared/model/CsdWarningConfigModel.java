package com.android.systemui.volume.dialog.shared.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CsdWarningConfigModel {
    public List actions;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CsdWarningConfigModel) && Intrinsics.areEqual(this.actions, ((CsdWarningConfigModel) obj).actions);
    }

    public final int hashCode() {
        return this.actions.hashCode();
    }

    public final String toString() {
        return "CsdWarningConfigModel(actions=" + this.actions + ")";
    }
}
