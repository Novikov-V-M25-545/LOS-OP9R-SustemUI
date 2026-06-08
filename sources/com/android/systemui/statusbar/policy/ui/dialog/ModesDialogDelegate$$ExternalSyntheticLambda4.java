package com.android.systemui.statusbar.policy.ui.dialog;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsProperties_androidKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ SystemUIDialog f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SystemUIDialog systemUIDialog = this.f$0;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsProperties_androidKt.setTestTagsAsResourceId(semanticsConfiguration);
        SemanticsPropertiesKt.setPaneTitle(semanticsConfiguration, systemUIDialog.getContext().getString(R.string.accessibility_desc_quick_settings));
        return Unit.INSTANCE;
    }
}
