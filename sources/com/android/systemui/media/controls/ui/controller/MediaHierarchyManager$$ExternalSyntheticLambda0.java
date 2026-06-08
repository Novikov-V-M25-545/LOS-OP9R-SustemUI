package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.view.MediaHost;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaHierarchyManager$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaHierarchyManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        for (MediaHost mediaHost : this.f$0.mediaHosts) {
            if (mediaHost != null) {
                mediaHost.updateViewVisibility();
            }
        }
        return Unit.INSTANCE;
    }
}
