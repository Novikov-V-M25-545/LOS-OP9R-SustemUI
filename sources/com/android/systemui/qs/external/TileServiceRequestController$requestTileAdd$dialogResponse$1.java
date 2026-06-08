package com.android.systemui.qs.external;

import android.content.ComponentName;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServiceRequestController$requestTileAdd$dialogResponse$1 implements Consumer {
    public /* synthetic */ Consumer $callback;
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ String $packageName;
    public /* synthetic */ TileServiceRequestController this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        TileRequestDialogEvent tileRequestDialogEvent;
        Integer num = (Integer) obj;
        if (num.intValue() == 2) {
            TileServiceRequestController tileServiceRequestController = this.this$0;
            ComponentName componentName = this.$componentName;
            ((CurrentTilesInteractorImpl) tileServiceRequestController.qsHost.interactor).addTile(new TileSpec.CustomTileSpec(componentName, CustomTile.toSpec(componentName)), -1);
        }
        TileServiceRequestController tileServiceRequestController2 = this.this$0;
        tileServiceRequestController2.dialogCanceller = null;
        TileRequestDialogEventLogger tileRequestDialogEventLogger = tileServiceRequestController2.eventLogger;
        int iIntValue = num.intValue();
        String str = this.$packageName;
        InstanceId instanceId = this.$instanceId;
        if (iIntValue == 0) {
            tileRequestDialogEvent = TileRequestDialogEvent.TILE_REQUEST_DIALOG_TILE_NOT_ADDED;
        } else if (iIntValue == 2) {
            tileRequestDialogEvent = TileRequestDialogEvent.TILE_REQUEST_DIALOG_TILE_ADDED;
        } else {
            if (iIntValue != 3) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(iIntValue, "User response not valid: "));
            }
            tileRequestDialogEvent = TileRequestDialogEvent.TILE_REQUEST_DIALOG_DISMISSED;
        }
        tileRequestDialogEventLogger.uiEventLogger.logWithInstanceId(tileRequestDialogEvent, 0, str, instanceId);
        this.$callback.accept(num);
    }
}
