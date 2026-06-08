package com.android.systemui.media.taptotransfer.sender;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.statusbar.IUndoMediaTransferCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.shared.model.TintedIcon;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.taptotransfer.common.IconInfo;
import com.android.systemui.media.taptotransfer.common.MediaTttLoggerUtils$$ExternalSyntheticLambda0;
import com.android.systemui.media.taptotransfer.common.MediaTttUtils$Companion;
import com.android.systemui.media.taptotransfer.sender.ChipStateSender;
import com.android.systemui.media.taptotransfer.sender.SenderEndItem;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.temporarydisplay.ViewPriority;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;
import com.android.systemui.temporarydisplay.chipbar.ChipbarInfo;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttSenderCoordinator implements CoreStartable {
    public final ChipbarCoordinator chipbarCoordinator;
    public final CommandQueue commandQueue;
    public final MediaTttSenderCoordinator$commandQueueCallbacks$1 commandQueueCallbacks;
    public final Context context;
    public final int defaultTimeout;
    public final MediaTttSenderCoordinator$displayListener$1 displayListener;
    public final DumpManager dumpManager;
    public final MediaTttSenderLogger logger;
    public final Map stateMap = new LinkedHashMap();
    public final MediaTttSenderUiEventLogger uiEventLogger;

    public MediaTttSenderCoordinator(ChipbarCoordinator chipbarCoordinator, CommandQueue commandQueue, Context context, DumpManager dumpManager, MediaTttSenderLogger mediaTttSenderLogger, MediaTttSenderUiEventLogger mediaTttSenderUiEventLogger) {
        this.chipbarCoordinator = chipbarCoordinator;
        this.commandQueue = commandQueue;
        this.context = context;
        this.dumpManager = dumpManager;
        this.logger = mediaTttSenderLogger;
        this.uiEventLogger = mediaTttSenderUiEventLogger;
        this.defaultTimeout = context.getResources().getInteger(R.integer.heads_up_notification_decay);
        MediaTttSenderCoordinator$commandQueueCallbacks$1 mediaTttSenderCoordinator$commandQueueCallbacks$1 = new MediaTttSenderCoordinator$commandQueueCallbacks$1();
        mediaTttSenderCoordinator$commandQueueCallbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallbacks = mediaTttSenderCoordinator$commandQueueCallbacks$1;
        MediaTttSenderCoordinator$displayListener$1 mediaTttSenderCoordinator$displayListener$1 = new MediaTttSenderCoordinator$displayListener$1();
        mediaTttSenderCoordinator$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = mediaTttSenderCoordinator$displayListener$1;
    }

    public static final void access$updateMediaTapToTransferSenderDisplay(MediaTttSenderCoordinator mediaTttSenderCoordinator, int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) {
        String strName;
        InstanceId instanceIdNewInstanceId;
        boolean zIsValidNextState;
        MediaRoute2Info mediaRoute2Info2;
        ChipbarEndItem chipbarEndItem;
        String strName2;
        int i2;
        ChipbarCoordinator chipbarCoordinator = mediaTttSenderCoordinator.chipbarCoordinator;
        MediaTttSenderLogger mediaTttSenderLogger = mediaTttSenderCoordinator.logger;
        ChipStateSender.Companion.getClass();
        ChipbarEndItem chipbarEndItem2 = null;
        chipbarEndItem2 = null;
        try {
        } catch (NoSuchElementException e) {
            Log.e("ChipStateSender", "Could not find requested state " + i, e);
            chipStateSender = null;
        }
        for (ChipStateSender chipStateSender : ChipStateSender.values()) {
            if (chipStateSender.getStateInt() == i) {
                if (chipStateSender == null || (strName = chipStateSender.name()) == null) {
                    strName = "Invalid";
                }
                String id = mediaRoute2Info.getId();
                String clientPackageName = mediaRoute2Info.getClientPackageName();
                LogBuffer logBuffer = mediaTttSenderLogger.buffer;
                LogLevel logLevel = LogLevel.DEBUG;
                LogMessage logMessageObtain = logBuffer.obtain("MediaTttSender", logLevel, new MediaTttLoggerUtils$$ExternalSyntheticLambda0(2), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = strName;
                logMessageImpl.str2 = id;
                logMessageImpl.str3 = clientPackageName;
                logBuffer.commit(logMessageObtain);
                if (chipStateSender == null) {
                    LogMessage logMessageObtain2 = logBuffer.obtain("MediaTttSender", LogLevel.ERROR, new MediaTttLoggerUtils$$ExternalSyntheticLambda0(0), null);
                    ((LogMessageImpl) logMessageObtain2).int1 = i;
                    logBuffer.commit(logMessageObtain2);
                    return;
                }
                Pair pair = (Pair) mediaTttSenderCoordinator.stateMap.get(mediaRoute2Info.getId());
                ChipStateSender chipStateSender2 = pair != null ? (ChipStateSender) pair.getSecond() : null;
                Pair pair2 = (Pair) mediaTttSenderCoordinator.stateMap.get(mediaRoute2Info.getId());
                if (pair2 == null || (instanceIdNewInstanceId = (InstanceId) pair2.getFirst()) == null) {
                    instanceIdNewInstanceId = chipbarCoordinator.tempViewUiEventLogger.instanceIdSequence.newInstanceId();
                }
                ChipStateSender.Companion companion = ChipStateSender.Companion;
                companion.getClass();
                if (chipStateSender2 == null) {
                    ((ChipStateSender.FAR_FROM_RECEIVER) ChipStateSender.FAR_FROM_RECEIVER).getClass();
                    zIsValidNextState = ChipStateSender.Companion.access$stateIsStartOfSequence(companion, chipStateSender);
                } else {
                    zIsValidNextState = chipStateSender2 == chipStateSender ? true : chipStateSender2.isValidNextState(chipStateSender);
                }
                String str = "FAR_FROM_RECEIVER";
                if (!zIsValidNextState) {
                    if (chipStateSender2 != null && (strName2 = chipStateSender2.name()) != null) {
                        str = strName2;
                    }
                    String strName3 = chipStateSender.name();
                    LogMessage logMessageObtain3 = logBuffer.obtain("MediaTttSender", LogLevel.ERROR, new MediaTttSenderLogger$$ExternalSyntheticLambda0(2), null);
                    LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain3;
                    logMessageImpl2.str1 = str;
                    logMessageImpl2.str2 = strName3;
                    logBuffer.commit(logMessageObtain3);
                    return;
                }
                mediaTttSenderCoordinator.uiEventLogger.logger.log(chipStateSender.getUiEvent(), instanceIdNewInstanceId);
                if (chipStateSender == ChipStateSender.FAR_FROM_RECEIVER) {
                    if (chipStateSender2 == null) {
                        return;
                    }
                    if (chipStateSender2.getTransferStatus() != TransferStatus.IN_PROGRESS && chipStateSender2.getTransferStatus() != TransferStatus.SUCCEEDED) {
                        mediaTttSenderCoordinator.removeIdFromStore(mediaRoute2Info.getId(), "FAR_FROM_RECEIVER");
                        chipbarCoordinator.removeView(mediaRoute2Info.getId(), "FAR_FROM_RECEIVER");
                        return;
                    }
                    String strM = AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("transferStatus=", chipStateSender2.getTransferStatus().name());
                    LogMessage logMessageObtain4 = logBuffer.obtain("MediaTttSender", logLevel, new MediaTttSenderLogger$$ExternalSyntheticLambda0(3), null);
                    LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain4;
                    logMessageImpl3.str1 = "FAR_FROM_RECEIVER";
                    logMessageImpl3.str2 = strM;
                    logBuffer.commit(logMessageObtain4);
                    return;
                }
                mediaTttSenderCoordinator.stateMap.put(mediaRoute2Info.getId(), new Pair(instanceIdNewInstanceId, chipStateSender));
                Map map = mediaTttSenderCoordinator.stateMap;
                LogBuffer logBuffer2 = mediaTttSenderLogger.buffer;
                LogMessage logMessageObtain5 = logBuffer2.obtain("MediaTttSender", logLevel, new MediaTttSenderLogger$$ExternalSyntheticLambda0(1), null);
                ((LogMessageImpl) logMessageObtain5).str1 = map.toString();
                logBuffer2.commit(logMessageObtain5);
                chipbarCoordinator.listeners.add(mediaTttSenderCoordinator.displayListener);
                Context context = mediaTttSenderCoordinator.context;
                int i3 = mediaTttSenderCoordinator.defaultTimeout;
                String clientPackageName2 = mediaRoute2Info.getClientPackageName();
                String string = StringsKt.isBlank(mediaRoute2Info.getName()) ? context.getString(R.string.media_ttt_default_device_type) : mediaRoute2Info.getName().toString();
                string.getClass();
                MediaTttSenderCoordinator$$ExternalSyntheticLambda0 mediaTttSenderCoordinator$$ExternalSyntheticLambda0 = new MediaTttSenderCoordinator$$ExternalSyntheticLambda0();
                mediaTttSenderCoordinator$$ExternalSyntheticLambda0.f$0 = clientPackageName2;
                mediaTttSenderCoordinator$$ExternalSyntheticLambda0.f$1 = mediaTttSenderLogger;
                VarHandle.storeStoreFence();
                IconInfo iconInfoFromPackageName = MediaTttUtils$Companion.getIconInfoFromPackageName(context, clientPackageName2, false, mediaTttSenderCoordinator$$ExternalSyntheticLambda0);
                int iOrdinal = chipStateSender.getTimeoutLength().ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i3 *= 2;
                }
                int i4 = i3;
                TintedIcon tintedIcon = iconInfoFromPackageName.toTintedIcon();
                Text chipTextString = chipStateSender.getChipTextString(context, string);
                SenderEndItem endItem = chipStateSender.getEndItem();
                if (endItem != null) {
                    if (endItem instanceof SenderEndItem.Loading) {
                        chipbarEndItem2 = ChipbarEndItem.Loading.INSTANCE;
                    } else if (endItem instanceof SenderEndItem.Error) {
                        chipbarEndItem2 = ChipbarEndItem.Error.INSTANCE;
                    } else {
                        if (!(endItem instanceof SenderEndItem.UndoButton)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (iUndoMediaTransferCallback != null) {
                            MediaTttSenderUiEvents mediaTttSenderUiEvents = ((SenderEndItem.UndoButton) chipStateSender.getEndItem()).uiEventOnClick;
                            int i5 = ((SenderEndItem.UndoButton) chipStateSender.getEndItem()).newState;
                            MediaTttSenderCoordinator$getUndoButton$onClickListener$1 mediaTttSenderCoordinator$getUndoButton$onClickListener$1 = new MediaTttSenderCoordinator$getUndoButton$onClickListener$1();
                            mediaTttSenderCoordinator$getUndoButton$onClickListener$1.this$0 = mediaTttSenderCoordinator;
                            mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$uiEvent = mediaTttSenderUiEvents;
                            mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$instanceId = instanceIdNewInstanceId;
                            mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$undoCallback = iUndoMediaTransferCallback;
                            mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$newState = i5;
                            mediaRoute2Info2 = mediaRoute2Info;
                            mediaTttSenderCoordinator$getUndoButton$onClickListener$1.$routeInfo = mediaRoute2Info2;
                            VarHandle.storeStoreFence();
                            Text.Resource resource = new Text.Resource(R.string.media_transfer_undo);
                            ChipbarEndItem.Button button = new ChipbarEndItem.Button();
                            button.text = resource;
                            button.onClickListener = mediaTttSenderCoordinator$getUndoButton$onClickListener$1;
                            VarHandle.storeStoreFence();
                            chipbarEndItem = button;
                        }
                    }
                    mediaRoute2Info2 = mediaRoute2Info;
                    chipbarEndItem = chipbarEndItem2;
                } else {
                    mediaRoute2Info2 = mediaRoute2Info;
                    chipbarEndItem = chipbarEndItem2;
                }
                chipbarCoordinator.displayView(new ChipbarInfo(tintedIcon, chipTextString, chipbarEndItem, chipStateSender.getTransferStatus().getVibrationEffect(), true, "Media Transfer Chip View (Sender)", "MEDIA_TRANSFER_ACTIVATED_SENDER", i4, mediaRoute2Info2.getId(), ViewPriority.NORMAL, instanceIdNewInstanceId));
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Current sender states:");
        printWriter.println(this.stateMap.toString());
    }

    public final void removeIdFromStore(String str, String str2) {
        MediaTttSenderLogger mediaTttSenderLogger = this.logger;
        LogBuffer logBuffer = mediaTttSenderLogger.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessage logMessageObtain = logBuffer.obtain("MediaTttSender", logLevel, new MediaTttSenderLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logBuffer.commit(logMessageObtain);
        this.stateMap.remove(str);
        Map map = this.stateMap;
        LogBuffer logBuffer2 = mediaTttSenderLogger.buffer;
        LogMessage logMessageObtain2 = logBuffer2.obtain("MediaTttSender", logLevel, new MediaTttSenderLogger$$ExternalSyntheticLambda0(1), null);
        ((LogMessageImpl) logMessageObtain2).str1 = map.toString();
        logBuffer2.commit(logMessageObtain2);
        if (this.stateMap.isEmpty()) {
            this.chipbarCoordinator.listeners.remove(this.displayListener);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallbacks);
        this.dumpManager.registerNormalDumpable(this);
    }
}
