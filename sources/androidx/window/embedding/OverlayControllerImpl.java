package androidx.window.embedding;

import android.graphics.Rect;
import android.util.ArrayMap;
import android.view.WindowMetrics;
import androidx.profileinstaller.ProfileInstallReceiver$$ExternalSyntheticLambda0;
import androidx.window.WindowSdkExtensions$Companion;
import androidx.window.core.Bounds;
import androidx.window.embedding.EmbeddingBounds;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.extensions.embedding.ActivityStackAttributes;
import androidx.window.extensions.embedding.ParentContainerInfo;
import androidx.window.extensions.embedding.WindowAttributes;
import androidx.window.layout.HardwareFoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import androidx.window.layout.WindowMetricsCalculator;
import androidx.window.layout.adapter.extensions.ExtensionsWindowLayoutInfoAdapter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OverlayControllerImpl {
    public final EmbeddingAdapter adapter;
    public final ActivityEmbeddingComponent embeddingExtension;
    public final ReentrantLock globalLock = new ReentrantLock();
    public final Map overlayTagToDefaultAttributesMap = new ArrayMap();
    public final ArrayMap overlayTagToCurrentAttributesMap = new ArrayMap();
    public final ArrayMap overlayTagToContainerMap = new ArrayMap();

    public OverlayControllerImpl(ActivityEmbeddingComponent activityEmbeddingComponent, EmbeddingAdapter embeddingAdapter) {
        this.embeddingExtension = activityEmbeddingComponent;
        this.adapter = embeddingAdapter;
        new ArrayMap();
        WindowSdkExtensions$Companion.getInstance().requireExtensionVersion$window_release(8);
        OverlayControllerImpl$$ExternalSyntheticLambda0 overlayControllerImpl$$ExternalSyntheticLambda0 = new OverlayControllerImpl$$ExternalSyntheticLambda0();
        overlayControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        activityEmbeddingComponent.setActivityStackAttributesCalculator(overlayControllerImpl$$ExternalSyntheticLambda0);
        OverlayControllerImpl$$ExternalSyntheticLambda1 overlayControllerImpl$$ExternalSyntheticLambda1 = new OverlayControllerImpl$$ExternalSyntheticLambda1();
        overlayControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        OverlayControllerActivityStackConsumer overlayControllerActivityStackConsumer = new OverlayControllerActivityStackConsumer();
        overlayControllerActivityStackConsumer.block = overlayControllerImpl$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        activityEmbeddingComponent.registerActivityStackCallback(new ProfileInstallReceiver$$ExternalSyntheticLambda0(), overlayControllerActivityStackConsumer);
    }

    public final void cleanUpDismissedOverlayContainerRecords(Set set) {
        if (set.isEmpty()) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        Set setKeySet = this.overlayTagToContainerMap.keySet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!setKeySet.contains(str) && this.embeddingExtension.getActivityStackToken(str) == null) {
                arrayList.add(str);
            }
        }
        for (String str2 : arrayList) {
            ((ArrayMap) this.overlayTagToDefaultAttributesMap).remove(str2);
            this.overlayTagToCurrentAttributesMap.remove(str2);
        }
    }

    public final ActivityStackAttributes toActivityStackAttributes(OverlayAttributes overlayAttributes, ParentContainerInfo parentContainerInfo) {
        int iMin;
        int i;
        int i2;
        int iMin2;
        Bounds boundsOffset;
        ActivityStackAttributes.Builder builder = new ActivityStackAttributes.Builder();
        int i3 = EmbeddingBounds.$r8$clinit;
        EmbeddingBounds embeddingBounds = overlayAttributes.bounds;
        parentContainerInfo.getConfiguration();
        parentContainerInfo.getConfiguration();
        parentContainerInfo.getWindowMetrics().getDensity();
        WindowMetricsCalculator.Companion companion = WindowMetricsCalculator.Companion;
        WindowMetrics windowMetrics = parentContainerInfo.getWindowMetrics();
        companion.getClass();
        androidx.window.layout.WindowMetrics windowMetrics2 = new androidx.window.layout.WindowMetrics(windowMetrics.getBounds(), windowMetrics.getDensity());
        Bounds bounds = new Bounds(windowMetrics2._bounds.toRect());
        WindowLayoutInfo windowLayoutInfoTranslate$window_release = ExtensionsWindowLayoutInfoAdapter.translate$window_release(windowMetrics2, parentContainerInfo.getWindowLayoutInfo());
        EmbeddingBounds.Dimension ratio = embeddingBounds.width;
        EmbeddingBounds.Dimension ratio2 = embeddingBounds.height;
        EmbeddingBounds.Alignment alignment = embeddingBounds.alignment;
        EmbeddingBounds.Dimension.Ratio ratio3 = EmbeddingBounds.Dimension.DIMENSION_EXPANDED;
        if (Intrinsics.areEqual(ratio, ratio3) && Intrinsics.areEqual(ratio2, ratio3)) {
            boundsOffset = Bounds.EMPTY_BOUNDS;
        } else {
            if (embeddingBounds.shouldUseFallbackDimensionForWidth$window_release(windowLayoutInfoTranslate$window_release)) {
                ratio = new EmbeddingBounds.Dimension.Ratio(0.5f);
            }
            if (embeddingBounds.shouldUseFallbackDimensionForHeight$window_release(windowLayoutInfoTranslate$window_release)) {
                ratio2 = new EmbeddingBounds.Dimension.Ratio(0.5f);
            }
            EmbeddingBounds embeddingBounds2 = new EmbeddingBounds(alignment, ratio, ratio2);
            int width = bounds.getWidth();
            EmbeddingBounds.Dimension ratio4 = embeddingBounds2.shouldUseFallbackDimensionForWidth$window_release(windowLayoutInfoTranslate$window_release) ? new EmbeddingBounds.Dimension.Ratio(0.5f) : ratio;
            if (ratio4 instanceof EmbeddingBounds.Dimension.Ratio) {
                iMin = (int) (((EmbeddingBounds.Dimension.Ratio) ratio4).value * width);
            } else if (ratio4 instanceof EmbeddingBounds.Dimension.Pixel) {
                iMin = Math.min(width, ((EmbeddingBounds.Dimension.Pixel) ratio4).value);
            } else {
                if (!Intrinsics.areEqual(ratio4, EmbeddingBounds.Dimension.DIMENSION_HINGE)) {
                    throw new IllegalArgumentException("Unhandled width dimension=" + ratio);
                }
                HardwareFoldingFeature onlyFoldingFeatureOrNull = EmbeddingBounds.getOnlyFoldingFeatureOrNull(windowLayoutInfoTranslate$window_release);
                onlyFoldingFeatureOrNull.getClass();
                Rect rect = onlyFoldingFeatureOrNull.featureBounds.toRect();
                if (alignment.equals(EmbeddingBounds.Alignment.ALIGN_LEFT)) {
                    iMin = rect.left - bounds.left;
                } else {
                    if (!alignment.equals(EmbeddingBounds.Alignment.ALIGN_RIGHT)) {
                        throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + embeddingBounds2 + " taskBounds=" + bounds + " windowLayoutInfo=" + windowLayoutInfoTranslate$window_release);
                    }
                    iMin = bounds.right - rect.right;
                }
            }
            int height = bounds.getHeight();
            if (embeddingBounds2.shouldUseFallbackDimensionForHeight$window_release(windowLayoutInfoTranslate$window_release)) {
                ratio2 = new EmbeddingBounds.Dimension.Ratio(0.5f);
            }
            if (ratio2 instanceof EmbeddingBounds.Dimension.Ratio) {
                iMin2 = (int) (((EmbeddingBounds.Dimension.Ratio) ratio2).value * height);
            } else if (ratio2 instanceof EmbeddingBounds.Dimension.Pixel) {
                iMin2 = Math.min(height, ((EmbeddingBounds.Dimension.Pixel) ratio2).value);
            } else {
                if (!Intrinsics.areEqual(ratio2, EmbeddingBounds.Dimension.DIMENSION_HINGE)) {
                    throw new IllegalArgumentException("Unhandled width dimension=" + ratio);
                }
                HardwareFoldingFeature onlyFoldingFeatureOrNull2 = EmbeddingBounds.getOnlyFoldingFeatureOrNull(windowLayoutInfoTranslate$window_release);
                onlyFoldingFeatureOrNull2.getClass();
                Rect rect2 = onlyFoldingFeatureOrNull2.featureBounds.toRect();
                if (alignment.equals(EmbeddingBounds.Alignment.ALIGN_TOP)) {
                    i = rect2.top;
                    i2 = bounds.top;
                } else {
                    if (!alignment.equals(EmbeddingBounds.Alignment.ALIGN_BOTTOM)) {
                        throw new IllegalStateException("Unhandled condition to get height in pixel! embeddingBounds=" + embeddingBounds2 + " taskBounds=" + bounds + " windowLayoutInfo=" + windowLayoutInfoTranslate$window_release);
                    }
                    i = bounds.bottom;
                    i2 = rect2.bottom;
                }
                iMin2 = i - i2;
            }
            int width2 = bounds.getWidth();
            int height2 = bounds.getHeight();
            if (iMin == width2 && iMin2 == height2) {
                boundsOffset = Bounds.EMPTY_BOUNDS;
            } else {
                Bounds bounds2 = new Bounds(0, 0, iMin, iMin2);
                if (alignment.equals(EmbeddingBounds.Alignment.ALIGN_TOP)) {
                    boundsOffset = EmbeddingBounds.Companion.offset(bounds2, (width2 - iMin) / 2, 0);
                } else if (alignment.equals(EmbeddingBounds.Alignment.ALIGN_LEFT)) {
                    boundsOffset = EmbeddingBounds.Companion.offset(bounds2, 0, (height2 - iMin2) / 2);
                } else if (alignment.equals(EmbeddingBounds.Alignment.ALIGN_BOTTOM)) {
                    boundsOffset = EmbeddingBounds.Companion.offset(bounds2, (width2 - iMin) / 2, height2 - iMin2);
                } else {
                    if (!alignment.equals(EmbeddingBounds.Alignment.ALIGN_RIGHT)) {
                        throw new IllegalArgumentException("Unknown alignment: " + alignment);
                    }
                    boundsOffset = EmbeddingBounds.Companion.offset(bounds2, width2 - iMin, (height2 - iMin2) / 2);
                }
            }
        }
        ActivityStackAttributes.Builder relativeBounds = builder.setRelativeBounds(boundsOffset.toRect());
        WindowSdkExtensions$Companion.getInstance().requireExtensionVersion$window_release(5);
        return relativeBounds.setWindowAttributes(new WindowAttributes(2)).build();
    }
}
