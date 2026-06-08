package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ColorScheme colorScheme = (ColorScheme) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.CtaTileInViewModeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunalHub.kt:1498)");
                    }
                    Modifier.Companion companion = Modifier.Companion;
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, modifierFillMaxHeight$default, 1.0f, false, 2, null);
                    float f2 = ButtonDefaults.SmallStartPadding;
                    ButtonColors buttonColorsM249buttonColorsro_MJ88 = ButtonDefaults.m249buttonColorsro_MJ88(0L, colorScheme.onPrimary, composer, 13);
                    BorderStroke borderStrokeM37BorderStrokecXLIe8U = BorderStrokeKt.m37BorderStrokecXLIe8U(Dp.m739constructorimpl((float) 1.0d), colorScheme.primaryContainer);
                    boolean zChangedInstance = composer.changedInstance(baseCommunalViewModel);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1 communalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1 = new CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1(0, baseCommunalViewModel, BaseCommunalViewModel.class, "onDismissCtaTile", "onDismissCtaTile()V", 0);
                        composer.updateRememberedValue(communalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1);
                        objRememberedValue = communalHubKt$CtaTileInViewModeContent$1$1$2$1$1$1;
                    }
                    float f3 = 0;
                    ButtonKt.OutlinedButton((Function0) ((FunctionReference) objRememberedValue), modifierWeight$default, false, null, buttonColorsM249buttonColorsro_MJ88, borderStrokeM37BorderStrokecXLIe8U, new PaddingValuesImpl(Dp.m739constructorimpl(f3), Dp.m739constructorimpl(f3), Dp.m739constructorimpl(f3), Dp.m739constructorimpl(f3)), ComposableSingletons$CommunalHubKt.f15lambda$1263281864, composer, 817889280, 300);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance, SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), 1.0f, false, 2, null);
                    ButtonColors buttonColorsM249buttonColorsro_MJ882 = ButtonDefaults.m249buttonColorsro_MJ88(colorScheme.primaryContainer, colorScheme.onPrimaryContainer, composer, 12);
                    boolean zChangedInstance2 = composer.changedInstance(baseCommunalViewModel);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        f = f3;
                        CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1 communalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1 = new CommunalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1(0, baseCommunalViewModel, BaseCommunalViewModel.class, "onOpenWidgetEditor", "onOpenWidgetEditor(Z)V", 0);
                        composer.updateRememberedValue(communalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1);
                        objRememberedValue2 = communalHubKt$CtaTileInViewModeContent$1$1$2$1$2$1;
                    } else {
                        f = f3;
                    }
                    ButtonKt.Button((Function0) objRememberedValue2, modifierWeight$default2, false, null, buttonColorsM249buttonColorsro_MJ882, null, null, new PaddingValuesImpl(Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), Dp.m739constructorimpl(f)), ComposableSingletons$CommunalHubKt.f16lambda$1707479242, composer, 817889280, 364);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                CommunalHubKt.ScrollOnUpdatedLiveContentEffect((List) this.f$1, (LazyGridState) this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                CommunalHubKt.EmptyStateCta((PaddingValuesImpl) this.f$1, (BaseCommunalViewModel) this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return unit;
    }
}
