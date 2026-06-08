package com.android.systemui.communal.widgets;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ CommunalAppWidgetHostView this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        CommunalAppWidgetHostView communalAppWidgetHostView = this.this$0;
        super/*android.appwidget.AppWidgetHostView*/.updateAppWidget(communalAppWidgetHostView.pendingRemoteViews);
        CommunalAppWidgetHostView communalAppWidgetHostView2 = this.this$0;
        communalAppWidgetHostView2.pendingRemoteViews = null;
        communalAppWidgetHostView2.pendingUpdate = false;
    }
}
