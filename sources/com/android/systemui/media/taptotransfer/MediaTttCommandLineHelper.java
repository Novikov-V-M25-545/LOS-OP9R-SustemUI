package com.android.systemui.media.taptotransfer;

import android.app.StatusBarManager;
import android.content.Context;
import android.media.MediaRoute2Info;
import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.taptotransfer.receiver.ChipStateReceiver;
import com.android.systemui.media.taptotransfer.sender.ChipStateSender;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttCommandLineHelper implements CoreStartable {
    public final CommandRegistry commandRegistry;
    public final Context context;
    public final Executor mainExecutor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SenderCommand implements Command {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaTttCommandLineHelper this$0;

        public /* synthetic */ SenderCommand(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            String strSubstring;
            int i;
            int i2;
            Executor executor;
            MediaTttCommandLineHelper$SenderCommand$execute$1 mediaTttCommandLineHelper$SenderCommand$execute$1;
            strSubstring = "id";
            int i3 = 0;
            switch (this.$r8$classId) {
                case 0:
                    MediaTttCommandLineHelper mediaTttCommandLineHelper = this.this$0;
                    if (list.size() < 2) {
                        printWriter.println("Usage: adb shell cmd statusbar media-ttt-chip-sender <deviceName> <chipState> useAppIcon=[true|false] id=<id> showUndo=[true|false]");
                        printWriter.println("Note: useAppIcon, id, and showUndo are optional additional commands.");
                    } else {
                        String str = (String) list.get(0);
                        String str2 = (String) list.get(1);
                        if (list.size() == 2) {
                            i = 1;
                            i2 = 1;
                        } else {
                            i = 1;
                            i2 = 1;
                            for (String str3 : list.subList(2, list.size())) {
                                if (Intrinsics.areEqual(str3, "useAppIcon=false")) {
                                    i = i3;
                                } else if (Intrinsics.areEqual(str3, "showUndo=false")) {
                                    i2 = i3;
                                } else if (str3.substring(i3, 3).equals("id=")) {
                                    strSubstring = str3.substring(3);
                                }
                                i3 = 0;
                            }
                        }
                        try {
                            ChipStateSender.Companion.getClass();
                            int stateInt = ChipStateSender.valueOf(str2).getStateInt();
                            Integer numValueOf = Integer.valueOf(stateInt);
                            StatusBarManager statusBarManager = (StatusBarManager) mediaTttCommandLineHelper.context.getSystemService("statusbar");
                            MediaRoute2Info.Builder builderAddFeature = new MediaRoute2Info.Builder(strSubstring, str).addFeature("feature");
                            if (i != 0) {
                                builderAddFeature.setClientPackageName("com.android.systemui");
                            }
                            if ((stateInt == 4 || stateInt == 5) && i2 != 0) {
                                executor = mediaTttCommandLineHelper.mainExecutor;
                                mediaTttCommandLineHelper$SenderCommand$execute$1 = new MediaTttCommandLineHelper$SenderCommand$execute$1();
                                mediaTttCommandLineHelper$SenderCommand$execute$1.$displayState = numValueOf;
                                VarHandle.storeStoreFence();
                            } else {
                                mediaTttCommandLineHelper$SenderCommand$execute$1 = null;
                                executor = null;
                            }
                            statusBarManager.updateMediaTapToTransferSenderDisplay(stateInt, builderAddFeature.build(), executor, mediaTttCommandLineHelper$SenderCommand$execute$1);
                        } catch (IllegalArgumentException unused) {
                            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command name ", str2);
                            return;
                        }
                    }
                    break;
                default:
                    if (list.isEmpty()) {
                        printWriter.println("Usage: adb shell cmd statusbar media-ttt-chip-receiver <chipState> useAppIcon=[true|false] <id>");
                    } else {
                        String str4 = (String) list.get(0);
                        try {
                            ChipStateReceiver.Companion.getClass();
                            int stateInt2 = ChipStateReceiver.valueOf(str4).getStateInt();
                            StatusBarManager statusBarManager2 = (StatusBarManager) this.this$0.context.getSystemService("statusbar");
                            MediaRoute2Info.Builder builderAddFeature2 = new MediaRoute2Info.Builder(list.size() >= 3 ? (String) list.get(2) : "id", "Test Name").addFeature("feature");
                            if (list.size() < 2 || !Intrinsics.areEqual(list.get(1), "useAppIcon=false")) {
                                builderAddFeature2.setClientPackageName("com.android.systemui");
                            }
                            statusBarManager2.updateMediaTapToTransferReceiverDisplay(stateInt2, builderAddFeature2.build(), null, null);
                        } catch (IllegalArgumentException unused2) {
                            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command name ", str4);
                        }
                    }
                    break;
            }
        }
    }

    public MediaTttCommandLineHelper(CommandRegistry commandRegistry, Context context, Executor executor) {
        this.commandRegistry = commandRegistry;
        this.context = context;
        this.mainExecutor = executor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        MediaTttCommandLineHelper$$ExternalSyntheticLambda0 mediaTttCommandLineHelper$$ExternalSyntheticLambda0 = new MediaTttCommandLineHelper$$ExternalSyntheticLambda0(0);
        mediaTttCommandLineHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CommandRegistry commandRegistry = this.commandRegistry;
        commandRegistry.registerCommand("media-ttt-chip-sender", mediaTttCommandLineHelper$$ExternalSyntheticLambda0);
        MediaTttCommandLineHelper$$ExternalSyntheticLambda0 mediaTttCommandLineHelper$$ExternalSyntheticLambda02 = new MediaTttCommandLineHelper$$ExternalSyntheticLambda0(1);
        mediaTttCommandLineHelper$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("media-ttt-chip-receiver", mediaTttCommandLineHelper$$ExternalSyntheticLambda02);
    }
}
