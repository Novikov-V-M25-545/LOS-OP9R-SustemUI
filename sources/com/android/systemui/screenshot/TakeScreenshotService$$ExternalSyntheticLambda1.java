package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ Messenger f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Messenger messenger = this.f$0;
        Uri uri = (Uri) obj;
        int i = TakeScreenshotService.$r8$clinit;
        try {
            messenger.send(Message.obtain(null, 1, uri));
        } catch (RemoteException e) {
            Log.d("Screenshot", "ignored remote exception", e);
        }
    }
}
