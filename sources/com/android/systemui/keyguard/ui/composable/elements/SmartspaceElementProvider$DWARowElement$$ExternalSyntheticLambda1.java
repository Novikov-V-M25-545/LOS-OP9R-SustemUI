package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.MutableState;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SmartspaceElementProvider$DWARowElement$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmartspaceElementProvider f$0;
    public /* synthetic */ MovableLockscreenElement f$1;
    public /* synthetic */ MutableState f$2;

    public /* synthetic */ SmartspaceElementProvider$DWARowElement$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View viewBuildAndConnectWeatherView;
        View viewBuildAndConnectWeatherView2;
        switch (this.$r8$classId) {
            case 0:
                SmartspaceElementProvider smartspaceElementProvider = this.f$0;
                SmartspaceElementProvider.DWARowElement dWARowElement = (SmartspaceElementProvider.DWARowElement) this.f$1;
                Context context = (Context) obj;
                boolean zBooleanValue = ((Boolean) this.f$2.getValue()).booleanValue();
                boolean z = dWARowElement.isLargeClock;
                LockscreenSmartspaceController lockscreenSmartspaceController = smartspaceElementProvider.smartspaceController;
                LinearLayout linearLayout = (LinearLayout) lockscreenSmartspaceController.buildAndConnectDateView(context, z);
                if (zBooleanValue && (viewBuildAndConnectWeatherView = lockscreenSmartspaceController.buildAndConnectWeatherView(context, z)) != null) {
                    linearLayout.addView(viewBuildAndConnectWeatherView, linearLayout.getChildCount() == 0 ? 0 : 1);
                }
                linearLayout.setOrientation(0);
                return linearLayout;
            default:
                SmartspaceElementProvider smartspaceElementProvider2 = this.f$0;
                Context context2 = (Context) obj;
                boolean zBooleanValue2 = ((Boolean) this.f$2.getValue()).booleanValue();
                LockscreenSmartspaceController lockscreenSmartspaceController2 = smartspaceElementProvider2.smartspaceController;
                LinearLayout linearLayout2 = (LinearLayout) lockscreenSmartspaceController2.buildAndConnectDateView(context2, false);
                if (zBooleanValue2 && (viewBuildAndConnectWeatherView2 = lockscreenSmartspaceController2.buildAndConnectWeatherView(context2, false)) != null) {
                    linearLayout2.addView(viewBuildAndConnectWeatherView2, linearLayout2.getChildCount() != 0 ? 1 : 0);
                }
                linearLayout2.setOrientation(1);
                return linearLayout2;
        }
    }
}
