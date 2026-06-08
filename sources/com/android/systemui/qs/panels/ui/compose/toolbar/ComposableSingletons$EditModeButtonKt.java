package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.icons.EditKt;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposableSingletons$EditModeButtonKt {

    /* JADX INFO: renamed from: lambda$-2080145666, reason: not valid java name */
    public static final ComposableLambda f50lambda$2080145666;
    public static final ComposableLambda lambda$2035914546;

    static {
        final int i = 0;
        f50lambda$2080145666 = ComposableLambdaKt.composableLambdaInstance(-2080145666, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2 = i;
                Unit unit = Unit.INSTANCE;
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$-2080145666.<anonymous> (EditModeButton.kt:142)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer, R.string.qs_edit_mode_tooltip);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m125paddingVpY3zN4(Modifier.Companion, Dp.m739constructorimpl(8), Dp.m739constructorimpl(12)), 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 2, 0, typography.labelLarge, composer, 48, 24576, 113660);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$2035914546.<anonymous> (EditModeButton.kt:162)");
                            }
                            ImageVector imageVectorBuild = EditKt._Edit;
                            if (imageVectorBuild == null) {
                                float f = 24;
                                ImageVector.Builder builder = new ImageVector.Builder("Edit", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, false, 224);
                                SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
                                PathBuilder pathBuilder = new PathBuilder();
                                pathBuilder.moveTo(160.0f, 840.0f);
                                pathBuilder.quadToRelative(-17.0f, 0.0f, -28.5f, -11.5f);
                                pathBuilder.reflectiveQuadTo(120.0f, 800.0f);
                                pathBuilder.verticalLineToRelative(-97.0f);
                                pathBuilder.quadToRelative(0.0f, -16.0f, 6.0f, -30.5f);
                                pathBuilder.reflectiveQuadToRelative(17.0f, -25.5f);
                                pathBuilder.lineToRelative(505.0f, -504.0f);
                                pathBuilder.quadToRelative(12.0f, -11.0f, 26.5f, -17.0f);
                                pathBuilder.reflectiveQuadToRelative(30.5f, -6.0f);
                                pathBuilder.quadToRelative(16.0f, 0.0f, 31.0f, 6.0f);
                                pathBuilder.reflectiveQuadToRelative(26.0f, 18.0f);
                                pathBuilder.lineToRelative(55.0f, 56.0f);
                                pathBuilder.quadToRelative(12.0f, 11.0f, 17.5f, 26.0f);
                                pathBuilder.reflectiveQuadToRelative(5.5f, 30.0f);
                                pathBuilder.quadToRelative(0.0f, 16.0f, -5.5f, 30.5f);
                                pathBuilder.reflectiveQuadTo(817.0f, 313.0f);
                                pathBuilder.lineTo(313.0f, 817.0f);
                                pathBuilder.quadToRelative(-11.0f, 11.0f, -25.5f, 17.0f);
                                pathBuilder.reflectiveQuadToRelative(-30.5f, 6.0f);
                                pathBuilder.horizontalLineToRelative(-97.0f);
                                pathBuilder.close();
                                pathBuilder._nodes.add(new PathNode.RelativeMoveTo(544.0f, -528.0f));
                                pathBuilder.lineToRelative(56.0f, -56.0f);
                                pathBuilder.lineToRelative(-56.0f, -56.0f);
                                pathBuilder.lineToRelative(-56.0f, 56.0f);
                                pathBuilder.lineToRelative(56.0f, 56.0f);
                                pathBuilder.close();
                                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 0, 1.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild = builder.build();
                                EditKt._Edit = imageVectorBuild;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild, StringResources_androidKt.stringResource(composer2, R.string.accessibility_quick_settings_edit), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i2 = 1;
        lambda$2035914546 = ComposableLambdaKt.composableLambdaInstance(2035914546, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i22 = i2;
                Unit unit = Unit.INSTANCE;
                switch (i22) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$-2080145666.<anonymous> (EditModeButton.kt:142)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer, R.string.qs_edit_mode_tooltip);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m125paddingVpY3zN4(Modifier.Companion, Dp.m739constructorimpl(8), Dp.m739constructorimpl(12)), 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 2, 0, typography.labelLarge, composer, 48, 24576, 113660);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.lambda$2035914546.<anonymous> (EditModeButton.kt:162)");
                            }
                            ImageVector imageVectorBuild = EditKt._Edit;
                            if (imageVectorBuild == null) {
                                float f = 24;
                                ImageVector.Builder builder = new ImageVector.Builder("Edit", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, false, 224);
                                SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
                                PathBuilder pathBuilder = new PathBuilder();
                                pathBuilder.moveTo(160.0f, 840.0f);
                                pathBuilder.quadToRelative(-17.0f, 0.0f, -28.5f, -11.5f);
                                pathBuilder.reflectiveQuadTo(120.0f, 800.0f);
                                pathBuilder.verticalLineToRelative(-97.0f);
                                pathBuilder.quadToRelative(0.0f, -16.0f, 6.0f, -30.5f);
                                pathBuilder.reflectiveQuadToRelative(17.0f, -25.5f);
                                pathBuilder.lineToRelative(505.0f, -504.0f);
                                pathBuilder.quadToRelative(12.0f, -11.0f, 26.5f, -17.0f);
                                pathBuilder.reflectiveQuadToRelative(30.5f, -6.0f);
                                pathBuilder.quadToRelative(16.0f, 0.0f, 31.0f, 6.0f);
                                pathBuilder.reflectiveQuadToRelative(26.0f, 18.0f);
                                pathBuilder.lineToRelative(55.0f, 56.0f);
                                pathBuilder.quadToRelative(12.0f, 11.0f, 17.5f, 26.0f);
                                pathBuilder.reflectiveQuadToRelative(5.5f, 30.0f);
                                pathBuilder.quadToRelative(0.0f, 16.0f, -5.5f, 30.5f);
                                pathBuilder.reflectiveQuadTo(817.0f, 313.0f);
                                pathBuilder.lineTo(313.0f, 817.0f);
                                pathBuilder.quadToRelative(-11.0f, 11.0f, -25.5f, 17.0f);
                                pathBuilder.reflectiveQuadToRelative(-30.5f, 6.0f);
                                pathBuilder.horizontalLineToRelative(-97.0f);
                                pathBuilder.close();
                                pathBuilder._nodes.add(new PathNode.RelativeMoveTo(544.0f, -528.0f));
                                pathBuilder.lineToRelative(56.0f, -56.0f);
                                pathBuilder.lineToRelative(-56.0f, -56.0f);
                                pathBuilder.lineToRelative(-56.0f, 56.0f);
                                pathBuilder.lineToRelative(56.0f, 56.0f);
                                pathBuilder.close();
                                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 0, 1.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild = builder.build();
                                EditKt._Edit = imageVectorBuild;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild, StringResources_androidKt.stringResource(composer2, R.string.accessibility_quick_settings_edit), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
    }
}
