package com.android.systemui.biometrics;

import android.media.AudioAttributes;
import android.os.VibrationEffect;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsHapticsSimulator implements Command {
    public final AudioAttributes sonificationEffects = new AudioAttributes.Builder().setContentType(4).setUsage(13).build();
    public UdfpsController udfpsController;
    public final VibratorHelper vibrator;

    public UdfpsHapticsSimulator(CommandRegistry commandRegistry, VibratorHelper vibratorHelper) {
        this.vibrator = vibratorHelper;
        UdfpsHapticsSimulator$$ExternalSyntheticLambda0 udfpsHapticsSimulator$$ExternalSyntheticLambda0 = new UdfpsHapticsSimulator$$ExternalSyntheticLambda0();
        udfpsHapticsSimulator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("udfps-haptic", udfpsHapticsSimulator$$ExternalSyntheticLambda0);
    }

    public static void invalidCommand$1(PrintWriter printWriter) {
        AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "invalid command", "Usage: adb shell cmd statusbar udfps-haptic <haptic>", "Available commands:", "  start");
        printWriter.println("  success, always plays CLICK haptic");
        printWriter.println("  error, always plays DOUBLE_CLICK haptic");
    }

    @Override // com.android.systemui.statusbar.commandline.Command
    public final void execute(PrintWriter printWriter, List list) {
        if (list.isEmpty()) {
            invalidCommand$1(printWriter);
            return;
        }
        String str = (String) list.get(0);
        int iHashCode = str.hashCode();
        VibratorHelper vibratorHelper = this.vibrator;
        if (iHashCode != -1867169789) {
            if (iHashCode != 96784904) {
                if (iHashCode == 109757538 && str.equals("start")) {
                    UdfpsController udfpsController = this.udfpsController;
                    if (udfpsController != null) {
                        udfpsController.playStartHaptic();
                        return;
                    }
                    return;
                }
            } else if (str.equals("error")) {
                vibratorHelper.vibrate(VibrationEffect.get(1), this.sonificationEffects);
                return;
            }
        } else if (str.equals("success")) {
            vibratorHelper.vibrate(VibrationEffect.get(0), this.sonificationEffects);
            return;
        }
        invalidCommand$1(printWriter);
    }
}
