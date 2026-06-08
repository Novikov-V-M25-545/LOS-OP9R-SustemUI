package com.android.app.viewcapture;

import android.view.View;
import com.android.app.viewcapture.ViewCapture;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ ViewCapture f$0;
    public /* synthetic */ View f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        View view = this.f$1;
        ViewCapture.WindowListener windowListener = (ViewCapture.WindowListener) obj;
        View view2 = windowListener.mRoot;
        if (view == view2) {
            ViewCapture$$ExternalSyntheticLambda4 viewCapture$$ExternalSyntheticLambda4 = new ViewCapture$$ExternalSyntheticLambda4(0);
            viewCapture$$ExternalSyntheticLambda4.f$0 = windowListener;
            VarHandle.storeStoreFence();
            ViewCapture.runOnUiThread(view2, viewCapture$$ExternalSyntheticLambda4);
        }
    }
}
