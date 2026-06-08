package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformButtonsKt;
import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda25 implements Function3 {
    public /* synthetic */ MediaPlayPauseActionViewModel f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ long f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        State state = this.f$3;
        long j3 = this.f$4;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.PlayPauseAction.<anonymous> (Media.kt:1291)");
            }
            Function0 function0 = mediaPlayPauseActionViewModel.onClick;
            if (function0 == null) {
                composer.startReplaceGroup(541233397);
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new AnimatedDialog$$ExternalSyntheticLambda4();
                    composer.updateRememberedValue(objRememberedValue);
                }
                function0 = (Function0) objRememberedValue;
            } else {
                composer.startReplaceGroup(-813825502);
            }
            composer.endReplaceGroup();
            boolean z = mediaPlayPauseActionViewModel.onClick != null;
            ButtonColors buttonColorsM249buttonColorsro_MJ88 = ButtonDefaults.m249buttonColorsro_MJ88(j, 0L, composer, 14);
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(((Dp) state.getValue()).value);
            Modifier modifierM140size6HolHcs = SizeKt.m140size6HolHcs(Modifier.Companion, j2);
            MediaKt$$ExternalSyntheticLambda34 mediaKt$$ExternalSyntheticLambda34 = new MediaKt$$ExternalSyntheticLambda34();
            mediaKt$$ExternalSyntheticLambda34.f$0 = mediaPlayPauseActionViewModel;
            mediaKt$$ExternalSyntheticLambda34.f$1 = j3;
            VarHandle.storeStoreFence();
            PlatformButtonsKt.PlatformButton(function0, modifierM140size6HolHcs, z, buttonColorsM249buttonColorsro_MJ88, null, roundedCornerShapeM181RoundedCornerShape0680j_4, ComposableLambdaKt.rememberComposableLambda(493580811, true, mediaKt$$ExternalSyntheticLambda34, composer, 54), composer, 1572912, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
