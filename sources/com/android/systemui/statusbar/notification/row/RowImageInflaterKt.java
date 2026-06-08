package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.shared.IconData;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageSizeClass;
import com.android.systemui.statusbar.notification.row.shared.ImageModelProvider$ImageTransform;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RowImageInflaterKt {
    public static final LazyImage access$firstOrNull(Collection collection, IconData iconData, ImageModelProvider$ImageSizeClass imageModelProvider$ImageSizeClass, ImageModelProvider$ImageTransform imageModelProvider$ImageTransform) {
        Object next;
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyImage lazyImage = (LazyImage) next;
            if (lazyImage.sizeClass == imageModelProvider$ImageSizeClass && lazyImage.icon.equals(iconData) && Intrinsics.areEqual(lazyImage.transform, imageModelProvider$ImageTransform)) {
                break;
            }
        }
        return (LazyImage) next;
    }
}
