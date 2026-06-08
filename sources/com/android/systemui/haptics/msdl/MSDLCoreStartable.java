package com.android.systemui.haptics.msdl;

import com.android.systemui.CoreStartable;
import com.google.android.msdl.domain.MSDLPlayer;
import com.google.android.msdl.logging.MSDLEvent;
import java.io.PrintWriter;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MSDLCoreStartable implements CoreStartable {
    public final MSDLPlayer msdlPlayer;

    public MSDLCoreStartable(MSDLPlayer mSDLPlayer) {
        this.msdlPlayer = mSDLPlayer;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        printWriter.println(mSDLPlayer);
        printWriter.println("MSDL player history of the last 50 events:");
        Iterator it = mSDLPlayer.getHistory().iterator();
        while (it.hasNext()) {
            printWriter.println(String.valueOf((MSDLEvent) it.next()));
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
