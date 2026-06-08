package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        QSFragmentCompose qSFragmentCompose = this.f$0;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                QSFragmentComposeViewModel qSFragmentComposeViewModel = qSFragmentCompose.viewModel;
                if (qSFragmentComposeViewModel == null) {
                    qSFragmentComposeViewModel = null;
                }
                if (qSFragmentComposeViewModel.isEditing()) {
                    if (qSFragmentCompose.bottomBarPositionInRoot.m756containsgyyYBs((((long) ((int) fFloatValue2)) & 4294967295L) | (((long) ((int) fFloatValue)) << 32))) {
                        z = true;
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                qSFragmentCompose.CollapsableQuickSettingsSTL((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.QSFragmentCompose.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QSFragmentCompose.kt:244)");
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifier = SysuiTestTagKt.TestTagAsResourceIdModifier;
                    companion.getClass();
                    int i2 = QSFragmentCompose.$r8$clinit;
                    qSFragmentCompose.Content(modifier, composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
