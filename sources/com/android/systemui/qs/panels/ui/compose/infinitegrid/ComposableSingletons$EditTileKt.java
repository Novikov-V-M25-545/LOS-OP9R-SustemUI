package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.R;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.icons.MoreVertKt;
import com.android.systemui.common.ui.icons.UndoKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposableSingletons$EditTileKt {

    /* JADX INFO: renamed from: lambda$-1365015543, reason: not valid java name */
    public static final ComposableLambda f46lambda$1365015543 = null;

    /* JADX INFO: renamed from: lambda$-1928287428, reason: not valid java name */
    public static final ComposableLambda f47lambda$1928287428;

    /* JADX INFO: renamed from: lambda$-2117371898, reason: not valid java name */
    public static final ComposableLambda f48lambda$2117371898;

    /* JADX INFO: renamed from: lambda$-485841417, reason: not valid java name */
    public static final ComposableLambda f49lambda$485841417;
    public static final ComposableLambda lambda$1196673478;
    public static final ComposableLambda lambda$1983971494;
    public static final ComposableLambda lambda$973065040;

    static {
        final int i = 0;
        ComposableLambdaKt.composableLambdaInstance(-1365015543, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2 = i;
                Unit unit = Unit.INSTANCE;
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (!composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1365015543.<anonymous> (EditTile.kt:230)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        int iIntValue2 = ((Integer) obj).intValue();
                        Composer composer2 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if ((iIntValue3 & 6) == 0) {
                            iIntValue3 |= composer2.changed(iIntValue2) ? 4 : 2;
                        }
                        if (!composer2.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2137145664.<anonymous> (EditTile.kt:642)");
                            }
                            ComposableSingletons$EditTileKt$$ExternalSyntheticLambda9 composableSingletons$EditTileKt$$ExternalSyntheticLambda9 = new ComposableSingletons$EditTileKt$$ExternalSyntheticLambda9();
                            composableSingletons$EditTileKt$$ExternalSyntheticLambda9.f$0 = iIntValue2;
                            VarHandle.storeStoreFence();
                            EditTileKt.EditGridHeader(null, ComposableLambdaKt.rememberComposableLambda(-622909886, true, composableSingletons$EditTileKt$$ExternalSyntheticLambda9, composer2, 54), composer2, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (!composer3.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$973065040.<anonymous> (EditTile.kt:788)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer3, R.string.roamingText0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer3.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.labelLarge, composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i2 = 0;
        f48lambda$2117371898 = ComposableLambdaKt.composableLambdaInstance(-2117371898, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i3 = i2;
                Unit unit = Unit.INSTANCE;
                switch (i3) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2117371898.<anonymous> (EditTile.kt:240)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer, com.android.wm.shell.R.string.qs_edit_tiles);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(24), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, typography.titleLargeEmphasized, composer, 48, 24960, 110588);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1983971494.<anonymous> (EditTile.kt:257)");
                            }
                            IconKt.m270Iconww6aTOc(ArrowBackKt.getArrowBack(), StringResources_androidKt.stringResource(composer2, R.string.action_mode_done), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (!composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1928287428.<anonymous> (EditTile.kt:331)");
                            }
                            ImageVector imageVectorBuild = MoreVertKt._MoreVert;
                            if (imageVectorBuild == null) {
                                float f = 24;
                                ImageVector.Builder builder = new ImageVector.Builder("MoreVert", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
                                EmptyList emptyList = VectorKt.EmptyPath;
                                PathBuilder pathBuilder = new PathBuilder();
                                pathBuilder.moveTo(480.0f, 800.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 640.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 800.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 560.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 400.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 560.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 320.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 160.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 320.0f);
                                pathBuilder.close();
                                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild = builder.build();
                                MoreVertKt._MoreVert = imageVectorBuild;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild, StringResources_androidKt.stringResource(composer3, com.android.wm.shell.R.string.qs_edit_menu_content_description), (Modifier) null, 0L, composer3, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj;
                        int iIntValue4 = ((Integer) obj2).intValue();
                        if (!composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                            composer4.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-485841417.<anonymous> (EditTile.kt:437)");
                            }
                            ImageVector imageVectorBuild2 = UndoKt._Undo;
                            if (imageVectorBuild2 == null) {
                                float f2 = 24;
                                ImageVector.Builder builder2 = new ImageVector.Builder("Undo", Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor2 = new SolidColor(Color.Black);
                                EmptyList emptyList2 = VectorKt.EmptyPath;
                                PathBuilder pathBuilder2 = new PathBuilder();
                                pathBuilder2.moveTo(320.0f, 760.0f);
                                pathBuilder2.quadTo(303.0f, 760.0f, 291.5f, 748.5f);
                                pathBuilder2.quadTo(280.0f, 737.0f, 280.0f, 720.0f);
                                pathBuilder2.quadTo(280.0f, 703.0f, 291.5f, 691.5f);
                                pathBuilder2.quadTo(303.0f, 680.0f, 320.0f, 680.0f);
                                pathBuilder2.lineTo(564.0f, 680.0f);
                                pathBuilder2.quadTo(627.0f, 680.0f, 673.5f, 640.0f);
                                pathBuilder2.quadTo(720.0f, 600.0f, 720.0f, 540.0f);
                                pathBuilder2.quadTo(720.0f, 480.0f, 673.5f, 440.0f);
                                pathBuilder2.quadTo(627.0f, 400.0f, 564.0f, 400.0f);
                                pathBuilder2.lineTo(312.0f, 400.0f);
                                pathBuilder2.lineTo(388.0f, 476.0f);
                                pathBuilder2.quadTo(399.0f, 487.0f, 399.0f, 504.0f);
                                pathBuilder2.quadTo(399.0f, 521.0f, 388.0f, 532.0f);
                                pathBuilder2.quadTo(377.0f, 543.0f, 360.0f, 543.0f);
                                pathBuilder2.quadTo(343.0f, 543.0f, 332.0f, 532.0f);
                                pathBuilder2.lineTo(188.0f, 388.0f);
                                pathBuilder2.quadTo(182.0f, 382.0f, 179.5f, 375.0f);
                                pathBuilder2.quadTo(177.0f, 368.0f, 177.0f, 360.0f);
                                pathBuilder2.quadTo(177.0f, 352.0f, 179.5f, 345.0f);
                                pathBuilder2.quadTo(182.0f, 338.0f, 188.0f, 332.0f);
                                pathBuilder2.lineTo(332.0f, 188.0f);
                                pathBuilder2.quadTo(343.0f, 177.0f, 360.0f, 177.0f);
                                pathBuilder2.quadTo(377.0f, 177.0f, 388.0f, 188.0f);
                                pathBuilder2.quadTo(399.0f, 199.0f, 399.0f, 216.0f);
                                pathBuilder2.quadTo(399.0f, 233.0f, 388.0f, 244.0f);
                                pathBuilder2.lineTo(312.0f, 320.0f);
                                pathBuilder2.lineTo(564.0f, 320.0f);
                                pathBuilder2.quadTo(661.0f, 320.0f, 730.5f, 383.0f);
                                pathBuilder2.quadTo(800.0f, 446.0f, 800.0f, 540.0f);
                                pathBuilder2.quadTo(800.0f, 634.0f, 730.5f, 697.0f);
                                pathBuilder2.quadTo(661.0f, 760.0f, 564.0f, 760.0f);
                                pathBuilder2.lineTo(320.0f, 760.0f);
                                pathBuilder2.close();
                                builder2.m514addPathoIyEayM(pathBuilder2._nodes, 0, "", solidColor2, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild2 = builder2.build();
                                UndoKt._Undo = imageVectorBuild2;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild2, StringResources_androidKt.stringResource(composer4, 17042048), (Modifier) null, 0L, composer4, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i3 = 1;
        lambda$1983971494 = ComposableLambdaKt.composableLambdaInstance(1983971494, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i32 = i3;
                Unit unit = Unit.INSTANCE;
                switch (i32) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2117371898.<anonymous> (EditTile.kt:240)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer, com.android.wm.shell.R.string.qs_edit_tiles);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(24), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, typography.titleLargeEmphasized, composer, 48, 24960, 110588);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1983971494.<anonymous> (EditTile.kt:257)");
                            }
                            IconKt.m270Iconww6aTOc(ArrowBackKt.getArrowBack(), StringResources_androidKt.stringResource(composer2, R.string.action_mode_done), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (!composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1928287428.<anonymous> (EditTile.kt:331)");
                            }
                            ImageVector imageVectorBuild = MoreVertKt._MoreVert;
                            if (imageVectorBuild == null) {
                                float f = 24;
                                ImageVector.Builder builder = new ImageVector.Builder("MoreVert", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
                                EmptyList emptyList = VectorKt.EmptyPath;
                                PathBuilder pathBuilder = new PathBuilder();
                                pathBuilder.moveTo(480.0f, 800.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 640.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 800.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 560.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 400.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 560.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 320.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 160.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 320.0f);
                                pathBuilder.close();
                                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild = builder.build();
                                MoreVertKt._MoreVert = imageVectorBuild;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild, StringResources_androidKt.stringResource(composer3, com.android.wm.shell.R.string.qs_edit_menu_content_description), (Modifier) null, 0L, composer3, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj;
                        int iIntValue4 = ((Integer) obj2).intValue();
                        if (!composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                            composer4.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-485841417.<anonymous> (EditTile.kt:437)");
                            }
                            ImageVector imageVectorBuild2 = UndoKt._Undo;
                            if (imageVectorBuild2 == null) {
                                float f2 = 24;
                                ImageVector.Builder builder2 = new ImageVector.Builder("Undo", Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor2 = new SolidColor(Color.Black);
                                EmptyList emptyList2 = VectorKt.EmptyPath;
                                PathBuilder pathBuilder2 = new PathBuilder();
                                pathBuilder2.moveTo(320.0f, 760.0f);
                                pathBuilder2.quadTo(303.0f, 760.0f, 291.5f, 748.5f);
                                pathBuilder2.quadTo(280.0f, 737.0f, 280.0f, 720.0f);
                                pathBuilder2.quadTo(280.0f, 703.0f, 291.5f, 691.5f);
                                pathBuilder2.quadTo(303.0f, 680.0f, 320.0f, 680.0f);
                                pathBuilder2.lineTo(564.0f, 680.0f);
                                pathBuilder2.quadTo(627.0f, 680.0f, 673.5f, 640.0f);
                                pathBuilder2.quadTo(720.0f, 600.0f, 720.0f, 540.0f);
                                pathBuilder2.quadTo(720.0f, 480.0f, 673.5f, 440.0f);
                                pathBuilder2.quadTo(627.0f, 400.0f, 564.0f, 400.0f);
                                pathBuilder2.lineTo(312.0f, 400.0f);
                                pathBuilder2.lineTo(388.0f, 476.0f);
                                pathBuilder2.quadTo(399.0f, 487.0f, 399.0f, 504.0f);
                                pathBuilder2.quadTo(399.0f, 521.0f, 388.0f, 532.0f);
                                pathBuilder2.quadTo(377.0f, 543.0f, 360.0f, 543.0f);
                                pathBuilder2.quadTo(343.0f, 543.0f, 332.0f, 532.0f);
                                pathBuilder2.lineTo(188.0f, 388.0f);
                                pathBuilder2.quadTo(182.0f, 382.0f, 179.5f, 375.0f);
                                pathBuilder2.quadTo(177.0f, 368.0f, 177.0f, 360.0f);
                                pathBuilder2.quadTo(177.0f, 352.0f, 179.5f, 345.0f);
                                pathBuilder2.quadTo(182.0f, 338.0f, 188.0f, 332.0f);
                                pathBuilder2.lineTo(332.0f, 188.0f);
                                pathBuilder2.quadTo(343.0f, 177.0f, 360.0f, 177.0f);
                                pathBuilder2.quadTo(377.0f, 177.0f, 388.0f, 188.0f);
                                pathBuilder2.quadTo(399.0f, 199.0f, 399.0f, 216.0f);
                                pathBuilder2.quadTo(399.0f, 233.0f, 388.0f, 244.0f);
                                pathBuilder2.lineTo(312.0f, 320.0f);
                                pathBuilder2.lineTo(564.0f, 320.0f);
                                pathBuilder2.quadTo(661.0f, 320.0f, 730.5f, 383.0f);
                                pathBuilder2.quadTo(800.0f, 446.0f, 800.0f, 540.0f);
                                pathBuilder2.quadTo(800.0f, 634.0f, 730.5f, 697.0f);
                                pathBuilder2.quadTo(661.0f, 760.0f, 564.0f, 760.0f);
                                pathBuilder2.lineTo(320.0f, 760.0f);
                                pathBuilder2.close();
                                builder2.m514addPathoIyEayM(pathBuilder2._nodes, 0, "", solidColor2, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild2 = builder2.build();
                                UndoKt._Undo = imageVectorBuild2;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild2, StringResources_androidKt.stringResource(composer4, 17042048), (Modifier) null, 0L, composer4, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i4 = 2;
        f47lambda$1928287428 = ComposableLambdaKt.composableLambdaInstance(-1928287428, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i32 = i4;
                Unit unit = Unit.INSTANCE;
                switch (i32) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2117371898.<anonymous> (EditTile.kt:240)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer, com.android.wm.shell.R.string.qs_edit_tiles);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(24), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, typography.titleLargeEmphasized, composer, 48, 24960, 110588);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1983971494.<anonymous> (EditTile.kt:257)");
                            }
                            IconKt.m270Iconww6aTOc(ArrowBackKt.getArrowBack(), StringResources_androidKt.stringResource(composer2, R.string.action_mode_done), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (!composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1928287428.<anonymous> (EditTile.kt:331)");
                            }
                            ImageVector imageVectorBuild = MoreVertKt._MoreVert;
                            if (imageVectorBuild == null) {
                                float f = 24;
                                ImageVector.Builder builder = new ImageVector.Builder("MoreVert", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
                                EmptyList emptyList = VectorKt.EmptyPath;
                                PathBuilder pathBuilder = new PathBuilder();
                                pathBuilder.moveTo(480.0f, 800.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 640.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 800.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 560.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 400.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 560.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 320.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 160.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 320.0f);
                                pathBuilder.close();
                                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild = builder.build();
                                MoreVertKt._MoreVert = imageVectorBuild;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild, StringResources_androidKt.stringResource(composer3, com.android.wm.shell.R.string.qs_edit_menu_content_description), (Modifier) null, 0L, composer3, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj;
                        int iIntValue4 = ((Integer) obj2).intValue();
                        if (!composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                            composer4.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-485841417.<anonymous> (EditTile.kt:437)");
                            }
                            ImageVector imageVectorBuild2 = UndoKt._Undo;
                            if (imageVectorBuild2 == null) {
                                float f2 = 24;
                                ImageVector.Builder builder2 = new ImageVector.Builder("Undo", Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor2 = new SolidColor(Color.Black);
                                EmptyList emptyList2 = VectorKt.EmptyPath;
                                PathBuilder pathBuilder2 = new PathBuilder();
                                pathBuilder2.moveTo(320.0f, 760.0f);
                                pathBuilder2.quadTo(303.0f, 760.0f, 291.5f, 748.5f);
                                pathBuilder2.quadTo(280.0f, 737.0f, 280.0f, 720.0f);
                                pathBuilder2.quadTo(280.0f, 703.0f, 291.5f, 691.5f);
                                pathBuilder2.quadTo(303.0f, 680.0f, 320.0f, 680.0f);
                                pathBuilder2.lineTo(564.0f, 680.0f);
                                pathBuilder2.quadTo(627.0f, 680.0f, 673.5f, 640.0f);
                                pathBuilder2.quadTo(720.0f, 600.0f, 720.0f, 540.0f);
                                pathBuilder2.quadTo(720.0f, 480.0f, 673.5f, 440.0f);
                                pathBuilder2.quadTo(627.0f, 400.0f, 564.0f, 400.0f);
                                pathBuilder2.lineTo(312.0f, 400.0f);
                                pathBuilder2.lineTo(388.0f, 476.0f);
                                pathBuilder2.quadTo(399.0f, 487.0f, 399.0f, 504.0f);
                                pathBuilder2.quadTo(399.0f, 521.0f, 388.0f, 532.0f);
                                pathBuilder2.quadTo(377.0f, 543.0f, 360.0f, 543.0f);
                                pathBuilder2.quadTo(343.0f, 543.0f, 332.0f, 532.0f);
                                pathBuilder2.lineTo(188.0f, 388.0f);
                                pathBuilder2.quadTo(182.0f, 382.0f, 179.5f, 375.0f);
                                pathBuilder2.quadTo(177.0f, 368.0f, 177.0f, 360.0f);
                                pathBuilder2.quadTo(177.0f, 352.0f, 179.5f, 345.0f);
                                pathBuilder2.quadTo(182.0f, 338.0f, 188.0f, 332.0f);
                                pathBuilder2.lineTo(332.0f, 188.0f);
                                pathBuilder2.quadTo(343.0f, 177.0f, 360.0f, 177.0f);
                                pathBuilder2.quadTo(377.0f, 177.0f, 388.0f, 188.0f);
                                pathBuilder2.quadTo(399.0f, 199.0f, 399.0f, 216.0f);
                                pathBuilder2.quadTo(399.0f, 233.0f, 388.0f, 244.0f);
                                pathBuilder2.lineTo(312.0f, 320.0f);
                                pathBuilder2.lineTo(564.0f, 320.0f);
                                pathBuilder2.quadTo(661.0f, 320.0f, 730.5f, 383.0f);
                                pathBuilder2.quadTo(800.0f, 446.0f, 800.0f, 540.0f);
                                pathBuilder2.quadTo(800.0f, 634.0f, 730.5f, 697.0f);
                                pathBuilder2.quadTo(661.0f, 760.0f, 564.0f, 760.0f);
                                pathBuilder2.lineTo(320.0f, 760.0f);
                                pathBuilder2.close();
                                builder2.m514addPathoIyEayM(pathBuilder2._nodes, 0, "", solidColor2, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild2 = builder2.build();
                                UndoKt._Undo = imageVectorBuild2;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild2, StringResources_androidKt.stringResource(composer4, 17042048), (Modifier) null, 0L, composer4, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i5 = 3;
        f49lambda$485841417 = ComposableLambdaKt.composableLambdaInstance(-485841417, false, new Function2() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i32 = i5;
                Unit unit = Unit.INSTANCE;
                switch (i32) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2117371898.<anonymous> (EditTile.kt:240)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer, com.android.wm.shell.R.string.qs_edit_tiles);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(24), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, 0L, null, 0L, 2, false, 2, 0, typography.titleLargeEmphasized, composer, 48, 24960, 110588);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$1983971494.<anonymous> (EditTile.kt:257)");
                            }
                            IconKt.m270Iconww6aTOc(ArrowBackKt.getArrowBack(), StringResources_androidKt.stringResource(composer2, R.string.action_mode_done), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 2:
                        Composer composer3 = (Composer) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (!composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1928287428.<anonymous> (EditTile.kt:331)");
                            }
                            ImageVector imageVectorBuild = MoreVertKt._MoreVert;
                            if (imageVectorBuild == null) {
                                float f = 24;
                                ImageVector.Builder builder = new ImageVector.Builder("MoreVert", Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor = new SolidColor(ColorKt.Color(4293454573L));
                                EmptyList emptyList = VectorKt.EmptyPath;
                                PathBuilder pathBuilder = new PathBuilder();
                                pathBuilder.moveTo(480.0f, 800.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 640.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 720.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 800.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 560.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 400.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 480.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 560.0f);
                                pathBuilder.close();
                                pathBuilder.moveTo(480.0f, 320.0f);
                                pathBuilder.quadToRelative(-33.0f, 0.0f, -56.5f, -23.5f);
                                pathBuilder.reflectiveQuadTo(400.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, -33.0f, 23.5f, -56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 160.0f);
                                pathBuilder.quadToRelative(33.0f, 0.0f, 56.5f, 23.5f);
                                pathBuilder.reflectiveQuadTo(560.0f, 240.0f);
                                pathBuilder.quadToRelative(0.0f, 33.0f, -23.5f, 56.5f);
                                pathBuilder.reflectiveQuadTo(480.0f, 320.0f);
                                pathBuilder.close();
                                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild = builder.build();
                                MoreVertKt._MoreVert = imageVectorBuild;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild, StringResources_androidKt.stringResource(composer3, com.android.wm.shell.R.string.qs_edit_menu_content_description), (Modifier) null, 0L, composer3, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer4 = (Composer) obj;
                        int iIntValue4 = ((Integer) obj2).intValue();
                        if (!composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                            composer4.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-485841417.<anonymous> (EditTile.kt:437)");
                            }
                            ImageVector imageVectorBuild2 = UndoKt._Undo;
                            if (imageVectorBuild2 == null) {
                                float f2 = 24;
                                ImageVector.Builder builder2 = new ImageVector.Builder("Undo", Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), 960.0f, 960.0f, 0L, 0, true, 96);
                                SolidColor solidColor2 = new SolidColor(Color.Black);
                                EmptyList emptyList2 = VectorKt.EmptyPath;
                                PathBuilder pathBuilder2 = new PathBuilder();
                                pathBuilder2.moveTo(320.0f, 760.0f);
                                pathBuilder2.quadTo(303.0f, 760.0f, 291.5f, 748.5f);
                                pathBuilder2.quadTo(280.0f, 737.0f, 280.0f, 720.0f);
                                pathBuilder2.quadTo(280.0f, 703.0f, 291.5f, 691.5f);
                                pathBuilder2.quadTo(303.0f, 680.0f, 320.0f, 680.0f);
                                pathBuilder2.lineTo(564.0f, 680.0f);
                                pathBuilder2.quadTo(627.0f, 680.0f, 673.5f, 640.0f);
                                pathBuilder2.quadTo(720.0f, 600.0f, 720.0f, 540.0f);
                                pathBuilder2.quadTo(720.0f, 480.0f, 673.5f, 440.0f);
                                pathBuilder2.quadTo(627.0f, 400.0f, 564.0f, 400.0f);
                                pathBuilder2.lineTo(312.0f, 400.0f);
                                pathBuilder2.lineTo(388.0f, 476.0f);
                                pathBuilder2.quadTo(399.0f, 487.0f, 399.0f, 504.0f);
                                pathBuilder2.quadTo(399.0f, 521.0f, 388.0f, 532.0f);
                                pathBuilder2.quadTo(377.0f, 543.0f, 360.0f, 543.0f);
                                pathBuilder2.quadTo(343.0f, 543.0f, 332.0f, 532.0f);
                                pathBuilder2.lineTo(188.0f, 388.0f);
                                pathBuilder2.quadTo(182.0f, 382.0f, 179.5f, 375.0f);
                                pathBuilder2.quadTo(177.0f, 368.0f, 177.0f, 360.0f);
                                pathBuilder2.quadTo(177.0f, 352.0f, 179.5f, 345.0f);
                                pathBuilder2.quadTo(182.0f, 338.0f, 188.0f, 332.0f);
                                pathBuilder2.lineTo(332.0f, 188.0f);
                                pathBuilder2.quadTo(343.0f, 177.0f, 360.0f, 177.0f);
                                pathBuilder2.quadTo(377.0f, 177.0f, 388.0f, 188.0f);
                                pathBuilder2.quadTo(399.0f, 199.0f, 399.0f, 216.0f);
                                pathBuilder2.quadTo(399.0f, 233.0f, 388.0f, 244.0f);
                                pathBuilder2.lineTo(312.0f, 320.0f);
                                pathBuilder2.lineTo(564.0f, 320.0f);
                                pathBuilder2.quadTo(661.0f, 320.0f, 730.5f, 383.0f);
                                pathBuilder2.quadTo(800.0f, 446.0f, 800.0f, 540.0f);
                                pathBuilder2.quadTo(800.0f, 634.0f, 730.5f, 697.0f);
                                pathBuilder2.quadTo(661.0f, 760.0f, 564.0f, 760.0f);
                                pathBuilder2.lineTo(320.0f, 760.0f);
                                pathBuilder2.close();
                                builder2.m514addPathoIyEayM(pathBuilder2._nodes, 0, "", solidColor2, 1.0f, null, 1.0f, 0.0f, 0, 0, 4.0f, 0.0f, 1.0f, 0.0f);
                                imageVectorBuild2 = builder2.build();
                                UndoKt._Undo = imageVectorBuild2;
                            }
                            IconKt.m270Iconww6aTOc(imageVectorBuild2, StringResources_androidKt.stringResource(composer4, 17042048), (Modifier) null, 0L, composer4, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        lambda$1196673478 = ComposableLambdaKt.composableLambdaInstance(1196673478, false, new ComposableSingletons$EditTileKt$$ExternalSyntheticLambda5());
        final int i6 = 1;
        ComposableLambdaKt.composableLambdaInstance(-2137145664, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i22 = i6;
                Unit unit = Unit.INSTANCE;
                switch (i22) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (!composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1365015543.<anonymous> (EditTile.kt:230)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        int iIntValue2 = ((Integer) obj).intValue();
                        Composer composer2 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if ((iIntValue3 & 6) == 0) {
                            iIntValue3 |= composer2.changed(iIntValue2) ? 4 : 2;
                        }
                        if (!composer2.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2137145664.<anonymous> (EditTile.kt:642)");
                            }
                            ComposableSingletons$EditTileKt$$ExternalSyntheticLambda9 composableSingletons$EditTileKt$$ExternalSyntheticLambda9 = new ComposableSingletons$EditTileKt$$ExternalSyntheticLambda9();
                            composableSingletons$EditTileKt$$ExternalSyntheticLambda9.f$0 = iIntValue2;
                            VarHandle.storeStoreFence();
                            EditTileKt.EditGridHeader(null, ComposableLambdaKt.rememberComposableLambda(-622909886, true, composableSingletons$EditTileKt$$ExternalSyntheticLambda9, composer2, 54), composer2, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (!composer3.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$973065040.<anonymous> (EditTile.kt:788)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer3, R.string.roamingText0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer3.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.labelLarge, composer3, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                }
                return unit;
            }
        });
        final int i7 = 2;
        lambda$973065040 = ComposableLambdaKt.composableLambdaInstance(973065040, false, new Function3() { // from class: com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i22 = i7;
                Unit unit = Unit.INSTANCE;
                switch (i22) {
                    case 0:
                        Composer composer = (Composer) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        if (!composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                            composer.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-1365015543.<anonymous> (EditTile.kt:230)");
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    case 1:
                        int iIntValue2 = ((Integer) obj).intValue();
                        Composer composer2 = (Composer) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        if ((iIntValue3 & 6) == 0) {
                            iIntValue3 |= composer2.changed(iIntValue2) ? 4 : 2;
                        }
                        if (!composer2.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                            composer2.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$-2137145664.<anonymous> (EditTile.kt:642)");
                            }
                            ComposableSingletons$EditTileKt$$ExternalSyntheticLambda9 composableSingletons$EditTileKt$$ExternalSyntheticLambda9 = new ComposableSingletons$EditTileKt$$ExternalSyntheticLambda9();
                            composableSingletons$EditTileKt$$ExternalSyntheticLambda9.f$0 = iIntValue2;
                            VarHandle.storeStoreFence();
                            EditTileKt.EditGridHeader(null, ComposableLambdaKt.rememberComposableLambda(-622909886, true, composableSingletons$EditTileKt$$ExternalSyntheticLambda9, composer2, 54), composer2, 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                        break;
                    default:
                        Composer composer3 = (Composer) obj2;
                        int iIntValue4 = ((Integer) obj3).intValue();
                        if (!composer3.shouldExecute((iIntValue4 & 17) != 16, iIntValue4 & 1)) {
                            composer3.skipToGroupEnd();
                        } else {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.ComposableSingletons$EditTileKt.lambda$973065040.<anonymous> (EditTile.kt:788)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(composer3, R.string.roamingText0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                            }
                            Typography typography = (Typography) composer3.consume(TypographyKt.LocalTypography);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.labelLarge, composer3, 0, 0, 131070);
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
