package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.pager.DefaultPagerState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda53 implements Function3 {
    public /* synthetic */ OffsetOverscrollEffect f$0;
    public /* synthetic */ DefaultPagerState f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ MediaViewModel f$3;
    public /* synthetic */ MediaPresentationStyle f$4;
    public /* synthetic */ RoundedCornerShape f$5;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$0;
        DefaultPagerState defaultPagerState = this.f$1;
        boolean z = this.f$2;
        MediaViewModel mediaViewModel = this.f$3;
        MediaPresentationStyle mediaPresentationStyle = this.f$4;
        RoundedCornerShape roundedCornerShape = this.f$5;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardCarouselContent.<anonymous>.<anonymous> (Media.kt:308)");
            }
            MediaKt.CardCarouselContent$lambda$20$PagerContent(defaultPagerState, z, mediaViewModel, mediaPresentationStyle, roundedCornerShape, offsetOverscrollEffect, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
