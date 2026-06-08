package com.android.systemui.media.muteawait;

import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaMuteAwaitConnectionCli implements CoreStartable {
    public final AudioManager audioManager;
    public final CommandRegistry commandRegistry;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MuteAwaitCommand implements Command {
        public /* synthetic */ MediaMuteAwaitConnectionCli this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            MediaMuteAwaitConnectionCli mediaMuteAwaitConnectionCli = this.this$0;
            int i = Integer.parseInt((String) list.get(0));
            String str = (String) list.get(1);
            EmptyList emptyList = EmptyList.INSTANCE;
            AudioDeviceAttributes audioDeviceAttributes = new AudioDeviceAttributes(2, i, "address", str, emptyList, emptyList);
            String str2 = (String) list.get(2);
            if (Intrinsics.areEqual(str2, "start")) {
                mediaMuteAwaitConnectionCli.audioManager.muteAwaitConnection(new int[]{1}, audioDeviceAttributes, 5L, MediaMuteAwaitConnectionCliKt.TIMEOUT_UNITS);
            } else if (Intrinsics.areEqual(str2, "cancel")) {
                mediaMuteAwaitConnectionCli.audioManager.cancelMuteAwaitConnection(audioDeviceAttributes);
            } else {
                FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Must specify `start` or `cancel`; was ", str2);
            }
        }
    }

    public MediaMuteAwaitConnectionCli(CommandRegistry commandRegistry, AudioManager audioManager) {
        this.commandRegistry = commandRegistry;
        this.audioManager = audioManager;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        MediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0 mediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0 = new MediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0();
        mediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("media-mute-await", mediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0);
    }
}
