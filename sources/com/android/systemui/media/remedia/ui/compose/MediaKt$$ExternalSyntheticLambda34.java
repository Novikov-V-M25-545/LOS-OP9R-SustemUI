package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.Dp;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.ContentDescriptionKt;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.media.remedia.shared.model.MediaSessionState;
import com.android.systemui.media.remedia.ui.viewmodel.MediaPlayPauseActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda34 implements Function3 {
    public /* synthetic */ MediaPlayPauseActionViewModel f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String strLoad;
        MediaPlayPauseActionViewModel mediaPlayPauseActionViewModel = this.f$0;
        long j = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.media.remedia.ui.compose.PlayPauseAction.<anonymous>.<anonymous> (Media.kt:1298)");
            }
            MediaSessionState mediaSessionState = mediaPlayPauseActionViewModel.state;
            Icon.Loaded loaded = mediaPlayPauseActionViewModel.icon;
            if ((mediaSessionState instanceof MediaSessionState.Playing) || (mediaSessionState instanceof MediaSessionState.Paused)) {
                composer.startReplaceGroup(-1701908858);
                composer.startReplaceGroup(1884786107);
                Painter painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(loaded.drawable, composer);
                composer.endReplaceGroup();
                if (painterRememberDrawablePainter == null) {
                    composer.startReplaceGroup(-1701012804);
                } else {
                    composer.startReplaceGroup(-1701012803);
                    ContentDescription contentDescription = loaded.contentDescription;
                    if (contentDescription == null) {
                        composer.startReplaceGroup(-1091221038);
                        composer.endReplaceGroup();
                        strLoad = null;
                    } else {
                        composer.startReplaceGroup(1765914639);
                        strLoad = ContentDescriptionKt.load(contentDescription, composer);
                        composer.endReplaceGroup();
                    }
                    IconKt.m269Iconww6aTOc(painterRememberDrawablePainter, strLoad, SysuiTestTagKt.sysuiResTag(SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(24)), "actionPlayPause"), j, composer, 384, 0);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            } else {
                if (!(mediaSessionState instanceof MediaSessionState.Buffering)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 1884758888);
                }
                composer.startReplaceGroup(-1700577470);
                ProgressIndicatorKt.m281CircularProgressIndicator4lLiAd8(SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(24)), j, 0.0f, 0L, 0, 0.0f, composer, 6, 60);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
