package com.android.systemui.qs.external;

import android.util.Log;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServiceRequestController$TileServiceRequestCommand$execute$1 implements Consumer {
    public static final TileServiceRequestController$TileServiceRequestCommand$execute$1 INSTANCE = new TileServiceRequestController$TileServiceRequestCommand$execute$1();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Log.d("TileServiceRequestController", "Response: " + ((Integer) obj));
    }
}
