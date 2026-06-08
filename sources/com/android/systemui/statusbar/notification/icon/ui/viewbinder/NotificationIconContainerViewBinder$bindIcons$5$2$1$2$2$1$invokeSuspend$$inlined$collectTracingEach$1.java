package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.os.Trace;
import android.widget.FrameLayout;
import com.android.systemui.statusbar.StatusBarIconView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationIconContainerViewBinder$bindIcons$5$2$1$2$2$1$invokeSuspend$$inlined$collectTracingEach$1 implements FlowCollector {
    public /* synthetic */ Lazy $lazyTag;
    public /* synthetic */ StatusBarIconView $sbiv$inlined;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        StatusBarIconView statusBarIconView = this.$sbiv$inlined;
        String str = Trace.isTagEnabled(4096L) ? (String) this.$lazyTag.getValue() : null;
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj;
            if (!Intrinsics.areEqual(layoutParams, statusBarIconView.getLayoutParams())) {
                statusBarIconView.setLayoutParams(layoutParams);
            }
            return Unit.INSTANCE;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
