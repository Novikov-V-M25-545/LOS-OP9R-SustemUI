package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerViewBinder$bindAnimationsEnabled$$inlined$collectTracingEach$1 implements FlowCollector {
    public /* synthetic */ NotificationIconContainer $receiver$inlined;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "NIC#bindAnimationsEnabled");
        }
        try {
            this.$receiver$inlined.setAnimationsEnabled(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
