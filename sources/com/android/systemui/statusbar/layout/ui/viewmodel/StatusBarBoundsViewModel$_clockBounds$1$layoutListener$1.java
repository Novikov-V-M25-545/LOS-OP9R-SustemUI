package com.android.systemui.statusbar.layout.ui.viewmodel;

import android.view.View;
import com.android.systemui.util.ConvenienceExtensionsKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarBoundsViewModel$_clockBounds$1$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarBoundsViewModel this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        switch (this.$r8$classId) {
            case 0:
                ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.clockView));
                break;
            default:
                ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.startSideContainerView));
                break;
        }
    }
}
