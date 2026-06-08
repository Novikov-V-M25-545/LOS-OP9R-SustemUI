package com.android.systemui.communal.ui.view.layout.sections;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.core.os.BuildCompat;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.communal.util.DensityUtils;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView$$ExternalSyntheticLambda0;
import com.android.systemui.communal.widgets.WidgetInteractionHandler;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalAppWidgetSection$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ CommunalAppWidgetSection f$0;

    /* JADX WARN: Type inference failed for: r4v9, types: [com.android.systemui.communal.widgets.CommunalAppWidgetHostView$cornerRadiusEnforcementOutline$1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        WidgetInteractionHandler widgetInteractionHandler = this.f$0.interactionHandler;
        final CommunalAppWidgetHostView communalAppWidgetHostView = new CommunalAppWidgetHostView(context, widgetInteractionHandler);
        communalAppWidgetHostView.interactionHandler = widgetInteractionHandler;
        CommunalAppWidgetHostView$$ExternalSyntheticLambda0 communalAppWidgetHostView$$ExternalSyntheticLambda0 = new CommunalAppWidgetHostView$$ExternalSyntheticLambda0();
        communalAppWidgetHostView$$ExternalSyntheticLambda0.f$0 = communalAppWidgetHostView;
        VarHandle.storeStoreFence();
        communalAppWidgetHostView.launchableViewDelegate = new LaunchableViewDelegate(communalAppWidgetHostView, communalAppWidgetHostView$$ExternalSyntheticLambda0);
        int i = BuildCompat.$r8$clinit;
        communalAppWidgetHostView.enforcedCornerRadius = Math.min((DensityUtils.windowManagerService != null ? r1.getInitialDisplayDensity(0) / r1.getBaseDisplayDensity(0) : 1.0f) * context.getResources().getDimension(R.dimen.communal_enforced_rounded_corner_max_radius), context.getResources().getDimension(android.R.dimen.system_app_widget_background_radius));
        communalAppWidgetHostView.enforcedRectangle = new Rect();
        communalAppWidgetHostView.cornerRadiusEnforcementOutline = new ViewOutlineProvider() { // from class: com.android.systemui.communal.widgets.CommunalAppWidgetHostView$cornerRadiusEnforcementOutline$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (!communalAppWidgetHostView.enforcedRectangle.isEmpty()) {
                    CommunalAppWidgetHostView communalAppWidgetHostView2 = communalAppWidgetHostView;
                    float f = communalAppWidgetHostView2.enforcedCornerRadius;
                    if (f > 0.0f) {
                        outline.setRoundRect(communalAppWidgetHostView2.enforcedRectangle, f);
                        return;
                    }
                }
                outline.setEmpty();
            }
        };
        VarHandle.storeStoreFence();
        communalAppWidgetHostView.setExecutor((ThreadPoolExecutor) CommunalAppWidgetSection.widgetExecutor$delegate.getValue());
        return communalAppWidgetHostView;
    }
}
