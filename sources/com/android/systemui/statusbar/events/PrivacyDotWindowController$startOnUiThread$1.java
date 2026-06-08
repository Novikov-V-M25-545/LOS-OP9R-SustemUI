package com.android.systemui.statusbar.events;

import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.events.PrivacyDotWindowController;
import java.util.Map;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotWindowController$startOnUiThread$1 implements PrivacyDotViewController.ShowingListener {
    public /* synthetic */ Map $dotViewContainersByView;
    public /* synthetic */ PrivacyDotWindowController this$0;

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController.ShowingListener
    public final void onPrivacyDotHidden(View view) {
        PrivacyDotWindowController.DotViewContainer dotViewContainer = (PrivacyDotWindowController.DotViewContainer) this.$dotViewContainersByView.get(view);
        PrivacyDotWindowController privacyDotWindowController = this.this$0;
        View view2 = (View) TypeIntrinsics.asMutableMap(privacyDotWindowController.dotWindowViewsByCorner).remove(dotViewContainer != null ? dotViewContainer.corner : null);
        if (view2 != null) {
            try {
                privacyDotWindowController.windowManager.removeView(view2);
            } catch (IllegalArgumentException unused) {
                Log.e("PrivacyDotWindowController", "Failed to remove view from window manager.");
            }
        }
    }

    @Override // com.android.systemui.statusbar.events.PrivacyDotViewController.ShowingListener
    public final void onPrivacyDotShown(View view) {
        PrivacyDotWindowController privacyDotWindowController = this.this$0;
        PrivacyDotWindowController.DotViewContainer dotViewContainer = (PrivacyDotWindowController.DotViewContainer) this.$dotViewContainersByView.get(view);
        if (view == null || dotViewContainer == null) {
            return;
        }
        PrivacyDotCorner privacyDotCorner = dotViewContainer.corner;
        int i = privacyDotWindowController.displayId;
        WindowManager.LayoutParams windowLayoutBaseParams = ScreenDecorations.getWindowLayoutBaseParams(i == 0);
        windowLayoutBaseParams.width = -2;
        windowLayoutBaseParams.height = -2;
        int index = privacyDotCorner.getIndex() - privacyDotWindowController.displayRotationOnStartup;
        if (index < 0) {
            index += 4;
        }
        windowLayoutBaseParams.gravity = ((PrivacyDotCorner) PrivacyDotCorner.$ENTRIES.get(index)).getGravity();
        windowLayoutBaseParams.setTitle("PrivacyDot" + privacyDotCorner.getTitle() + i);
        try {
            privacyDotWindowController.windowManager.addView(view.getRootView(), windowLayoutBaseParams);
        } catch (WindowManager.InvalidDisplayException e) {
            Log.e("PrivacyDotWindowController", "Unable to add view to WM. Display with id " + i + " does not exist anymore", e);
        }
        privacyDotWindowController.dotWindowViewsByCorner.put(privacyDotCorner, dotViewContainer.windowView);
    }
}
