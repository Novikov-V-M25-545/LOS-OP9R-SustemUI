package androidx.compose.material3;

import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.MotionScheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MaterialThemeKt {
    public static final StaticProvidableCompositionLocal _localMotionScheme;

    /* JADX INFO: renamed from: androidx.compose.material3.MaterialThemeKt$MaterialTheme$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public /* synthetic */ Function2 $content;
        public /* synthetic */ Typography $typography;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:107)");
                }
                TextKt.ProvideTextStyle(this.$typography.bodyLarge, this.$content, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    static {
        final int i = 0;
        new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.material3.MaterialThemeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMotionScheme;
                        return Boolean.FALSE;
                    default:
                        return MotionScheme.StandardMotionSchemeImpl.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        _localMotionScheme = new StaticProvidableCompositionLocal(new Function0() { // from class: androidx.compose.material3.MaterialThemeKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        StaticProvidableCompositionLocal staticProvidableCompositionLocal = MaterialThemeKt._localMotionScheme;
                        return Boolean.FALSE;
                    default:
                        return MotionScheme.StandardMotionSchemeImpl.INSTANCE;
                }
            }
        });
    }

    public static final void MaterialTheme(ColorScheme colorScheme, MotionScheme motionScheme, Shapes shapes, Typography typography, Function2 function2, Composer composer, int i, int i2) {
        int i3;
        Shapes shapes2;
        Composer composerStartRestartGroup = composer.startRestartGroup(904511636);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(colorScheme) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(motionScheme) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                shapes2 = shapes;
                int i4 = composerStartRestartGroup.changed(shapes2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
                i3 |= i4;
            } else {
                shapes2 = shapes;
            }
            i3 |= i4;
        } else {
            shapes2 = shapes;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(typography) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            } else if ((i2 & 4) != 0) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:138)");
                }
                Shapes shapes3 = (Shapes) composerStartRestartGroup.consume(ShapesKt.LocalShapes);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                shapes2 = shapes3;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme (MaterialTheme.kt:96)");
            }
            RippleNodeFactory rippleNodeFactoryM283rippleH2RKhps$default = RippleKt.m283rippleH2RKhps$default(0.0f, false, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:222)");
            }
            long j = colorScheme.primary;
            boolean zChanged = composerStartRestartGroup.changed(j);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TextSelectionColors(j, ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), 0.4f, Color.m439getColorSpaceimpl(j)));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            TextSelectionColors textSelectionColors = (TextSelectionColors) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ProvidedValue[] providedValueArr = {ColorSchemeKt.LocalColorScheme.provides(colorScheme), _localMotionScheme.provides(motionScheme), IndicationKt.LocalIndication.provides(rippleNodeFactoryM283rippleH2RKhps$default), ShapesKt.LocalShapes.provides(shapes2), TextSelectionColorsKt.LocalTextSelectionColors.provides(textSelectionColors), TypographyKt.LocalTypography.provides(typography)};
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$typography = typography;
            anonymousClass2.$content = function2;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(-1750539308, true, anonymousClass2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MaterialThemeKt$$ExternalSyntheticLambda2 materialThemeKt$$ExternalSyntheticLambda2 = new MaterialThemeKt$$ExternalSyntheticLambda2();
            materialThemeKt$$ExternalSyntheticLambda2.f$0 = colorScheme;
            materialThemeKt$$ExternalSyntheticLambda2.f$1 = motionScheme;
            materialThemeKt$$ExternalSyntheticLambda2.f$2 = shapes2;
            materialThemeKt$$ExternalSyntheticLambda2.f$3 = typography;
            materialThemeKt$$ExternalSyntheticLambda2.f$4 = function2;
            materialThemeKt$$ExternalSyntheticLambda2.f$5 = i;
            materialThemeKt$$ExternalSyntheticLambda2.f$6 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(materialThemeKt$$ExternalSyntheticLambda2);
        }
    }
}
