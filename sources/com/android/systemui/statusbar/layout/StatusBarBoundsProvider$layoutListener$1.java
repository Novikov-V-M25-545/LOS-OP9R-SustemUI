package com.android.systemui.statusbar.layout;

import android.view.View;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1;
import com.android.systemui.util.ConvenienceExtensionsKt;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarBoundsProvider$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ StatusBarBoundsProvider this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        BoundsPair boundsPair = new BoundsPair(ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.startSideContent), ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.endSideContent));
        if (Intrinsics.areEqual(this.this$0.previousBounds, boundsPair)) {
            return;
        }
        StatusBarBoundsProvider statusBarBoundsProvider = this.this$0;
        statusBarBoundsProvider.previousBounds = boundsPair;
        Iterator it = statusBarBoundsProvider.changeListeners.listeners.iterator();
        while (it.hasNext()) {
            ((StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1) it.next()).this$0._statusBarBounds.setValue(boundsPair);
        }
    }
}
