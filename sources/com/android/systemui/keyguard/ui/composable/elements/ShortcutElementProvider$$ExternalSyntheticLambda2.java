package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ KeyguardQuickAffordanceViewBinder f$1;
    public /* synthetic */ Flow f$2;
    public /* synthetic */ Flow f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ KeyguardIndicationController f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.f$1;
        Flow flow = this.f$2;
        Flow flow2 = this.f$3;
        int i = this.f$4;
        KeyguardIndicationController keyguardIndicationController = this.f$5;
        Context context = (Context) obj;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_padding);
        LaunchableImageView launchableImageView = new LaunchableImageView(context, null);
        launchableImageView.setId(i);
        launchableImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        launchableImageView.setBackground(resources.getDrawable(R.drawable.keyguard_bottom_affordance_bg, theme));
        launchableImageView.setForeground(context.getResources().getDrawable(R.drawable.keyguard_bottom_affordance_selected_border, context.getTheme()));
        launchableImageView.setVisibility(4);
        launchableImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        ShortcutElementProvider$$ExternalSyntheticLambda3 shortcutElementProvider$$ExternalSyntheticLambda3 = new ShortcutElementProvider$$ExternalSyntheticLambda3(1);
        shortcutElementProvider$$ExternalSyntheticLambda3.f$0 = keyguardIndicationController;
        VarHandle.storeStoreFence();
        function1.invoke(keyguardQuickAffordanceViewBinder.bind(launchableImageView, flow, flow2, shortcutElementProvider$$ExternalSyntheticLambda3));
        return launchableImageView;
    }
}
