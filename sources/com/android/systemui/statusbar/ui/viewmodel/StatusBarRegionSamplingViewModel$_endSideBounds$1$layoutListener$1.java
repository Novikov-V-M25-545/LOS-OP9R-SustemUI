package com.android.systemui.statusbar.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import com.android.systemui.statusbar.ui.viewmodel.StatusBarRegionSamplingViewModel;
import com.android.systemui.util.ConvenienceExtensionsKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarRegionSamplingViewModel this$0;

    public /* synthetic */ StatusBarRegionSamplingViewModel$_endSideBounds$1$layoutListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$r8$classId) {
            case 0:
                ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
                StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel = this.this$0;
                View view2 = statusBarRegionSamplingViewModel.endSideContainerView;
                View view3 = statusBarRegionSamplingViewModel.endSideIconView;
                Rect boundsOnScreen = ConvenienceExtensionsKt.getBoundsOnScreen(view2);
                boundsOnScreen.top = ConvenienceExtensionsKt.getBoundsOnScreen(view3).bottom;
                Rect boundsOnScreen2 = ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.endSideContainerView);
                boundsOnScreen2.top = 0;
                ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(new StatusBarRegionSamplingViewModel.Bounds(boundsOnScreen, boundsOnScreen2));
                break;
            default:
                ProducerScope producerScope2 = this.$$this$conflatedCallbackFlow;
                StatusBarRegionSamplingViewModel statusBarRegionSamplingViewModel2 = this.this$0;
                View view4 = statusBarRegionSamplingViewModel2.startSideContainerView;
                View view5 = statusBarRegionSamplingViewModel2.startSideIconView;
                Rect boundsOnScreen3 = ConvenienceExtensionsKt.getBoundsOnScreen(view4);
                boundsOnScreen3.top = ConvenienceExtensionsKt.getBoundsOnScreen(view5).bottom;
                Rect boundsOnScreen4 = ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.startSideContainerView);
                boundsOnScreen4.top = 0;
                ((ProducerCoroutine) producerScope2).mo2676trySendJP2dKIU(new StatusBarRegionSamplingViewModel.Bounds(boundsOnScreen3, boundsOnScreen4));
                break;
        }
    }
}
