package com.android.systemui.communal.ui.compose;

import android.widget.RemoteViews;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda43 implements Function2 {
    public /* synthetic */ List f$1;
    public /* synthetic */ Function1 f$10;
    public /* synthetic */ Function1 f$11;
    public /* synthetic */ WidgetConfigurator f$12;
    public /* synthetic */ RemoteViews.InteractionHandler f$13;
    public /* synthetic */ CommunalAppWidgetSection f$14;
    public /* synthetic */ ContentScope f$15;
    public /* synthetic */ BaseCommunalViewModel f$2;
    public /* synthetic */ PaddingValuesImpl f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ LazyGridState f$7;
    public /* synthetic */ ContentListState f$8;
    public /* synthetic */ Function1 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        CommunalHubKt.m950CommunalHubLazyGridMGE6UKE(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, this.f$14, this.f$15, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(805306375));
        return Unit.INSTANCE;
    }
}
