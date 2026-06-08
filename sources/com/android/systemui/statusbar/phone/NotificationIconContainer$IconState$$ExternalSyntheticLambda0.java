package com.android.systemui.statusbar.phone;

import android.util.Property;
import android.view.View;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconContainer$IconState$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationIconContainer.IconState f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationIconContainer.IconState iconState = this.f$0;
        Property property = (Property) obj;
        iconState.getClass();
        if (property == View.TRANSLATION_Y && iconState.iconAppearAmount == 0.0f && iconState.mView.getVisibility() == 0) {
            iconState.mView.setVisibility(4);
        }
    }
}
