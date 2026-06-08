package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditModeKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ EditModeViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EditModeViewModel editModeViewModel = this.f$0;
        EditModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1 editModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1 = new EditModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1();
        editModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1.$viewModel$inlined = editModeViewModel;
        VarHandle.storeStoreFence();
        return editModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1;
    }
}
