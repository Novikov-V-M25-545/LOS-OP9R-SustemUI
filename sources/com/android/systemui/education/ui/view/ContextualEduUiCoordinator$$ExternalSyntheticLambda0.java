package com.android.systemui.education.ui.view;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.education.ui.viewmodel.ContextualEduToastViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContextualEduUiCoordinator$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ AccessibilityManager f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        AccessibilityManager accessibilityManager = this.f$1;
        ContextualEduDialog contextualEduDialog = new ContextualEduDialog(context);
        contextualEduDialog.model = (ContextualEduToastViewModel) obj;
        contextualEduDialog.accessibilityManager = accessibilityManager;
        VarHandle.storeStoreFence();
        return contextualEduDialog;
    }
}
