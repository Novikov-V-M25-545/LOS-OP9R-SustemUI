package com.android.systemui.screenshot.scroll;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TiledImageDrawable extends Drawable {
    public RenderNode mNode;
    public ImageTileSet mTiles;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RenderNode renderNode;
        RenderNode renderNode2 = this.mNode;
        if (renderNode2 == null || !renderNode2.hasDisplayList()) {
            if (this.mNode == null) {
                this.mNode = new RenderNode("TiledImageDrawable");
            }
            this.mNode.setPosition(0, 0, this.mTiles.mRegion.getBounds().width(), this.mTiles.getHeight());
            RecordingCanvas recordingCanvasBeginRecording = this.mNode.beginRecording();
            recordingCanvasBeginRecording.translate(-this.mTiles.mRegion.getBounds().left, -this.mTiles.mRegion.getBounds().top);
            for (int i = 0; i < ((ArrayList) this.mTiles.mTiles).size(); i++) {
                ImageTile imageTile = (ImageTile) ((ArrayList) this.mTiles.mTiles).get(i);
                recordingCanvasBeginRecording.save();
                Rect rect = imageTile.mLocation;
                recordingCanvasBeginRecording.translate(rect.left, rect.top);
                synchronized (imageTile) {
                    try {
                        if (imageTile.mNode == null) {
                            imageTile.mNode = new RenderNode("Tile{" + Integer.toHexString(imageTile.mImage.hashCode()) + "}");
                        }
                        if (imageTile.mNode.hasDisplayList()) {
                            renderNode = imageTile.mNode;
                        } else {
                            int iMin = Math.min(imageTile.mImage.getWidth(), imageTile.mLocation.width());
                            int iMin2 = Math.min(imageTile.mImage.getHeight(), imageTile.mLocation.height());
                            imageTile.mNode.setPosition(0, 0, iMin, iMin2);
                            RecordingCanvas recordingCanvasBeginRecording2 = imageTile.mNode.beginRecording(iMin, iMin2);
                            recordingCanvasBeginRecording2.save();
                            recordingCanvasBeginRecording2.clipRect(0, 0, imageTile.mLocation.width(), imageTile.mLocation.height());
                            recordingCanvasBeginRecording2.drawBitmap(Bitmap.wrapHardwareBuffer(imageTile.mImage.getHardwareBuffer(), ImageTile.COLOR_SPACE), 0.0f, 0.0f, (Paint) null);
                            recordingCanvasBeginRecording2.restore();
                            imageTile.mNode.endRecording();
                            renderNode = imageTile.mNode;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                recordingCanvasBeginRecording.drawRenderNode(renderNode);
                recordingCanvasBeginRecording.restore();
            }
            this.mNode.endRecording();
        }
        if (!canvas.isHardwareAccelerated()) {
            Log.d("TiledImageDrawable", "Canvas is not hardware accelerated. Skipping draw!");
            return;
        }
        Rect bounds = getBounds();
        canvas.save();
        canvas.clipRect(0, 0, bounds.width(), bounds.height());
        canvas.translate(-bounds.left, -bounds.top);
        canvas.drawRenderNode(this.mNode);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.mTiles.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.mTiles.mRegion.getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.mNode.setAlpha(i / 255.0f)) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        throw new IllegalArgumentException("not implemented");
    }
}
