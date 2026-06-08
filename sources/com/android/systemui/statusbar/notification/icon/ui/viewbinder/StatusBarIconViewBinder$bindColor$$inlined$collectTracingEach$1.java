package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.graphics.drawable.AnimationDrawable;
import android.os.Trace;
import com.android.systemui.statusbar.StatusBarIconView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarIconViewBinder$bindColor$$inlined$collectTracingEach$1 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarIconView $view$inlined;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AnimationDrawable animationDrawable;
        switch (this.$r8$classId) {
            case 0:
                StatusBarIconView statusBarIconView = this.$view$inlined;
                boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled) {
                    Trace.traceBegin(4096L, "SBIV#bindColor");
                }
                try {
                    int iIntValue = ((Number) obj).intValue();
                    statusBarIconView.setStaticDrawableColor(iIntValue);
                    statusBarIconView.setDecorColor(iIntValue);
                    return Unit.INSTANCE;
                } finally {
                    if (zIsTagEnabled) {
                        Trace.traceEnd(4096L);
                    }
                }
            case 1:
                boolean zIsTagEnabled2 = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled2) {
                    Trace.traceBegin(4096L, "SBIV#bindAnimationsEnabled");
                }
                try {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    StatusBarIconView statusBarIconView2 = this.$view$inlined;
                    if (statusBarIconView2.mAllowAnimation != zBooleanValue) {
                        statusBarIconView2.mAllowAnimation = zBooleanValue;
                        statusBarIconView2.updateAnim();
                        if (!statusBarIconView2.mAllowAnimation && (animationDrawable = statusBarIconView2.mAnim) != null) {
                            animationDrawable.setVisible(statusBarIconView2.getVisibility() == 0, true);
                        }
                        break;
                    }
                    return Unit.INSTANCE;
                } finally {
                    if (zIsTagEnabled2) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                boolean zIsTagEnabled3 = Trace.isTagEnabled(4096L);
                if (zIsTagEnabled3) {
                    Trace.traceBegin(4096L, "SBIV#bindTintAlpha");
                }
                try {
                    float fFloatValue = ((Number) obj).floatValue();
                    StatusBarIconView statusBarIconView3 = this.$view$inlined;
                    statusBarIconView3.mDozeAmount = fFloatValue;
                    statusBarIconView3.updateDecorColor();
                    statusBarIconView3.updateIconColor();
                    return Unit.INSTANCE;
                } finally {
                    if (zIsTagEnabled3) {
                        Trace.traceEnd(4096L);
                    }
                }
        }
    }
}
