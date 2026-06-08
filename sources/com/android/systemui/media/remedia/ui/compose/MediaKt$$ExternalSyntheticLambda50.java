package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda50 implements Function3 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaPresentationStyle f$1;
    public /* synthetic */ MediaUiBehavior f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaViewModel mediaViewModel = this.f$0;
        MediaPresentationStyle mediaPresentationStyle = this.f$1;
        MediaUiBehavior mediaUiBehavior = this.f$2;
        Function0 function0 = this.f$3;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardCarousel.<anonymous> (Media.kt:220)");
        }
        MediaKt.CardCarouselContent(mediaViewModel, mediaPresentationStyle, mediaUiBehavior, function0, null, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
