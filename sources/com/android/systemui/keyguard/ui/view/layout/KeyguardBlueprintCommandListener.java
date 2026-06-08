package com.android.systemui.keyguard.ui.view.layout;

import android.text.TextUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.KeyguardBlueprintRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardBlueprintCommandListener implements CoreStartable {
    public final CommandRegistry commandRegistry;
    public final KeyguardBlueprintInteractor keyguardBlueprintInteractor;
    public final KeyguardBlueprintRepository keyguardBlueprintRepository;
    public final KeyguardLayoutManagerCommand layoutCommand;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class KeyguardLayoutManagerCommand implements Command {
        public /* synthetic */ KeyguardBlueprintCommandListener this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            boolean zApplyBlueprint;
            KeyguardBlueprintCommandListener keyguardBlueprintCommandListener = this.this$0;
            int i = 0;
            String str = (String) CollectionsKt.getOrNull(0, list);
            if (str != null && !Intrinsics.areEqual(str.toLowerCase(Locale.ROOT), "help")) {
                if (TextUtils.isDigitsOnly(str)) {
                    printWriter.println("Invalid argument! Use string ids.");
                    return;
                }
                KeyguardBlueprintInteractor keyguardBlueprintInteractor = keyguardBlueprintCommandListener.keyguardBlueprintInteractor;
                if (str.equals(((KeyguardBlueprint) keyguardBlueprintInteractor.blueprint.getValue()).getId())) {
                    keyguardBlueprintInteractor.refreshBlueprint(IntraBlueprintTransition.Type.NoTransition);
                    zApplyBlueprint = true;
                } else {
                    zApplyBlueprint = keyguardBlueprintInteractor.keyguardBlueprintRepository.applyBlueprint(str);
                }
                if (zApplyBlueprint) {
                    printWriter.println("Transition succeeded!");
                    return;
                } else {
                    printWriter.println("Invalid argument! To see available blueprint ids, run:");
                    printWriter.println("$ adb shell cmd statusbar blueprint help");
                    return;
                }
            }
            printWriter.println("Usage: $ adb shell cmd statusbar blueprint <blueprintId>");
            printWriter.println("Existing Blueprint Ids: ");
            for (Object obj : keyguardBlueprintCommandListener.keyguardBlueprintRepository.blueprintIdMap.entrySet()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                printWriter.println(i + ": " + ((Map.Entry) obj).getKey());
                i = i2;
            }
        }
    }

    public KeyguardBlueprintCommandListener(CommandRegistry commandRegistry, KeyguardBlueprintRepository keyguardBlueprintRepository, KeyguardBlueprintInteractor keyguardBlueprintInteractor) {
        this.commandRegistry = commandRegistry;
        this.keyguardBlueprintRepository = keyguardBlueprintRepository;
        this.keyguardBlueprintInteractor = keyguardBlueprintInteractor;
        KeyguardLayoutManagerCommand keyguardLayoutManagerCommand = new KeyguardLayoutManagerCommand();
        keyguardLayoutManagerCommand.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutCommand = keyguardLayoutManagerCommand;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        KeyguardBlueprintCommandListener$$ExternalSyntheticLambda0 keyguardBlueprintCommandListener$$ExternalSyntheticLambda0 = new KeyguardBlueprintCommandListener$$ExternalSyntheticLambda0();
        keyguardBlueprintCommandListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("blueprint", keyguardBlueprintCommandListener$$ExternalSyntheticLambda0);
    }
}
