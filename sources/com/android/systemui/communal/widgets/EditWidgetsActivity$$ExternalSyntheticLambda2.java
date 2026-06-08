package com.android.systemui.communal.widgets;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.communal.ui.compose.CommunalHubKt;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EditWidgetsActivity$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EditWidgetsActivity f$0;

    public /* synthetic */ EditWidgetsActivity$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EditWidgetsActivity editWidgetsActivity;
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        int i2 = 0;
        EditWidgetsActivity editWidgetsActivity2 = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = EditWidgetsActivity.$r8$clinit;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.communal.widgets.EditWidgetsActivity.onCreate.<anonymous>.<anonymous> (EditWidgetsActivity.kt:221)");
                    }
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                    }
                    ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    Modifier modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(modifierFillMaxSize$default, colorScheme.surfaceDim, RectangleShapeKt.RectangleShape);
                    Alignment.Companion.getClass();
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM32backgroundbw27NRU);
                    ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                    Function0 constructor = companion.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
                    Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                    if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                        AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                    }
                    Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                    CommunalEditModeViewModel communalEditModeViewModel = editWidgetsActivity2.communalViewModel;
                    boolean zChangedInstance = composer.changedInstance(editWidgetsActivity2);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        editWidgetsActivity = editWidgetsActivity2;
                        EditWidgetsActivity$onCreate$2$1$1$1$1 editWidgetsActivity$onCreate$2$1$1$1$1 = new EditWidgetsActivity$onCreate$2$1$1$1$1(0, editWidgetsActivity, EditWidgetsActivity.class, "onOpenWidgetPicker", "onOpenWidgetPicker()V", 0);
                        composer.updateRememberedValue(editWidgetsActivity$onCreate$2$1$1$1$1);
                        objRememberedValue = editWidgetsActivity$onCreate$2$1$1$1$1;
                    } else {
                        editWidgetsActivity = editWidgetsActivity2;
                    }
                    Function function = (FunctionReference) objRememberedValue;
                    WidgetConfigurationController widgetConfigurationController = (WidgetConfigurationController) editWidgetsActivity.widgetConfigurator$delegate.getValue();
                    boolean zChangedInstance2 = composer.changedInstance(editWidgetsActivity);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        EditWidgetsActivity$onCreate$2$1$1$2$1 editWidgetsActivity$onCreate$2$1$1$2$1 = new EditWidgetsActivity$onCreate$2$1$1$2$1(0, editWidgetsActivity, EditWidgetsActivity.class, "onEditDone", "onEditDone()V", 0);
                        composer.updateRememberedValue(editWidgetsActivity$onCreate$2$1$1$2$1);
                        objRememberedValue2 = editWidgetsActivity$onCreate$2$1$1$2$1;
                    }
                    CommunalHubKt.CommunalHub(null, communalEditModeViewModel, editWidgetsActivity.widgetSection, null, null, widgetConfigurationController, (Function0) function, (Function0) ((FunctionReference) objRememberedValue2), null, composer, 0, 281);
                    composer.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return unit;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i4 = EditWidgetsActivity.$r8$clinit;
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.communal.widgets.EditWidgetsActivity.onCreate.<anonymous> (EditWidgetsActivity.kt:220)");
                    }
                    EditWidgetsActivity$$ExternalSyntheticLambda2 editWidgetsActivity$$ExternalSyntheticLambda2 = new EditWidgetsActivity$$ExternalSyntheticLambda2(i2);
                    editWidgetsActivity$$ExternalSyntheticLambda2.f$0 = editWidgetsActivity2;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-700058190, true, editWidgetsActivity$$ExternalSyntheticLambda2, composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return unit;
        }
    }
}
