package com.android.systemui.graphics;

import android.graphics.ImageDecoder;
import com.android.systemui.graphics.ImageLoader;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ImageLoader$loadBitmapSync$1$1 implements ImageDecoder.OnHeaderDecodedListener {
    public /* synthetic */ int $allocator;
    public /* synthetic */ int $maxHeight;
    public /* synthetic */ int $maxWidth;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ImageLoader$loadBitmapSync$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        switch (this.$r8$classId) {
            case 0:
                ImageLoader.Companion.access$configureDecoderForMaximumSize(imageDecoder, imageInfo.getSize(), this.$maxWidth, this.$maxHeight);
                imageDecoder.setAllocator(this.$allocator);
                break;
            default:
                ImageLoader.Companion.access$configureDecoderForMaximumSize(imageDecoder, imageInfo.getSize(), this.$maxWidth, this.$maxHeight);
                imageDecoder.setAllocator(this.$allocator);
                break;
        }
    }
}
