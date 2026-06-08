package com.android.systemui.communal.ui.view.layout.sections;

import android.util.SizeF;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalAppWidgetSection$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ CommunalAppWidgetSection f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ CommunalContentModel.WidgetContent.Widget f$3;
    public /* synthetic */ SizeF f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CommunalAppWidgetSection communalAppWidgetSection = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        CommunalContentModel.WidgetContent.Widget widget = this.f$3;
        SizeF sizeF = this.f$4;
        boolean z2 = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        communalAppWidgetSection.Widget(z, function0, widget, sizeF, z2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
