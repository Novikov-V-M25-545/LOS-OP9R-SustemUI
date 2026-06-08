package com.android.systemui.shade;

import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.display.StatusBarTouchShadeDisplayPolicy;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.util.settings.GlobalSettings;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadePrimaryDisplayCommand implements Command, CoreStartable {
    public final CommandRegistry commandRegistry;
    public final StatusBarTouchShadeDisplayPolicy defaultPolicy;
    public final DisplayRepositoryImpl displaysRepository;
    public final GlobalSettings globalSettings;
    public final Set policies;
    public final ShadeDisplaysRepositoryImpl positionRepository;

    public ShadePrimaryDisplayCommand(GlobalSettings globalSettings, CommandRegistry commandRegistry, DisplayRepositoryImpl displayRepositoryImpl, ShadeDisplaysRepositoryImpl shadeDisplaysRepositoryImpl, Set set, StatusBarTouchShadeDisplayPolicy statusBarTouchShadeDisplayPolicy) {
        this.globalSettings = globalSettings;
        this.commandRegistry = commandRegistry;
        this.displaysRepository = displayRepositoryImpl;
        this.positionRepository = shadeDisplaysRepositoryImpl;
        this.policies = set;
        this.defaultPolicy = statusBarTouchShadeDisplayPolicy;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r8.equals("list") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r8.equals("status") == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ce, code lost:
    
        r6 = (java.util.Set) r6.displaysRepository.displayRepositoryFromLib.getDisplays().getValue();
        r8 = ((java.lang.Number) r2.displayId.getValue()).intValue();
        r7.println("Available displays: ");
        r6 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f7, code lost:
    
        if (r6.hasNext() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f9, code lost:
    
        r0 = (android.view.Display) r6.next();
        r7.print(" - " + r0.getDisplayId());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0118, code lost:
    
        if (r0.getDisplayId() != r8) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011a, code lost:
    
        r0 = " (Shade window is here)";
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011d, code lost:
    
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011e, code lost:
    
        r7.println(r0);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    @Override // com.android.systemui.statusbar.commandline.Command
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void execute(java.io.PrintWriter r7, java.util.List r8) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadePrimaryDisplayCommand.execute(java.io.PrintWriter, java.util.List):void");
    }

    public final void help(PrintWriter printWriter) {
        printWriter.println("shade_display_override <policyName> ");
        printWriter.println("Set the display which is holding the shade, or the policy that defines it.");
        printWriter.println();
        printWriter.println("shade_display_override policies");
        printWriter.println("Lists available policies");
        printWriter.println();
        printWriter.println("shade_display_override reset ");
        printWriter.println("Reset the display which is holding the shade.");
        printWriter.println();
        printWriter.println("shade_display_override (list|status) ");
        printWriter.println("Lists available displays and which has the shade");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ShadePrimaryDisplayCommand$$ExternalSyntheticLambda0 shadePrimaryDisplayCommand$$ExternalSyntheticLambda0 = new ShadePrimaryDisplayCommand$$ExternalSyntheticLambda0();
        shadePrimaryDisplayCommand$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("shade_display_override", shadePrimaryDisplayCommand$$ExternalSyntheticLambda0);
    }
}
