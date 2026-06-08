package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.graphics.Color;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    public final Context context;
    public final LetterboxConfiguration letterboxConfiguration;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.letterbox.LetterboxCommandHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellCommandHandler $shellCommandHandler;
        public /* synthetic */ LetterboxCommandHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ShellCommandHandler shellCommandHandler = this.$shellCommandHandler;
            LetterboxCommandHandler letterboxCommandHandler = this.this$0;
            shellCommandHandler.addCommandCallback("letterbox", letterboxCommandHandler, letterboxCommandHandler);
        }
    }

    public LetterboxCommandHandler(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, LetterboxConfiguration letterboxConfiguration) {
        this.context = context;
        this.letterboxConfiguration = letterboxConfiguration;
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"LetterboxCommandHandler", "Initializing LetterboxCommandHandler"});
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$shellCommandHandler = shellCommandHandler;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        if (strArr == null || printWriter == null) {
            printWriter.getClass();
            printWriter.println("Missing arguments.");
            return false;
        }
        int length = strArr.length;
        LetterboxConfiguration letterboxConfiguration = this.letterboxConfiguration;
        Integer numValueOf = null;
        if (length == 1) {
            String str = strArr[0];
            switch (str.hashCode()) {
                case 583595847:
                    if (str.equals("cornerRadius")) {
                        printWriter.println("    Rounded corners radius: " + Math.max(letterboxConfiguration.letterboxActivityCornersRadius, 0) + " px.");
                        return true;
                    }
                    break;
                case 1174221690:
                    if (str.equals("backgroundColorReset")) {
                        letterboxConfiguration.letterboxBackgroundColorOverride = null;
                        letterboxConfiguration.letterboxBackgroundColorResourceIdOverride = null;
                        return true;
                    }
                    break;
                case 1287124693:
                    if (str.equals("backgroundColor")) {
                        FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "    Background color: ", Integer.toHexString(letterboxConfiguration.getLetterboxBackgroundColor().toArgb()));
                        return true;
                    }
                    break;
                case 1427417672:
                    if (str.equals("cornerRadiusReset")) {
                        letterboxConfiguration.letterboxActivityCornersRadius = letterboxConfiguration.letterboxActivityDefaultCornersRadius;
                        return true;
                    }
                    break;
            }
            printWriter.println("Invalid command: ".concat(str));
            return false;
        }
        if (length != 2) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
            return false;
        }
        String str2 = strArr[0];
        String str3 = strArr[1];
        int iHashCode = str2.hashCode();
        if (iHashCode != -1260881405) {
            if (iHashCode != 583595847) {
                if (iHashCode == 1287124693 && str2.equals("backgroundColor")) {
                    Object objInvoke = new LetterboxCommandHandler$onSingleParamCommand$1(1, this, LetterboxCommandHandler.class, "strToColor", "strToColor(Ljava/lang/String;)Landroid/graphics/Color;", 0).invoke(str3);
                    if (objInvoke != null) {
                        letterboxConfiguration.letterboxBackgroundColorOverride = (Color) objInvoke;
                        return true;
                    }
                    printWriter.println(str3 + " is not a valid color.");
                    return false;
                }
            } else if (str2.equals("cornerRadius")) {
                try {
                    int i = Integer.parseInt(str3);
                    if (i >= 0) {
                        numValueOf = Integer.valueOf(i);
                    }
                } catch (IllegalArgumentException unused) {
                }
                if (numValueOf != null) {
                    letterboxConfiguration.letterboxActivityCornersRadius = numValueOf.intValue();
                    return true;
                }
                printWriter.println(str3 + " is not a valid radius. It must be an integer >= 0.");
                return false;
            }
        } else if (str2.equals("backgroundColorResource")) {
            Object objInvoke2 = new LetterboxCommandHandler$onSingleParamCommand$4(1, this, LetterboxCommandHandler.class, "nameToColorId", "nameToColorId(Ljava/lang/String;)Ljava/lang/Integer;", 0).invoke(str3);
            if (objInvoke2 != null) {
                letterboxConfiguration.letterboxBackgroundColorResourceIdOverride = (Integer) objInvoke2;
                return true;
            }
            printWriter.println(str3 + " is not a valid resource. Color in '@android:color/resource_name' format should be provided as an argument.");
            return false;
        }
        FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", str3);
        return false;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
        if (printWriter != null) {
            printWriter.println(StringsKt__IndentKt.trimIndent("\n                         backgroundColor color\"\n                              Color of letterbox which is to be used when letterbox background\n                              type is 'solid-color'. See Color#parseColor for allowed color\n                              formats (#RRGGBB and some colors by name, e.g. magenta or olive).\n                         backgroundColorResource resource_name\"\n                              Color resource name of letterbox background which is used when\n                              background type is 'solid-color'. Parameter is a color resource\n                              name, for example, @android:color/system_accent2_50.\n                         backgroundColorReset\"\n                              Resets the background color to the default value.\"\n                         cornerRadius\"\n                              Corners radius (in pixels) for activities in the letterbox mode.\"\n                              If cornerRadius < 0, it will be ignored and corners of the\"\n                              activity won't be rounded.\"\n                         cornerRadiusReset\"\n                              Resets the rounded corners radius to the default value.\"\n                "));
        }
    }
}
