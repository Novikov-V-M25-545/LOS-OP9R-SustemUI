package com.android.systemui.communal.widgets;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.android.systemui.communal.shared.model.CommunalWidgetContentModel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManager$widgets$1$callback$1 extends Binder implements IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener {
    public final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public GlanceableHubWidgetManager$widgets$1$callback$1(ProducerScope producerScope) {
        this.$$this$conflatedCallbackFlow = producerScope;
        attachInterface(this, "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(CommunalWidgetContentModel.CREATOR);
        parcel.enforceNoDataAvail();
        onWidgetsUpdated(arrayListCreateTypedArrayList);
        return true;
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener
    public final void onWidgetsUpdated(List list) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(list);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
