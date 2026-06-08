package com.android.systemui.lowlight.shell;

import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightShellCommand {
    public StateFlowImpl _forcedLowLight;
    public CommandRegistry commandRegistry;
    public boolean enabled;
    public StateFlowImpl forcedLowLight;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LowLightCommand implements Command {
        public LowLightShellCommand$$ExternalSyntheticLambda1 update;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            LowLightShellCommand$$ExternalSyntheticLambda1 lowLightShellCommand$$ExternalSyntheticLambda1 = this.update;
            String str = (String) CollectionsKt.getOrNull(0, list);
            if (str != null) {
                Locale locale = Locale.ROOT;
                if (!Intrinsics.areEqual(str.toLowerCase(locale), "help")) {
                    String lowerCase = str.toLowerCase(locale);
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1298848381) {
                        if (iHashCode != 94746189) {
                            if (iHashCode == 1671308008 && lowerCase.equals("disable")) {
                                lowLightShellCommand$$ExternalSyntheticLambda1.invoke(Boolean.FALSE);
                                return;
                            }
                        } else if (lowerCase.equals("clear")) {
                            lowLightShellCommand$$ExternalSyntheticLambda1.invoke(null);
                            return;
                        }
                    } else if (lowerCase.equals("enable")) {
                        lowLightShellCommand$$ExternalSyntheticLambda1.invoke(Boolean.TRUE);
                        return;
                    }
                    printWriter.println("Invalid argument!");
                    help(printWriter);
                    return;
                }
            }
            help(printWriter);
        }

        public final void help(PrintWriter printWriter) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar low-light <cmd>", "Supported commands:", "  - enable", "    forces device into low-light");
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "  - disable", "    forces device to not enter low-light", "  - clear", "    clears any previously forced state");
        }
    }
}
