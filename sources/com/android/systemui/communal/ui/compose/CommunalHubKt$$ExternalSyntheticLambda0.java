package com.android.systemui.communal.ui.compose;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.SmartspaceAppWidgetHostView;
import com.android.systemui.communal.widgets.SmartspaceAppWidgetHostView$$ExternalSyntheticLambda0;
import com.android.systemui.util.animation.UniqueObjectHostView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) obj2;
                UniqueObjectHostView uniqueObjectHostView = baseCommunalViewModel.mediaHost.hostView;
                if (uniqueObjectHostView == null) {
                    uniqueObjectHostView = null;
                }
                uniqueObjectHostView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                UniqueObjectHostView uniqueObjectHostView2 = baseCommunalViewModel.mediaHost.hostView;
                if (uniqueObjectHostView2 != null) {
                    return uniqueObjectHostView2;
                }
                return null;
            case 1:
                ((Function1) obj2).invoke((LayoutCoordinates) obj);
                return unit;
            case 2:
                ((ReusableGraphicsLayerScope) obj).setAlpha(((Number) ((State) obj2).getValue()).floatValue());
                return unit;
            case 3:
                ((SmartspaceAppWidgetHostView) obj).updateAppWidget(((CommunalContentModel.Smartspace) obj2).remoteViews);
                return unit;
            default:
                RemoteViews.InteractionHandler interactionHandler = (RemoteViews.InteractionHandler) obj2;
                SmartspaceAppWidgetHostView smartspaceAppWidgetHostView = new SmartspaceAppWidgetHostView((Context) obj);
                SmartspaceAppWidgetHostView$$ExternalSyntheticLambda0 smartspaceAppWidgetHostView$$ExternalSyntheticLambda0 = new SmartspaceAppWidgetHostView$$ExternalSyntheticLambda0();
                smartspaceAppWidgetHostView$$ExternalSyntheticLambda0.f$0 = smartspaceAppWidgetHostView;
                VarHandle.storeStoreFence();
                smartspaceAppWidgetHostView.launchableViewDelegate = new LaunchableViewDelegate(smartspaceAppWidgetHostView, smartspaceAppWidgetHostView$$ExternalSyntheticLambda0);
                VarHandle.storeStoreFence();
                if (interactionHandler != null) {
                    smartspaceAppWidgetHostView.setInteractionHandler(interactionHandler);
                }
                return smartspaceAppWidgetHostView;
        }
    }
}
