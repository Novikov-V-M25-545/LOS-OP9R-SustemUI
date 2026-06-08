package com.android.systemui.statusbar;

import android.view.View;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda0;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockscreenShadeTransitionController$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ View f$0;
    public /* synthetic */ LockscreenShadeTransitionController f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = this.f$0;
        LockscreenShadeTransitionController lockscreenShadeTransitionController = this.f$1;
        long jLongValue = ((Long) obj).longValue();
        if (view instanceof ExpandableNotificationRow) {
            ((ExpandableNotificationRow) view).onExpandedByGesture(true);
        }
        ((ShadeLockscreenInteractor) lockscreenShadeTransitionController.shadeLockscreenInteractorLazy.get()).transitionToExpandedShade(jLongValue);
        Iterator it = lockscreenShadeTransitionController.callbacks.iterator();
        while (it.hasNext()) {
            ((QuickSettingsControllerImpl.LockscreenShadeTransitionCallback) it.next()).setTransitionToFullShadeAmount(0.0f, jLongValue, true);
        }
        lockscreenShadeTransitionController.forceApplyAmount = true;
        LogBuffer logBuffer = lockscreenShadeTransitionController.logger.buffer;
        logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.DEBUG, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(5), null));
        lockscreenShadeTransitionController.setDragDownAmount$frameworks__base__packages__SystemUI__android_common__SystemUI_core(0.0f);
        lockscreenShadeTransitionController.forceApplyAmount = false;
        return Unit.INSTANCE;
    }
}
