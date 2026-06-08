package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.wm.shell.R;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda17 implements Predicate {
    public /* synthetic */ MediaButton f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        MediaButton mediaButton = this.f$0;
        Integer num = (Integer) obj;
        if (mediaButton.getActionById(num.intValue()) != null) {
            return true;
        }
        if (num.intValue() == R.id.actionPrev && mediaButton.reservePrev) {
            return true;
        }
        return num.intValue() == R.id.actionNext && mediaButton.reserveNext;
    }
}
