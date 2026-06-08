package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Density;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.ContentDescriptionKt;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Icon.Resource f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        String strLoad;
        Icon.Resource resource = this.f$0;
        long j = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.pipeline.shared.ui.composable.StackedMobileIcon.<anonymous>.<anonymous>.<anonymous> (StackedMobileIcon.kt:107)");
            }
            float fMo53toDpGaN1DYA = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo53toDpGaN1DYA(StackedMobileIconDimensions.IconHeightSp);
            float fMo53toDpGaN1DYA2 = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo53toDpGaN1DYA(StackedMobileIconDimensions.RatIndicatorPaddingSp);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(resource.resId, composer, 0);
            ContentDescription contentDescription = resource.contentDescription;
            if (contentDescription == null) {
                composer.startReplaceGroup(-585673197);
                composer.endReplaceGroup();
                strLoad = null;
            } else {
                composer.startReplaceGroup(1920769966);
                strLoad = ContentDescriptionKt.load(contentDescription, composer);
                composer.endReplaceGroup();
            }
            String str = strLoad;
            Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(SizeKt.m131height3ABfNKs(Modifier.Companion, fMo53toDpGaN1DYA), 0.0f, 0.0f, fMo53toDpGaN1DYA2, 0.0f, 11, null);
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
            blendModeColorFilter.color = j;
            blendModeColorFilter.blendMode = 5;
            VarHandle.storeStoreFence();
            ContentScale.Companion.getClass();
            ImageKt.Image(painterPainterResource, str, modifierM128paddingqDBjuR0$default, null, ContentScale.Companion.FillHeight, 0.0f, blendModeColorFilter, composer, 24576, 40);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
