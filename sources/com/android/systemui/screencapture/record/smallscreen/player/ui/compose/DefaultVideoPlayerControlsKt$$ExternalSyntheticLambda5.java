package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ VideoPlayerControlsViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.f$0;
        Modifier modifier = this.f$1;
        long j = this.f$2;
        long j2 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        DefaultVideoPlayerControlsKt.m2553DefaultVideoPlayerControlseaDK9VM(videoPlayerControlsViewModel, modifier, j, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
