package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.animation.Expandable;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda66 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Expandable f$0;
    public /* synthetic */ MediaViewModel$cards$2$1$1 f$1;
    public /* synthetic */ MediaKt$rememberAnimatedColorScheme$1$1 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Expandable expandable = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.f$1;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$1 = this.f$2;
                ContentScope contentScope = (ContentScope) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changed(contentScope) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:366)");
                    }
                    MediaKt.CardForeground((iIntValue & 14) | 221184, composer, null, contentScope, expandable, mediaKt$rememberAnimatedColorScheme$1$1, mediaViewModel$cards$2$1$1, true, false);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                Expandable expandable2 = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$12 = this.f$1;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$12 = this.f$2;
                ContentScope contentScope2 = (ContentScope) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changed(contentScope2) ? 4 : 2;
                }
                if (composer2.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:376)");
                    }
                    MediaKt.CardForeground((iIntValue2 & 14) | 221184, composer2, null, contentScope2, expandable2, mediaKt$rememberAnimatedColorScheme$1$12, mediaViewModel$cards$2$1$12, true, true);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                Expandable expandable3 = this.f$0;
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$13 = this.f$1;
                MediaKt$rememberAnimatedColorScheme$1$1 mediaKt$rememberAnimatedColorScheme$1$13 = this.f$2;
                ContentScope contentScope3 = (ContentScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(contentScope3) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Card.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Media.kt:386)");
                    }
                    MediaKt.CardForeground((iIntValue3 & 14) | 221184, composer3, null, contentScope3, expandable3, mediaKt$rememberAnimatedColorScheme$1$13, mediaViewModel$cards$2$1$13, false, false);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
