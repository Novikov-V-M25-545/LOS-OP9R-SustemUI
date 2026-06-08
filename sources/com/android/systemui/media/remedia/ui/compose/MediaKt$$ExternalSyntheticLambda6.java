package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda6 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ MediaKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                MediaSecondaryActionViewModel mediaSecondaryActionViewModel = (MediaSecondaryActionViewModel) this.f$0;
                long j = this.f$1;
                String str = this.f$2;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (!composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.SecondaryAction.<anonymous> (Media.kt:1349)");
                    }
                    MediaKt.m2335SecondaryActionContentsW7UJKQ(mediaSecondaryActionViewModel, j, str, null, composer, 0, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                String str2 = this.f$2;
                String str3 = (String) this.f$0;
                long j2 = this.f$1;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (!composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.Metadata.<anonymous> (Media.kt:1167)");
                    }
                    Pair pair = new Pair(str2, str3);
                    MediaKt$$ExternalSyntheticLambda28 mediaKt$$ExternalSyntheticLambda28 = new MediaKt$$ExternalSyntheticLambda28();
                    mediaKt$$ExternalSyntheticLambda28.f$0 = j2;
                    VarHandle.storeStoreFence();
                    CrossfadeKt.Crossfade(pair, (Modifier) null, (FiniteAnimationSpec) null, "Labels.crossfade", ComposableLambdaKt.rememberComposableLambda(-1066721157, true, mediaKt$$ExternalSyntheticLambda28, composer2, 54), composer2, 27648, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
