package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda60 implements Function4 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaPresentationStyle f$1;
    public /* synthetic */ RoundedCornerShape f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MediaViewModel mediaViewModel = this.f$0;
        MediaPresentationStyle mediaPresentationStyle = this.f$1;
        RoundedCornerShape roundedCornerShape = this.f$2;
        int iIntValue = ((Integer) obj2).intValue();
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.CardCarouselContent.<anonymous>.PagerContent.<anonymous>.<anonymous> (Media.kt:273)");
        }
        MediaKt.Card((MediaViewModel$cards$2$1$1) ((List) mediaViewModel.cards$delegate.getValue()).get(iIntValue), mediaPresentationStyle, SysuiTestTagKt.sysuiResTag(ClipKt.clip(Modifier.Companion, roundedCornerShape), "qs_media_controls"), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
