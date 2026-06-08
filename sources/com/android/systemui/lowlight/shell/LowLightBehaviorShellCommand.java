package com.android.systemui.lowlight.shell;

import com.android.systemui.biometrics.AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightBehaviorShellCommand {
    public final StateFlowImpl _forcedBehavior;
    public final CommandRegistry commandRegistry;
    public boolean enabled;
    public final StateFlowImpl forcedBehavior;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LowLightBehaviorCommand implements Command {
        public LowLightBehaviorShellCommand$$ExternalSyntheticLambda1 update;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            LowLightBehaviorShellCommand$$ExternalSyntheticLambda1 lowLightBehaviorShellCommand$$ExternalSyntheticLambda1 = this.update;
            String str = (String) CollectionsKt.getOrNull(0, list);
            if (str != null) {
                Locale locale = Locale.ROOT;
                if (!Intrinsics.areEqual(str.toLowerCase(locale), "help")) {
                    String lowerCase = str.toLowerCase(locale);
                    switch (lowerCase.hashCode()) {
                        case -451570441:
                            if (lowerCase.equals("no-dream")) {
                                lowLightBehaviorShellCommand$$ExternalSyntheticLambda1.invoke(LowLightDisplayBehavior.NO_DREAM);
                                return;
                            }
                            break;
                        case -418526066:
                            if (lowerCase.equals("screen-off")) {
                                lowLightBehaviorShellCommand$$ExternalSyntheticLambda1.invoke(LowLightDisplayBehavior.SCREEN_OFF);
                                return;
                            }
                            break;
                        case 961445779:
                            if (lowerCase.equals("low-light-dream")) {
                                lowLightBehaviorShellCommand$$ExternalSyntheticLambda1.invoke(LowLightDisplayBehavior.LOW_LIGHT_DREAM);
                                return;
                            }
                            break;
                        case 1671308008:
                            if (lowerCase.equals("disable")) {
                                lowLightBehaviorShellCommand$$ExternalSyntheticLambda1.invoke(null);
                                return;
                            }
                            break;
                    }
                    printWriter.println("Invalid argument!");
                    help(printWriter);
                    return;
                }
            }
            help(printWriter);
        }

        public final void help(PrintWriter printWriter) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "Usage: adb shell cmd statusbar low-light-behavior <cmd>", "Supported commands:", "  - screen-off", "    nothing will be shown on screen");
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "  - low-light-dream", "    device will use low light dream", "  - no-dream", "    device will not enter dream");
            printWriter.println("  - disable");
            printWriter.println("    disables low-light behavior");
        }
    }

    public LowLightBehaviorShellCommand(CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._forcedBehavior = stateFlowImplMutableStateFlow;
        this.forcedBehavior = stateFlowImplMutableStateFlow;
    }
}
