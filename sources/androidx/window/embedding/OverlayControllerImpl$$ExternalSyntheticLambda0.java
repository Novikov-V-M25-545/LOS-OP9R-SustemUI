package androidx.window.embedding;

import android.graphics.Rect;
import android.util.ArrayMap;
import android.view.WindowMetrics;
import androidx.window.core.Bounds;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityStackAttributesCalculatorParams;
import androidx.window.extensions.embedding.ParentContainerInfo;
import androidx.window.layout.WindowMetricsCalculator;
import androidx.window.layout.adapter.extensions.ExtensionsWindowLayoutInfoAdapter;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OverlayControllerImpl$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ OverlayControllerImpl f$0;

    public final Object apply(Object obj) {
        OverlayControllerImpl overlayControllerImpl = this.f$0;
        ActivityStackAttributesCalculatorParams activityStackAttributesCalculatorParams = (ActivityStackAttributesCalculatorParams) obj;
        ReentrantLock reentrantLock = overlayControllerImpl.globalLock;
        reentrantLock.lock();
        try {
            ParentContainerInfo parentContainerInfo = activityStackAttributesCalculatorParams.getParentContainerInfo();
            parentContainerInfo.getConfiguration();
            parentContainerInfo.getWindowMetrics().getDensity();
            WindowMetricsCalculator.Companion companion = WindowMetricsCalculator.Companion;
            WindowMetrics windowMetrics = parentContainerInfo.getWindowMetrics();
            companion.getClass();
            androidx.window.layout.WindowMetrics windowMetrics2 = new androidx.window.layout.WindowMetrics(windowMetrics.getBounds(), windowMetrics.getDensity());
            String activityStackTag = activityStackAttributesCalculatorParams.getActivityStackTag();
            OverlayAttributes overlayAttributes$window_release = ActivityEmbeddingOptionsImpl.getOverlayAttributes$window_release(activityStackAttributesCalculatorParams.getLaunchOptions());
            WindowMetrics windowMetrics3 = activityStackAttributesCalculatorParams.getParentContainerInfo().getWindowMetrics();
            Rect bounds = windowMetrics3.getBounds();
            windowMetrics3.getDensity();
            new Bounds(bounds);
            activityStackAttributesCalculatorParams.getParentContainerInfo().getConfiguration();
            ExtensionsWindowLayoutInfoAdapter.translate$window_release(windowMetrics2, parentContainerInfo.getWindowLayoutInfo());
            OverlayAttributes overlayAttributes = (OverlayAttributes) ((ArrayMap) overlayControllerImpl.overlayTagToDefaultAttributesMap).get(activityStackTag);
            if (overlayAttributes != null) {
                overlayAttributes$window_release = overlayAttributes;
            } else if (overlayAttributes$window_release == null) {
                throw new IllegalArgumentException("Can't retrieve overlay attributes from launch options");
            }
            ReentrantLock reentrantLock2 = overlayControllerImpl.globalLock;
            reentrantLock2.lock();
            reentrantLock2.unlock();
            overlayControllerImpl.overlayTagToCurrentAttributesMap.put(activityStackTag, overlayAttributes$window_release);
            activityStackAttributesCalculatorParams.getLaunchOptions().putInt("androidx.window.embedding.ActivityStackAlignment", overlayAttributes$window_release.bounds.alignment.value);
            return overlayControllerImpl.toActivityStackAttributes(overlayAttributes$window_release, parentContainerInfo);
        } finally {
            reentrantLock.unlock();
        }
    }
}
