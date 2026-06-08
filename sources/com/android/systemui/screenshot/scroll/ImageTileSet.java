package com.android.systemui.screenshot.scroll;

import android.graphics.Region;
import android.graphics.RenderNode;
import android.os.Handler;
import com.android.internal.util.CallbackRegistry;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageTileSet {
    public CallbackRegistry mContentListeners;
    public Handler mHandler;
    public Region mRegion;
    public List mTiles;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.scroll.ImageTileSet$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends CallbackRegistry.NotifierCallback {
        public final void onNotifyCallback(Object obj, Object obj2, int i, Object obj3) {
            TiledImageDrawable tiledImageDrawable = ((TiledImageDrawable$$ExternalSyntheticLambda0) obj).f$0;
            RenderNode renderNode = tiledImageDrawable.mNode;
            if (renderNode != null && renderNode.hasDisplayList()) {
                tiledImageDrawable.mNode.discardDisplayList();
            }
            tiledImageDrawable.invalidateSelf();
        }
    }

    public final void addTile(ImageTile imageTile) {
        Handler handler = this.mHandler;
        if (!handler.getLooper().isCurrentThread()) {
            ImageTileSet$$ExternalSyntheticLambda0 imageTileSet$$ExternalSyntheticLambda0 = new ImageTileSet$$ExternalSyntheticLambda0();
            imageTileSet$$ExternalSyntheticLambda0.f$0 = this;
            imageTileSet$$ExternalSyntheticLambda0.f$1 = imageTile;
            VarHandle.storeStoreFence();
            handler.post(imageTileSet$$ExternalSyntheticLambda0);
            return;
        }
        this.mTiles.add(imageTile);
        Region region = this.mRegion;
        region.op(imageTile.mLocation, region, Region.Op.UNION);
        CallbackRegistry callbackRegistry = this.mContentListeners;
        if (callbackRegistry != null) {
            callbackRegistry.notifyCallbacks(this, 0, (Object) null);
        }
    }

    public final void clear() {
        if (this.mTiles.isEmpty()) {
            return;
        }
        this.mRegion.setEmpty();
        Iterator it = this.mTiles.iterator();
        while (it.hasNext()) {
            ((ImageTile) it.next()).close();
            it.remove();
        }
        CallbackRegistry callbackRegistry = this.mContentListeners;
        if (callbackRegistry != null) {
            callbackRegistry.notifyCallbacks(this, 0, (Object) null);
        }
    }

    public final TiledImageDrawable getDrawable() {
        TiledImageDrawable tiledImageDrawable = new TiledImageDrawable();
        tiledImageDrawable.mTiles = this;
        TiledImageDrawable$$ExternalSyntheticLambda0 tiledImageDrawable$$ExternalSyntheticLambda0 = new TiledImageDrawable$$ExternalSyntheticLambda0();
        tiledImageDrawable$$ExternalSyntheticLambda0.f$0 = tiledImageDrawable;
        VarHandle.storeStoreFence();
        if (this.mContentListeners == null) {
            this.mContentListeners = new CallbackRegistry(new AnonymousClass1());
        }
        this.mContentListeners.add(tiledImageDrawable$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return tiledImageDrawable;
    }

    public final int getHeight() {
        return this.mRegion.getBounds().height();
    }
}
