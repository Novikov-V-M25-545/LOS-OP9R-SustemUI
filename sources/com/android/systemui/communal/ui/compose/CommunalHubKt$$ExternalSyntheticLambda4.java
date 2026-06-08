package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                CommunalContentModel.WidgetContent.Widget widget = (CommunalContentModel.WidgetContent.Widget) this.f$1;
                Modifier modifier = this.f$2;
                WidgetConfigurator widgetConfigurator = (WidgetConfigurator) this.f$3;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                CommunalHubKt.WidgetConfigureButton(z, widget, modifier, widgetConfigurator, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                boolean z2 = this.f$0;
                Function0 function0 = (Function0) this.f$1;
                Modifier modifier2 = this.f$2;
                Function3 function3 = (Function3) this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                CommunalHubKt.ToolbarButton(z2, function0, modifier2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
