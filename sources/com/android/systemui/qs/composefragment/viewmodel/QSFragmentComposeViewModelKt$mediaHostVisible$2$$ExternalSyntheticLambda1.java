package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.media.controls.ui.view.MediaHost;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MediaHost f$0;
    public /* synthetic */ QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaHost mediaHost = this.f$0;
        mediaHost.visibleChangedListeners.remove(this.f$1);
        return Unit.INSTANCE;
    }
}
