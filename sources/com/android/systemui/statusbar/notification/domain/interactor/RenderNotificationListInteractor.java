package com.android.systemui.statusbar.notification.domain.interactor;

import android.content.Context;
import android.os.Trace;
import com.android.systemui.statusbar.notification.collection.provider.SectionStyleProvider;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationListRepository;
import com.android.systemui.statusbar.notification.data.repository.ActiveNotificationsStore;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RenderNotificationListInteractor {
    public Context context;
    public ActiveNotificationListRepository repository;
    public SectionStyleProvider sectionStyleProvider;

    public final void setRenderedList(List list) {
        Object value;
        SectionStyleProvider sectionStyleProvider;
        Context context;
        RenderNotificationListInteractor$$ExternalSyntheticLambda0 renderNotificationListInteractor$$ExternalSyntheticLambda0;
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "RenderNotificationListInteractor.setRenderedList");
        }
        try {
            StateFlowImpl stateFlowImpl = this.repository.activeNotifications;
            do {
                value = stateFlowImpl.getValue();
                sectionStyleProvider = this.sectionStyleProvider;
                context = this.context;
                renderNotificationListInteractor$$ExternalSyntheticLambda0 = new RenderNotificationListInteractor$$ExternalSyntheticLambda0();
                renderNotificationListInteractor$$ExternalSyntheticLambda0.f$0 = list;
                VarHandle.storeStoreFence();
            } while (!stateFlowImpl.compareAndSet(value, RenderNotificationListInteractorKt.access$buildActiveNotificationsStore((ActiveNotificationsStore) value, sectionStyleProvider, context, renderNotificationListInteractor$$ExternalSyntheticLambda0)));
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
