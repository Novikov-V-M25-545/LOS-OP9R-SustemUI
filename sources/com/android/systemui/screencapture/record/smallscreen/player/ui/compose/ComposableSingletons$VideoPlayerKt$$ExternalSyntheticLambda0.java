package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ComposableSingletons$VideoPlayerKt$$ExternalSyntheticLambda0 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        BoxScope boxScope = (BoxScope) obj;
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = (VideoPlayerControlsViewModel) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.player.ui.compose.ComposableSingletons$VideoPlayerKt.lambda$1337071111.<anonymous> (VideoPlayer.kt:42)");
        }
        Modifier.Companion companion = Modifier.Companion;
        Alignment.Companion.getClass();
        DefaultVideoPlayerControlsKt.m2553DefaultVideoPlayerControlseaDK9VM(videoPlayerControlsViewModel, boxScope.align(companion, Alignment.Companion.BottomCenter), 0L, 0L, composer, (iIntValue >> 3) & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
