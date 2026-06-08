package com.android.systemui.statusbar.events;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.PrivacyDotCornerDecorProviderImpl;
import com.android.systemui.decor.PrivacyDotDecorProviderFactory;
import com.android.systemui.util.ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import kotlin.collections.GroupingKt__GroupingJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotWindowController {
    public int displayId;
    public int displayRotationOnStartup;
    public PrivacyDotDecorProviderFactory dotFactory;
    public Map dotWindowViewsByCorner;
    public LayoutInflater inflater;
    public PrivacyDotViewController privacyDotViewController;
    public Executor uiExecutor;
    public WindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DotViewContainer {
        public PrivacyDotCorner corner;
        public View dotView;
        public View windowView;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DotViewContainer)) {
                return false;
            }
            DotViewContainer dotViewContainer = (DotViewContainer) obj;
            return Intrinsics.areEqual(this.windowView, dotViewContainer.windowView) && Intrinsics.areEqual(this.dotView, dotViewContainer.dotView) && this.corner == dotViewContainer.corner;
        }

        public final int hashCode() {
            return this.corner.hashCode() + ((this.dotView.hashCode() + (this.windowView.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "DotViewContainer(windowView=" + this.windowView + ", dotView=" + this.dotView + ", corner=" + this.corner + ")";
        }
    }

    public final DotViewContainer inflate(List list, PrivacyDotCorner privacyDotCorner) {
        for (Object obj : list) {
            List alignedBounds = ((DecorProvider) obj).getAlignedBounds();
            Integer[] numArr = {Integer.valueOf(privacyDotCorner.getAlignedBound1()), Integer.valueOf(privacyDotCorner.getAlignedBound2())};
            ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1 convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1 = new ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1();
            convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1.$this_groupingBy = alignedBounds;
            VarHandle.storeStoreFence();
            Map mapEachCount = GroupingKt__GroupingJVMKt.eachCount(convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1);
            List listAsList = Arrays.asList(numArr);
            ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1 convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$12 = new ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1();
            convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$12.$this_groupingBy = listAsList;
            VarHandle.storeStoreFence();
            if (Intrinsics.areEqual(mapEachCount, GroupingKt__GroupingJVMKt.eachCount(convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$12))) {
                View viewInflate = this.inflater.inflate(((PrivacyDotCornerDecorProviderImpl) obj).layoutId, (ViewGroup) null);
                FrameLayout frameLayout = new FrameLayout(viewInflate.getContext());
                frameLayout.addView(viewInflate);
                DotViewContainer dotViewContainer = new DotViewContainer();
                dotViewContainer.windowView = frameLayout;
                dotViewContainer.dotView = viewInflate;
                dotViewContainer.corner = privacyDotCorner;
                VarHandle.storeStoreFence();
                return dotViewContainer;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
