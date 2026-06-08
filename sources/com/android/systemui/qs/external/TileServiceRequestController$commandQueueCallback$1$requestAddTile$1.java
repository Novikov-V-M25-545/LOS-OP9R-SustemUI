package com.android.systemui.qs.external;

import android.os.RemoteException;
import android.util.Log;
import com.android.internal.statusbar.IAddTileResultCallback;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServiceRequestController$commandQueueCallback$1$requestAddTile$1 implements Consumer {
    public /* synthetic */ IAddTileResultCallback $callback;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        try {
            this.$callback.onTileRequest(((Integer) obj).intValue());
        } catch (RemoteException e) {
            Log.e("TileServiceRequestController", "Couldn't respond to request", e);
        }
    }
}
