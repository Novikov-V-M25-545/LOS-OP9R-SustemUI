package com.android.systemui.shade;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QQSGestureListener extends GestureDetector.SimpleOnGestureListener {
    public final CentralSurfaces centralSurfaces;
    public final Context context;
    public boolean doubleTapToSleepEnabled;
    public final FalsingManager falsingManager;
    public final PowerManager powerManager;
    public final int quickQsOffsetHeight;
    public final StatusBarStateController statusBarStateController;

    public QQSGestureListener(Context context, FalsingManager falsingManager, PowerManager powerManager, StatusBarStateController statusBarStateController, CentralSurfaces centralSurfaces) {
        this.context = context;
        this.falsingManager = falsingManager;
        this.powerManager = powerManager;
        this.statusBarStateController = statusBarStateController;
        this.centralSurfaces = centralSurfaces;
        ContentObserver contentObserver = new ContentObserver() { // from class: com.android.systemui.shade.QQSGestureListener$contentObserver$1
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                QQSGestureListener qQSGestureListener = this.this$0;
                ContentResolver contentResolver = qQSGestureListener.context.getContentResolver();
                boolean z2 = this.this$0.context.getResources().getBoolean(1057161226);
                Uri uri = LineageSettings.System.CONTENT_URI;
                qQSGestureListener.doubleTapToSleepEnabled = LineageSettings.System.getIntForUser(contentResolver, "double_tap_sleep_gesture", z2 ? 1 : 0, contentResolver.getUserId()) != 0;
            }
        };
        context.getContentResolver().registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "double_tap_sleep_gesture"), false, contentObserver);
        contentObserver.onChange(true);
        this.quickQsOffsetHeight = context.getResources().getDimensionPixelSize(R.dimen.rounded_corner_radius_top_adjustment);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 1 || this.statusBarStateController.isDozing() || !this.doubleTapToSleepEnabled) {
            return false;
        }
        if ((motionEvent.getY() >= this.quickQsOffsetHeight && (this.statusBarStateController.getState() != 1 || ((CentralSurfacesImpl) this.centralSurfaces).mBouncerShowing)) || this.falsingManager.isFalseDoubleTap()) {
            return false;
        }
        this.powerManager.goToSleep(motionEvent.getEventTime());
        return true;
    }
}
