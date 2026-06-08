package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EnableWidgetDialogKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SystemUIDialogFactory f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        SystemUIDialogFactory systemUIDialogFactory = this.f$1;
        String str = this.f$2;
        String str2 = this.f$3;
        Function0 function0 = this.f$4;
        Function0 function02 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).intValue();
        EnableWidgetDialogKt.EnableWidgetDialog(z, systemUIDialogFactory, str, str2, function0, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
