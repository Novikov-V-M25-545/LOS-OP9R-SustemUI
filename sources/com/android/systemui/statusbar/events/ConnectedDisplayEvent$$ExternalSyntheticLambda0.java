package com.android.systemui.statusbar.events;

import android.content.Context;
import android.widget.FrameLayout;
import com.android.systemui.statusbar.ConnectedDisplayChip;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ConnectedDisplayEvent$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = (Context) obj;
        ConnectedDisplayChip connectedDisplayChip = new ConnectedDisplayChip(context, null);
        FrameLayout.inflate(context, R.layout.connected_display_chip, connectedDisplayChip);
        connectedDisplayChip.iconContainer = (FrameLayout) connectedDisplayChip.requireViewById(R.id.icons_rounded_container);
        VarHandle.storeStoreFence();
        return connectedDisplayChip;
    }
}
