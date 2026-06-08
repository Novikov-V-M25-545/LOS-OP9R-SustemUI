package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VideoPlayer$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ VideoPlayer f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function4 f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        this.f$0.Content(this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(49));
        return Unit.INSTANCE;
    }
}
