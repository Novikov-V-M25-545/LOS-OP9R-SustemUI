package com.android.systemui.statusbar.policy;

import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1$durationMillis$1$1 implements ImageDecoder.OnHeaderDecodedListener {
    public /* synthetic */ int $targetSize;

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        int i = this.$targetSize;
        imageDecoder.setTargetSize(i, i);
        imageDecoder.setAllocator(0);
    }
}
