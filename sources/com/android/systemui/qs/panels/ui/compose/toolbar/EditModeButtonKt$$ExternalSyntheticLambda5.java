package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.foundation.shape.DpCornerSize;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import com.android.systemui.qs.ui.compose.BorderOnFocusKt;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ EditModeButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditModeButtonViewModel editModeButtonViewModel = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButton.<anonymous>.<anonymous> (EditModeButton.kt:152)");
            }
            boolean zChangedInstance = composer.changedInstance(editModeButtonViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                EditModeButtonKt$EditModeButton$2$5$1$1 editModeButtonKt$EditModeButton$2$5$1$1 = new EditModeButtonKt$EditModeButton$2$5$1$1(0, editModeButtonViewModel, EditModeButtonViewModel.class, "onButtonClick", "onButtonClick()V", 0);
                composer.updateRememberedValue(editModeButtonKt$EditModeButton$2$5$1$1);
                objRememberedValue = editModeButtonKt$EditModeButton$2$5$1$1;
            }
            Function function = (FunctionReference) objRememberedValue;
            DpCornerSize dpCornerSizeM180CornerSize0680j_4 = CornerSizeKt.m180CornerSize0680j_4(Dp.m739constructorimpl(28));
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            RoundedCornerShape roundedCornerShape2 = new RoundedCornerShape(dpCornerSizeM180CornerSize0680j_4, dpCornerSizeM180CornerSize0680j_4, dpCornerSizeM180CornerSize0680j_4, dpCornerSizeM180CornerSize0680j_4);
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(Modifier.Companion, "qs_edit_mode_button");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            IconButtonKt.IconButton(1572864, 28, null, composer, BorderOnFocusKt.m2536borderOnFocusPOIbLQ4$default(modifierSysuiResTag, colorScheme.secondary, CornerSizeKt.m180CornerSize0680j_4(Dp.m739constructorimpl(24))), roundedCornerShape2, (Function0) function, ComposableSingletons$EditModeButtonKt.lambda$2035914546, false);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
