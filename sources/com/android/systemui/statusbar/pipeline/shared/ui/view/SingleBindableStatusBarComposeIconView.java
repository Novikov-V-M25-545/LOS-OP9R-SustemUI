package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.ComposeView;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleBindableStatusBarComposeIconView extends ModernStatusBarView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ComposeView composeView;
    public StatusBarIconView dotView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 withDefaultBinding(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, StackedMobileIconBinder$$ExternalSyntheticLambda0 stackedMobileIconBinder$$ExternalSyntheticLambda0, Function4 function4) {
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(2);
            StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(-1);
            StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(-1);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            RepeatWhenAttachedKt.repeatWhenAttached$default(singleBindableStatusBarComposeIconView, null, new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$1(function4, singleBindableStatusBarComposeIconView, stateFlowImplMutableStateFlow2, ref$BooleanRef, stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow3, null), 3);
            SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 = new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2();
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$shouldBeVisible = stackedMobileIconBinder$$ExternalSyntheticLambda0;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$visibilityState = stateFlowImplMutableStateFlow;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$iconTint = stateFlowImplMutableStateFlow2;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$decorTint = stateFlowImplMutableStateFlow3;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2.$isCollecting = ref$BooleanRef;
            VarHandle.storeStoreFence();
            return singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2;
        }
    }

    public SingleBindableStatusBarComposeIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView
    public final void initView(String str, Function0 function0) {
        super.initView(str, function0);
        this.composeView = (ComposeView) requireViewById(R.id.compose_view);
        this.dotView = (StatusBarIconView) requireViewById(R.id.status_bar_dot);
    }

    @Override // android.view.View
    public final String toString() {
        String str = this.slot;
        if (str == null) {
            str = null;
        }
        ModernStatusBarViewBinding modernStatusBarViewBinding = this.binding;
        return TransitionKt$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("SingleBindableStatusBarComposeIcon(slot='", str, "', isCollecting=", (modernStatusBarViewBinding != null ? modernStatusBarViewBinding : null).isCollecting(), ", visibleState="), StatusBarIconView.getVisibleStateString(this.iconVisibleState), "); viewString=", super.toString());
    }
}
