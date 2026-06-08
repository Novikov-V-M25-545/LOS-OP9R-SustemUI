package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.service.controls.Control;
import android.util.Log;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.systemui.controls.CustomIconCache;
import com.android.systemui.controls.ui.ControlKey;
import com.android.systemui.controls.ui.ControlViewHolder;
import com.android.systemui.controls.ui.ControlWithState;
import com.android.systemui.controls.ui.ControlsUiController;
import com.android.systemui.controls.ui.ControlsUiControllerImpl;
import com.android.systemui.controls.ui.ControlsUiControllerImpl$onRefreshState$1$1$1$1;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatefulControlSubscriber$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatefulControlSubscriber f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ Control f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatefulControlSubscriber statefulControlSubscriber = this.f$0;
        IBinder iBinder = this.f$1;
        Control control = this.f$2;
        if (statefulControlSubscriber.subscriptionOpen) {
            ControlsController controlsController = statefulControlSubscriber.controller;
            ComponentName componentName = statefulControlSubscriber.provider.componentName;
            ControlsControllerImpl controlsControllerImpl = (ControlsControllerImpl) controlsController;
            if (controlsControllerImpl.confirmAvailability()) {
                if (control.getStatus() == 1) {
                    DelayableExecutor delayableExecutor = controlsControllerImpl.executor;
                    ControlsControllerImpl$refreshStatus$1 controlsControllerImpl$refreshStatus$1 = new ControlsControllerImpl$refreshStatus$1(0);
                    controlsControllerImpl$refreshStatus$1.$componentName = componentName;
                    controlsControllerImpl$refreshStatus$1.$control = control;
                    controlsControllerImpl$refreshStatus$1.this$0 = controlsControllerImpl;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(controlsControllerImpl$refreshStatus$1);
                }
                ControlsUiController controlsUiController = controlsControllerImpl.uiController;
                List<Control> listSingletonList = Collections.singletonList(control);
                ControlsUiControllerImpl controlsUiControllerImpl = (ControlsUiControllerImpl) controlsUiController;
                boolean z = !controlsUiControllerImpl.keyguardStateController.isUnlocked();
                for (Control control2 : listSingletonList) {
                    ControlWithState controlWithState = (ControlWithState) controlsUiControllerImpl.controlsById.get(new ControlKey(componentName, control2.getControlId()));
                    if (controlWithState != null) {
                        FragmentManagerViewModel$$ExternalSyntheticOutline0.m("onRefreshState() for id: ", control2.getControlId(), "ControlsUiController");
                        CustomIconCache customIconCache = controlsUiControllerImpl.iconCache;
                        String controlId = control2.getControlId();
                        Icon customIcon = control2.getCustomIcon();
                        if (!Intrinsics.areEqual(componentName, customIconCache.currentComponent)) {
                            synchronized (customIconCache.cache) {
                                customIconCache.cache.clear();
                            }
                            customIconCache.currentComponent = componentName;
                        }
                        synchronized (customIconCache.cache) {
                            if (customIcon != null) {
                                try {
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        ControlWithState controlWithState2 = new ControlWithState(componentName, controlWithState.ci, control2);
                        ControlKey controlKey = new ControlKey(componentName, control2.getControlId());
                        controlsUiControllerImpl.controlsById.put(controlKey, controlWithState2);
                        ControlViewHolder controlViewHolder = (ControlViewHolder) controlsUiControllerImpl.controlViewsById.get(controlKey);
                        if (controlViewHolder != null) {
                            DelayableExecutor delayableExecutor2 = controlsUiControllerImpl.uiExecutor;
                            ControlsUiControllerImpl$onRefreshState$1$1$1$1 controlsUiControllerImpl$onRefreshState$1$1$1$1 = new ControlsUiControllerImpl$onRefreshState$1$1$1$1();
                            controlsUiControllerImpl$onRefreshState$1$1$1$1.$it = controlViewHolder;
                            controlsUiControllerImpl$onRefreshState$1$1$1$1.$cws = controlWithState2;
                            controlsUiControllerImpl$onRefreshState$1$1$1$1.$isLocked = z;
                            VarHandle.storeStoreFence();
                            ((ExecutorImpl) delayableExecutor2).execute(controlsUiControllerImpl$onRefreshState$1$1$1$1);
                        }
                    }
                }
            } else {
                Log.d("ControlsControllerImpl", "Controls not available");
            }
        } else {
            Log.w("StatefulControlSubscriber", "Refresh outside of window for token:" + iBinder);
        }
        return Unit.INSTANCE;
    }
}
