package com.android.systemui.communal.ui.compose;

import android.util.SizeF;
import android.widget.RemoteViews;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda51 implements Function2 {
    public /* synthetic */ CommunalContentModel f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;
    public /* synthetic */ ResizeableItemFrameViewModel f$10;
    public /* synthetic */ ContentScope f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$15;
    public /* synthetic */ SizeF f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ WidgetConfigurator f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ ContentListState f$7;
    public /* synthetic */ RemoteViews.InteractionHandler f$8;
    public /* synthetic */ CommunalAppWidgetSection f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommunalContentModel communalContentModel = this.f$0;
        BaseCommunalViewModel baseCommunalViewModel = this.f$1;
        SizeF sizeF = this.f$2;
        boolean z = this.f$3;
        Modifier modifier = this.f$4;
        WidgetConfigurator widgetConfigurator = this.f$5;
        int i = this.f$6;
        ContentListState contentListState = this.f$7;
        RemoteViews.InteractionHandler interactionHandler = this.f$8;
        CommunalAppWidgetSection communalAppWidgetSection = this.f$9;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$10;
        ContentScope contentScope = this.f$11;
        boolean z2 = this.f$12;
        int i2 = this.f$13;
        int i3 = this.f$15;
        ((Integer) obj2).getClass();
        CommunalHubKt.CommunalContent(communalContentModel, baseCommunalViewModel, sizeF, z, modifier, widgetConfigurator, i, contentListState, interactionHandler, communalAppWidgetSection, resizeableItemFrameViewModel, contentScope, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
