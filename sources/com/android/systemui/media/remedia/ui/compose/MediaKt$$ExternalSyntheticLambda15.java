package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda15 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$1;
    public /* synthetic */ MediaKt$rememberAnimatedColorScheme$1$1 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ContentScope contentScope = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$1;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = this.f$2;
                Composer composer = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous> (Media.kt:623)");
                }
                MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = mediaViewModel$cards$2$1$1.playPauseAction;
                long jM2337getPrimary0d7_KjU = mediaKt$rememberAnimatedColorScheme$1$1.m2337getPrimary0d7_KjU();
                long j = ((Color) mediaKt$rememberAnimatedColorScheme$1$1.$animatedOnPrimary$delegate.getValue()).value;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new MediaKt$$ExternalSyntheticLambda20(2);
                    composer.updateRememberedValue(objRememberedValue);
                }
                MediaKt.m2333PlayPauseActionY0xEhic(contentScope, mediaPlayPauseActionViewModel, jM2337getPrimary0d7_KjU, j, (Function1) objRememberedValue, null, composer, 24576);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                ContentScope contentScope2 = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$12 = this.f$1;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = this.f$2;
                Composer composer2 = (Composer) obj2;
                ((Integer) obj3).getClass();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardForegroundContent.<anonymous>.<anonymous>.<anonymous> (Media.kt:702)");
                }
                MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel2 = mediaViewModel$cards$2$1$12.playPauseAction;
                long jM2337getPrimary0d7_KjU2 = mediaKt$rememberAnimatedColorScheme$1$12.m2337getPrimary0d7_KjU();
                long j2 = ((Color) mediaKt$rememberAnimatedColorScheme$1$12.$animatedOnPrimary$delegate.getValue()).value;
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new MediaKt$$ExternalSyntheticLambda20(1);
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                MediaKt.m2333PlayPauseActionY0xEhic(contentScope2, mediaPlayPauseActionViewModel2, jM2337getPrimary0d7_KjU2, j2, (Function1) objRememberedValue2, null, composer2, 24576);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
