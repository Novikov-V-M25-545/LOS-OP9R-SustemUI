package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.InlineClassHelperKt;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$cards$2$1$1;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaKt$CardForeground$3$1 implements MeasurePolicy {
    public /* synthetic */ Animatable $gutsAlphaAnimatable;
    public /* synthetic */ MediaViewModel$cards$2$1$1 $viewModel;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        Iterator it = list.iterator();
        int i = -1;
        while (true) {
            if (!it.hasNext()) {
                Object obj = linkedHashMap.get(Media.LayoutId.CardForeground);
                obj.getClass();
                Placeable placeableMo549measureBRTryo0 = ((Measurable) obj).mo549measureBRTryo0(j);
                Object obj2 = linkedHashMap.get(Media.LayoutId.CardGuts);
                obj2.getClass();
                Measurable measurable = (Measurable) obj2;
                int i2 = placeableMo549measureBRTryo0.width;
                int i3 = placeableMo549measureBRTryo0.height;
                if (!((i2 >= 0) & (i3 >= 0))) {
                    InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
                }
                Placeable placeableMo549measureBRTryo02 = measurable.mo549measureBRTryo0(ConstraintsKt.createConstraints(i2, i2, i3, i3));
                int measuredWidth = placeableMo549measureBRTryo0.getMeasuredWidth();
                int measuredHeight = placeableMo549measureBRTryo0.getMeasuredHeight();
                MediaViewModel$cards$2$1$1 mediaViewModel$cards$2$1$1 = this.$viewModel;
                Animatable animatable = this.$gutsAlphaAnimatable;
                MediaKt$CardForeground$3$1$$ExternalSyntheticLambda0 mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0 = new MediaKt$CardForeground$3$1$$ExternalSyntheticLambda0();
                mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$0 = mediaViewModel$cards$2$1$1;
                mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$1 = animatable;
                mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
                mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0.f$3 = placeableMo549measureBRTryo02;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, mediaKt$CardForeground$3$1$$ExternalSyntheticLambda0, 4, null);
            }
            Object next = it.next();
            int i4 = 1 + i;
            Object layoutId = LayoutIdKt.getLayoutId((Measurable) next);
            if (layoutId == null) {
                throw new IllegalStateException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i4, "Measurable at index ", " doesn't have a layoutId modifier!").toString());
            }
            try {
                linkedHashMap.put((Media.LayoutId) layoutId, next);
                i = i4;
            } catch (ClassCastException e) {
                throw new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i4, "Measurable at index ", " has a layoutId of type ", layoutId.getClass().getSimpleName(), ", but LayoutIdType "), Media.LayoutId.class.getSimpleName(), " was expected."), e);
            }
        }
    }
}
