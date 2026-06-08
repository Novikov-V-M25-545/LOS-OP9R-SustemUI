package com.android.systemui.communal.ui.view.layout.sections;

import android.util.SizeF;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel;
import com.android.systemui.communal.ui.viewmodel.SetListener;
import com.android.systemui.communal.ui.viewmodel.UpdateSize;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalAppWidgetSection$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ CommunalAppWidgetSection.WidgetAccessibilityDelegate f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$2;
    public /* synthetic */ CommunalAppWidgetViewModel f$3;
    public /* synthetic */ SizeF f$4;
    public /* synthetic */ boolean f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CommunalAppWidgetSection.WidgetAccessibilityDelegate widgetAccessibilityDelegate = this.f$0;
        boolean z = this.f$1;
        CommunalContentModel.WidgetContent.Widget widget = this.f$2;
        CommunalAppWidgetViewModel communalAppWidgetViewModel = this.f$3;
        SizeF sizeF = this.f$4;
        boolean z2 = this.f$5;
        CommunalAppWidgetHostView communalAppWidgetHostView = (CommunalAppWidgetHostView) obj;
        communalAppWidgetHostView.setAccessibilityDelegate(widgetAccessibilityDelegate);
        communalAppWidgetHostView.setImportantForAccessibility(z ? 0 : 4);
        int i = widget.appWidgetId;
        communalAppWidgetHostView.setAppWidget(i, widget.providerInfo);
        Object tag = communalAppWidgetHostView.getTag(R.id.communal_widget_listener_tag);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num == null || num.intValue() != i) {
            BufferedChannel bufferedChannel = communalAppWidgetViewModel.requests;
            SetListener setListener = new SetListener();
            setListener.appWidgetId = i;
            setListener.listener = communalAppWidgetHostView;
            VarHandle.storeStoreFence();
            bufferedChannel.mo2676trySendJP2dKIU(setListener);
            communalAppWidgetHostView.setTag(R.id.communal_widget_listener_tag, Integer.valueOf(i));
        }
        BufferedChannel bufferedChannel2 = communalAppWidgetViewModel.requests;
        UpdateSize updateSize = new UpdateSize();
        updateSize.size = sizeF;
        updateSize.view = communalAppWidgetHostView;
        VarHandle.storeStoreFence();
        bufferedChannel2.mo2676trySendJP2dKIU(updateSize);
        if (z2) {
            communalAppWidgetHostView.startVisibilityTracking();
        } else {
            communalAppWidgetHostView.stopVisibilityTracking();
        }
        return Unit.INSTANCE;
    }
}
