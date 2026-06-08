package com.android.systemui.communal.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.RemoteViews;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetHostView extends AppWidgetHostView implements LaunchableView {
    public CommunalAppWidgetHostView$cornerRadiusEnforcementOutline$1 cornerRadiusEnforcementOutline;
    public float enforcedCornerRadius;
    public Rect enforcedRectangle;
    public RemoteViews.InteractionHandler interactionHandler;
    public LaunchableViewDelegate launchableViewDelegate;
    public RemoteViews pendingRemoteViews;
    public boolean pendingUpdate;

    public final void onDefaultViewClicked(View view) {
        LauncherApps launcherApps;
        List<LauncherActivityInfo> activityList;
        LauncherActivityInfo launcherActivityInfo;
        PendingIntent mainActivityLaunchIntent;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(getContext());
        if (appWidgetManager != null) {
            appWidgetManager.noteAppWidgetTapped(getAppWidgetId());
        }
        if (getAppWidgetInfo() == null || (activityList = (launcherApps = (LauncherApps) getContext().getSystemService(LauncherApps.class)).getActivityList(getAppWidgetInfo().provider.getPackageName(), getAppWidgetInfo().getProfile())) == null || (launcherActivityInfo = (LauncherActivityInfo) CollectionsKt.getOrNull(0, activityList)) == null || (mainActivityLaunchIntent = launcherApps.getMainActivityLaunchIntent(launcherActivityInfo.getComponentName(), null, launcherActivityInfo.getUser())) == null) {
            return;
        }
        this.interactionHandler.onInteraction(view, mainActivityLaunchIntent, RemoteViews.RemoteResponse.fromPendingIntent(mainActivityLaunchIntent));
    }

    @Override // android.appwidget.AppWidgetHostView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.enforcedCornerRadius <= 0.0f) {
            setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            setClipToOutline(false);
            return;
        }
        ArrayList arrayList = new ArrayList();
        RoundedCornerEnforcement.accumulateViewsWithId(this, arrayList);
        View viewFindUndefinedBackground = arrayList.size() == 1 ? (View) arrayList.get(0) : getChildCount() > 0 ? RoundedCornerEnforcement.findUndefinedBackground(getChildAt(0)) : this;
        if (viewFindUndefinedBackground == null || (viewFindUndefinedBackground.getId() == R.id.background && viewFindUndefinedBackground.getClipToOutline())) {
            setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            setClipToOutline(false);
            return;
        }
        Rect rect = this.enforcedRectangle;
        rect.left = 0;
        rect.right = viewFindUndefinedBackground.getWidth();
        rect.top = 0;
        rect.bottom = viewFindUndefinedBackground.getHeight();
        while (viewFindUndefinedBackground != this) {
            rect.offset(viewFindUndefinedBackground.getLeft(), viewFindUndefinedBackground.getTop());
            viewFindUndefinedBackground = (View) viewFindUndefinedBackground.getParent();
        }
        setOutlineProvider(this.cornerRadiusEnforcementOutline);
        setClipToOutline(true);
        invalidateOutline();
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void setAppWidget(int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        super.setAppWidget(i, appWidgetProviderInfo);
        setPadding(0, 0, 0, 0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
        this.launchableViewDelegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        this.launchableViewDelegate.setVisibility(i);
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void updateAppWidget(RemoteViews remoteViews) {
        this.pendingRemoteViews = remoteViews;
        if (this.pendingUpdate) {
            return;
        }
        this.pendingUpdate = true;
        if (isLaidOut() && !isLayoutRequested()) {
            super.updateAppWidget(this.pendingRemoteViews);
            this.pendingRemoteViews = null;
            this.pendingUpdate = false;
        } else {
            CommunalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1 communalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1 = new CommunalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1();
            communalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1.this$0 = this;
            VarHandle.storeStoreFence();
            addOnLayoutChangeListener(communalAppWidgetHostView$updateAppWidget$$inlined$doOnLayout$1);
        }
    }
}
