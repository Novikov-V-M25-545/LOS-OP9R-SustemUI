package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.content.Context;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.suppliers.SurfaceBuilderSupplier;
import com.android.wm.shell.compatui.letterbox.LetterboxConfiguration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RoundedCornersSurfaceBuilder {
    public final Context ctx;
    public final LetterboxConfiguration letterboxConfiguration;
    public final LetterboxRoundedCornersDrawableFactory roundedCornersFactory;
    public final SurfaceBuilderSupplier surfaceBuilderSupplier;
    public final SyncTransactionQueue syncQueue;

    public RoundedCornersSurfaceBuilder(Context context, SyncTransactionQueue syncTransactionQueue, SurfaceBuilderSupplier surfaceBuilderSupplier, LetterboxRoundedCornersDrawableFactory letterboxRoundedCornersDrawableFactory, LetterboxConfiguration letterboxConfiguration) {
        this.ctx = context;
        this.syncQueue = syncTransactionQueue;
        this.surfaceBuilderSupplier = surfaceBuilderSupplier;
        this.roundedCornersFactory = letterboxRoundedCornersDrawableFactory;
        this.letterboxConfiguration = letterboxConfiguration;
    }
}
