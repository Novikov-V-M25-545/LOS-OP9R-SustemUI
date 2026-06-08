package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.satellite.ui.binder.DeviceBasedSatelliteIconBinder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleBindableStatusBarIconView extends ModernStatusBarView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public StatusBarIconView dotView;
    public ImageView iconView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static SingleBindableStatusBarIconView$Companion$withDefaultBinding$2 withDefaultBinding(SingleBindableStatusBarIconView singleBindableStatusBarIconView, DeviceBasedSatelliteIconBinder$$ExternalSyntheticLambda0 deviceBasedSatelliteIconBinder$$ExternalSyntheticLambda0, Function3 function3) {
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(2);
            StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(-1);
            StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(-1);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            RepeatWhenAttachedKt.repeatWhenAttached$default(singleBindableStatusBarIconView, null, new SingleBindableStatusBarIconView$Companion$withDefaultBinding$1(function3, singleBindableStatusBarIconView, ref$BooleanRef, stateFlowImplMutableStateFlow, stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow3, null), 3);
            SingleBindableStatusBarIconView$Companion$withDefaultBinding$2 singleBindableStatusBarIconView$Companion$withDefaultBinding$2 = new SingleBindableStatusBarIconView$Companion$withDefaultBinding$2();
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$decorTint = stateFlowImplMutableStateFlow3;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$iconTint = stateFlowImplMutableStateFlow2;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$shouldBeVisible = deviceBasedSatelliteIconBinder$$ExternalSyntheticLambda0;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$visibilityState = stateFlowImplMutableStateFlow;
            singleBindableStatusBarIconView$Companion$withDefaultBinding$2.$isCollecting = ref$BooleanRef;
            VarHandle.storeStoreFence();
            return singleBindableStatusBarIconView$Companion$withDefaultBinding$2;
        }
    }

    public SingleBindableStatusBarIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView
    public final void initView(String str, Function0 function0) {
        super.initView(str, function0);
        this.iconView = (ImageView) requireViewById(R.id.icon_view);
        this.dotView = (StatusBarIconView) requireViewById(R.id.status_bar_dot);
    }

    @Override // android.view.View
    public final String toString() {
        String str = this.slot;
        if (str == null) {
            str = null;
        }
        ModernStatusBarViewBinding modernStatusBarViewBinding = this.binding;
        return TransitionKt$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("SingleBindableStatusBarIcon(slot='", str, "', isCollecting=", (modernStatusBarViewBinding != null ? modernStatusBarViewBinding : null).isCollecting(), ", visibleState="), StatusBarIconView.getVisibleStateString(this.iconVisibleState), "); viewString=", super.toString());
    }
}
