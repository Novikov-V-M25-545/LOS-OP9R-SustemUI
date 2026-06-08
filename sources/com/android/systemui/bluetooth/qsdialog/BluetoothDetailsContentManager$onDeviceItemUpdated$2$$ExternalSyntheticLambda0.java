package com.android.systemui.bluetooth.qsdialog;

import android.os.SystemClock;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BluetoothDetailsContentManager$onDeviceItemUpdated$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BluetoothDetailsContentManager f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iNextIndex;
        BluetoothDetailsContentManager bluetoothDetailsContentManager = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        int i = this.f$3;
        List list = this.f$4;
        long j = this.f$5;
        View view = bluetoothDetailsContentManager.seeAllButton;
        if (view == null) {
            view = null;
        }
        view.setVisibility(z ? 0 : 8);
        View view2 = bluetoothDetailsContentManager.pairNewDeviceButton;
        if (view2 == null) {
            view2 = null;
        }
        view2.setVisibility(z2 ? 0 : 8);
        View view3 = bluetoothDetailsContentManager.scrollViewContent;
        if (view3 == null) {
            view3 = null;
        }
        view3.getLayoutParams().height = -2;
        ((SystemClockImpl) bluetoothDetailsContentManager.systemClock).getClass();
        bluetoothDetailsContentManager.lastUiUpdateMs = SystemClock.elapsedRealtime();
        bluetoothDetailsContentManager.lastItemRow = i;
        if (!bluetoothDetailsContentManager.isInDialog) {
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((DeviceItem) listIterator.previous()).type == DeviceItemType.CONNECTED_BLUETOOTH_DEVICE) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            bluetoothDetailsContentManager.lastConnectedDeviceIndex = iNextIndex;
            View view4 = bluetoothDetailsContentManager.seeAllButton;
            if (view4 == null) {
                view4 = null;
            }
            view4.setBackground(iNextIndex != list.size() + (-1) ? bluetoothDetailsContentManager.entryBackgroundInactiveEnd : bluetoothDetailsContentManager.entryBackgroundInactive);
            RecyclerView recyclerView = bluetoothDetailsContentManager.deviceListView;
            if (recyclerView == null) {
                recyclerView = null;
            }
            recyclerView.invalidateItemDecorations();
        }
        BluetoothTileDialogLogger bluetoothTileDialogLogger = bluetoothDetailsContentManager.logger;
        long j2 = bluetoothDetailsContentManager.lastUiUpdateMs - j;
        LogBuffer logBuffer = bluetoothTileDialogLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", LogLevel.DEBUG, new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(10), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.long1 = j2;
        logMessageImpl.str1 = list.toString();
        logBuffer.commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
