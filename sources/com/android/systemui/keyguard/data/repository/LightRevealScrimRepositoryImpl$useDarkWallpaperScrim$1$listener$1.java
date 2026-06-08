package com.android.systemui.keyguard.data.repository;

import com.android.internal.colorextraction.ColorExtractor;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LightRevealScrimRepositoryImpl$useDarkWallpaperScrim$1$listener$1 implements ColorExtractor.OnColorsChangedListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ LightRevealScrimRepositoryImpl this$0;

    public final void onColorsChanged(ColorExtractor colorExtractor, int i) {
        LightRevealScrimRepositoryImpl$useDarkWallpaperScrim$1.invokeSuspend$sendLuminanceUpdate(this.this$0, this.$$this$callbackFlow);
    }
}
