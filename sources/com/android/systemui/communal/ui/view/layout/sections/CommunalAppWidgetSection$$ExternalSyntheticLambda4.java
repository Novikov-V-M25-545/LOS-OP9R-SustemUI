package com.android.systemui.communal.ui.view.layout.sections;

import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel;
import com.android.systemui.communal.widgets.CommunalAppWidgetHost;
import com.android.systemui.communal.widgets.CommunalAppWidgetHostView;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalAppWidgetSection$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalAppWidgetViewModel f$0;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$1;

    public /* synthetic */ CommunalAppWidgetSection$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                CommunalAppWidgetViewModel communalAppWidgetViewModel = this.f$0;
                int i2 = this.f$1.appWidgetId;
                communalAppWidgetViewModel.multiUserHelper.getClass();
                ((CommunalAppWidgetHost) communalAppWidgetViewModel.appWidgetHostLazy.get()).removeListener(i2);
                ((CommunalAppWidgetHostView) obj).setTag(R.id.communal_widget_listener_tag, null);
                break;
            default:
                CommunalAppWidgetViewModel communalAppWidgetViewModel2 = this.f$0;
                int i3 = this.f$1.appWidgetId;
                communalAppWidgetViewModel2.multiUserHelper.getClass();
                ((CommunalAppWidgetHost) communalAppWidgetViewModel2.appWidgetHostLazy.get()).removeListener(i3);
                break;
        }
        return unit;
    }
}
