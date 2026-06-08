package com.android.systemui.statusbar.notification.row;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.drawable.Icon;
import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.IconTint;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageSizeClass;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.collections.ArraysKt__ArraysJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RowImageInflaterImpl$useForContentModel$1 {
    public /* synthetic */ RowImageInflaterImpl this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.android.systemui.statusbar.notification.row.shared.IconData$UriIcon] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.android.systemui.statusbar.notification.row.shared.IconData$BitmapIcon] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.android.systemui.statusbar.notification.row.shared.IconData$UriIcon] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.android.systemui.statusbar.notification.row.shared.IconData] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.android.systemui.statusbar.notification.row.shared.IconData$BitmapIcon] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.android.systemui.statusbar.notification.row.shared.IconData$ResourceIcon, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final LazyImage getImageModel(Icon icon, ImageModelProvider$ImageSizeClass imageModelProvider$ImageSizeClass, ImageModelProvider$ImageTransform imageModelProvider$ImageTransform) {
        IconTint iconTint;
        ?? bitmapIcon;
        RowImageInflaterImpl rowImageInflaterImpl = this.this$0;
        ColorStateList tintList = icon.getTintList();
        if (tintList != null) {
            BlendMode tintBlendMode = icon.getTintBlendMode();
            iconTint = new IconTint();
            iconTint.tintList = tintList;
            iconTint.blendMode = tintBlendMode;
            VarHandle.storeStoreFence();
        } else {
            iconTint = null;
        }
        switch (icon.getType()) {
            case 1:
                Bitmap bitmap = icon.getBitmap();
                bitmapIcon = bitmap == null ? 0 : new IconData.BitmapIcon(bitmap, false, iconTint);
                break;
            case 2:
                String resPackage = icon.getResPackage();
                int resId = icon.getResId();
                bitmapIcon = new IconData.ResourceIcon();
                bitmapIcon.packageName = resPackage;
                bitmapIcon.resId = resId;
                bitmapIcon.tint = iconTint;
                VarHandle.storeStoreFence();
                break;
            case 3:
                byte[] dataBytes = icon.getDataBytes();
                int dataLength = icon.getDataLength();
                int dataOffset = icon.getDataOffset();
                if (dataOffset != 0 || dataLength != dataBytes.length) {
                    if (dataLength < dataBytes.length - dataOffset) {
                        dataBytes = null;
                    } else {
                        int i = dataLength + dataOffset;
                        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i, dataBytes.length);
                        dataBytes = Arrays.copyOfRange(dataBytes, dataOffset, i);
                    }
                }
                if (dataBytes == null) {
                    bitmapIcon = 0;
                } else {
                    IconData.DataIcon dataIcon = new IconData.DataIcon();
                    dataIcon.data = dataBytes;
                    dataIcon.tint = iconTint;
                    VarHandle.storeStoreFence();
                    bitmapIcon = dataIcon;
                }
                break;
            case 4:
                bitmapIcon = new IconData.UriIcon(icon.getUri(), false, iconTint);
                break;
            case 5:
                Bitmap bitmap2 = icon.getBitmap();
                bitmapIcon = bitmap2 == null ? 0 : new IconData.BitmapIcon(bitmap2, true, iconTint);
                break;
            case 6:
                bitmapIcon = new IconData.UriIcon(icon.getUri(), true, iconTint);
                break;
            default:
                bitmapIcon = 0;
                break;
        }
        if (bitmapIcon == 0) {
            return null;
        }
        LazyImage lazyImageAccess$firstOrNull = RowImageInflaterKt.access$firstOrNull(rowImageInflaterImpl.providedImages, bitmapIcon, imageModelProvider$ImageSizeClass, imageModelProvider$ImageTransform);
        if (lazyImageAccess$firstOrNull != null) {
            return lazyImageAccess$firstOrNull;
        }
        LazyImage lazyImage = new LazyImage();
        lazyImage.icon = bitmapIcon;
        lazyImage.sizeClass = imageModelProvider$ImageSizeClass;
        lazyImage.transform = imageModelProvider$ImageTransform;
        lazyImage.result = null;
        VarHandle.storeStoreFence();
        rowImageInflaterImpl.providedImages.add(lazyImage);
        ImageModelIndex imageModelIndex = rowImageInflaterImpl.previousIndex;
        if (imageModelIndex != null) {
            if (rowImageInflaterImpl.reinflating) {
                imageModelIndex = null;
            }
            if (imageModelIndex != null) {
                LazyImage lazyImageAccess$firstOrNull2 = RowImageInflaterKt.access$firstOrNull(imageModelIndex.images, bitmapIcon, imageModelProvider$ImageSizeClass, imageModelProvider$ImageTransform);
                ImageResult imageResult = lazyImageAccess$firstOrNull2 != null ? lazyImageAccess$firstOrNull2.result : null;
                if (imageResult != null) {
                    lazyImage.result = imageResult;
                }
            }
        }
        return lazyImage;
    }
}
