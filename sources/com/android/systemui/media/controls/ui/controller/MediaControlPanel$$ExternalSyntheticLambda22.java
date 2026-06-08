package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.shared.model.MediaButton;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda22 implements Consumer {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ MediaButton f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaButton mediaButton = this.f$1;
        Integer num = (Integer) obj;
        mediaControlPanel.getClass();
        mediaControlPanel.setSemanticButtonVisibleAndAlpha(num.intValue(), mediaButton.getActionById(num.intValue()), mediaButton);
    }
}
