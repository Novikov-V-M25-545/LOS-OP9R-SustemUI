package com.android.systemui.rotation.impl;

import android.content.Context;
import android.os.Trace;
import com.android.internal.view.RotationPolicy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RotationPolicyWrapperImpl {
    public Context context;

    public final void setRotationLock(String str, boolean z) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "RotationPolicyWrapperImpl#setRotationLock");
        }
        try {
            RotationPolicy.setRotationLock(this.context, z, str);
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
