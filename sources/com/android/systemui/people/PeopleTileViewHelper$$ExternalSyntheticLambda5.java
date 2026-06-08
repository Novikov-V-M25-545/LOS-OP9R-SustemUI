package com.android.systemui.people;

import android.graphics.ImageDecoder;
import android.util.Size;
import android.util.TypedValue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleTileViewHelper$$ExternalSyntheticLambda5 implements ImageDecoder.OnHeaderDecodedListener {
    public /* synthetic */ PeopleTileViewHelper f$0;

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        PeopleTileViewHelper peopleTileViewHelper = this.f$0;
        int iApplyDimension = (int) TypedValue.applyDimension(1, peopleTileViewHelper.mWidth, peopleTileViewHelper.mContext.getResources().getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, peopleTileViewHelper.mHeight, peopleTileViewHelper.mContext.getResources().getDisplayMetrics());
        int iMax = Math.max(iApplyDimension, iApplyDimension2);
        int iMin = (int) (((double) Math.min(iApplyDimension, iApplyDimension2)) * 1.5d);
        if (iMin < iMax) {
            iMax = iMin;
        }
        Size size = imageInfo.getSize();
        imageDecoder.setTargetSampleSize(Math.max(1, Integer.highestOneBit((int) Math.floor(Math.max(size.getHeight(), size.getWidth()) > iMax ? (r6 * 1.0f) / iMax : 1.0d))));
    }
}
