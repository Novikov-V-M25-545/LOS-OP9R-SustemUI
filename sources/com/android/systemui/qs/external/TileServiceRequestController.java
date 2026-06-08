package com.android.systemui.qs.external;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileServiceRequestController {
    public TileServiceRequestController$$ExternalSyntheticLambda1 dialogCanceller;
    public TileRequestDialogEventLogger eventLogger;
    public QSHostAdapter qsHost;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass43 tileRequestDialogComposeDelegateFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public final CommandQueue commandQueue;
        public final CommandRegistry commandRegistry;
        public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass43 tileRequestDialogComposeDelegateFactory;

        public Builder(CommandQueue commandQueue, CommandRegistry commandRegistry, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass43 anonymousClass43) {
            this.commandQueue = commandQueue;
            this.commandRegistry = commandRegistry;
            this.tileRequestDialogComposeDelegateFactory = anonymousClass43;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SingleShotConsumer implements Consumer {
        public TileServiceRequestController$requestTileAdd$dialogResponse$1 consumer;
        public AtomicBoolean dispatched;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            if (this.dispatched.compareAndSet(false, true)) {
                this.consumer.accept(obj);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileServiceRequestCommand implements Command {
        public /* synthetic */ TileServiceRequestController this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString((String) list.get(0));
            if (componentNameUnflattenFromString != null) {
                this.this$0.requestTileAdd(0, componentNameUnflattenFromString, (CharSequence) list.get(1), (CharSequence) list.get(2), null, TileServiceRequestController$TileServiceRequestCommand$execute$1.INSTANCE);
                return;
            }
            Log.w("TileServiceRequestController", "Malformed componentName " + list.get(0));
        }
    }

    public final SystemUIDialog requestTileAdd(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, Consumer consumer) {
        TileRequestDialogEventLogger tileRequestDialogEventLogger = this.eventLogger;
        InstanceId instanceIdNewInstanceId = tileRequestDialogEventLogger.instanceIdSequence.newInstanceId();
        String packageName = componentName.getPackageName();
        if (this.qsHost.getSpecs().indexOf(CustomTile.toSpec(componentName)) != -1) {
            consumer.accept(1);
            tileRequestDialogEventLogger.uiEventLogger.logWithInstanceId(TileRequestDialogEvent.TILE_REQUEST_DIALOG_TILE_ALREADY_ADDED, 0, packageName, instanceIdNewInstanceId);
            return null;
        }
        TileServiceRequestController$requestTileAdd$dialogResponse$1 tileServiceRequestController$requestTileAdd$dialogResponse$1 = new TileServiceRequestController$requestTileAdd$dialogResponse$1();
        tileServiceRequestController$requestTileAdd$dialogResponse$1.this$0 = this;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$componentName = componentName;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$packageName = packageName;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$instanceId = instanceIdNewInstanceId;
        tileServiceRequestController$requestTileAdd$dialogResponse$1.$callback = consumer;
        VarHandle.storeStoreFence();
        SingleShotConsumer singleShotConsumer = new SingleShotConsumer();
        singleShotConsumer.consumer = tileServiceRequestController$requestTileAdd$dialogResponse$1;
        singleShotConsumer.dispatched = new AtomicBoolean(false);
        VarHandle.storeStoreFence();
        String packageName2 = componentName.getPackageName();
        TileData tileData = new TileData();
        tileData.callingUid = i;
        tileData.appName = charSequence;
        tileData.label = charSequence2;
        tileData.icon = icon;
        tileData.packageName = packageName2;
        VarHandle.storeStoreFence();
        TileServiceRequestController$createComposeDialog$dialogClickListener$1 tileServiceRequestController$createComposeDialog$dialogClickListener$1 = new TileServiceRequestController$createComposeDialog$dialogClickListener$1();
        tileServiceRequestController$createComposeDialog$dialogClickListener$1.$responseHandler = singleShotConsumer;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreateDialog = this.tileRequestDialogComposeDelegateFactory.create(tileData, tileServiceRequestController$createComposeDialog$dialogClickListener$1).createDialog();
        SystemUIDialog.setShowForAllUsers(systemUIDialogCreateDialog);
        systemUIDialogCreateDialog.setCanceledOnTouchOutside(true);
        TileServiceRequestController$createComposeDialog$1$1 tileServiceRequestController$createComposeDialog$1$1 = new TileServiceRequestController$createComposeDialog$1$1();
        tileServiceRequestController$createComposeDialog$1$1.$responseHandler = singleShotConsumer;
        VarHandle.storeStoreFence();
        systemUIDialogCreateDialog.setOnCancelListener(tileServiceRequestController$createComposeDialog$1$1);
        TileServiceRequestController$createComposeDialog$1$2 tileServiceRequestController$createComposeDialog$1$2 = new TileServiceRequestController$createComposeDialog$1$2();
        tileServiceRequestController$createComposeDialog$1$2.$responseHandler = singleShotConsumer;
        VarHandle.storeStoreFence();
        systemUIDialogCreateDialog.setOnDismissListener(tileServiceRequestController$createComposeDialog$1$2);
        TileServiceRequestController$$ExternalSyntheticLambda1 tileServiceRequestController$$ExternalSyntheticLambda1 = new TileServiceRequestController$$ExternalSyntheticLambda1();
        tileServiceRequestController$$ExternalSyntheticLambda1.f$0 = packageName;
        tileServiceRequestController$$ExternalSyntheticLambda1.f$1 = (ComponentSystemUIDialog) systemUIDialogCreateDialog;
        tileServiceRequestController$$ExternalSyntheticLambda1.f$2 = this;
        VarHandle.storeStoreFence();
        this.dialogCanceller = tileServiceRequestController$$ExternalSyntheticLambda1;
        systemUIDialogCreateDialog.show();
        tileRequestDialogEventLogger.uiEventLogger.logWithInstanceId(TileRequestDialogEvent.TILE_REQUEST_DIALOG_SHOWN, 0, packageName, instanceIdNewInstanceId);
        return systemUIDialogCreateDialog;
    }
}
