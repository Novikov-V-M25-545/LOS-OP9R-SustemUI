package com.android.systemui.communal.ui.compose;

import android.view.IWindowManager;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.util.DensityUtils;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposableSingletons$CommunalHubKt$$ExternalSyntheticLambda6 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ComposableSingletons$CommunalHubKt.lambda$-1962818462.<anonymous> (CommunalHub.kt:1727)");
            }
            ImageVector imageVectorBuild = EditKt._edit;
            if (imageVectorBuild == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Outlined.Edit", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                EmptyList emptyList = VectorKt.EmptyPath;
                SolidColor solidColor = new SolidColor(Color.Black);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.moveTo(14.06f, 9.02f);
                pathBuilder.lineToRelative(0.92f, 0.92f);
                pathBuilder.lineTo(5.92f, 19.0f);
                pathBuilder.lineTo(5.0f, 19.0f);
                pathBuilder.verticalLineToRelative(-0.92f);
                pathBuilder.lineToRelative(9.06f, -9.06f);
                pathBuilder.moveTo(17.66f, 3.0f);
                pathBuilder.curveToRelative(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
                pathBuilder.lineToRelative(-1.83f, 1.83f);
                pathBuilder.lineToRelative(3.75f, 3.75f);
                pathBuilder.lineToRelative(1.83f, -1.83f);
                pathBuilder.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                pathBuilder.lineToRelative(-2.34f, -2.34f);
                pathBuilder.curveToRelative(-0.2f, -0.2f, -0.45f, -0.29f, -0.71f, -0.29f);
                pathBuilder.close();
                pathBuilder.moveTo(14.06f, 6.19f);
                pathBuilder.lineTo(3.0f, 17.25f);
                pathBuilder.lineTo(3.0f, 21.0f);
                pathBuilder.horizontalLineToRelative(3.75f);
                pathBuilder.lineTo(17.81f, 9.94f);
                pathBuilder.lineToRelative(-3.75f, -3.75f);
                pathBuilder.close();
                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                EditKt._edit = imageVectorBuild;
            }
            String strStringResource = StringResources_androidKt.stringResource(composer, R.string.edit_widget);
            Modifier.Companion companion = Modifier.Companion;
            IWindowManager iWindowManager = DensityUtils.windowManagerService;
            IconKt.m270Iconww6aTOc(imageVectorBuild, strStringResource, PaddingKt.m124padding3ABfNKs(companion, DensityUtils.Companion.m960getAdjustedDpu2uoSUM(12)), 0L, composer, 0, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
