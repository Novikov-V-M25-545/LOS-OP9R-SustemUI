package com.android.systemui.keyboard.shortcut;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperStateRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperCoreStartable implements CoreStartable {
    public final ActivityStarter activityStarter;
    public final CoroutineScope backgroundScope;
    public final BroadcastDispatcher broadcastDispatcher;
    public final CommandQueue commandQueue;
    public final CustomInputGesturesRepository customInputGesturesRepository;
    public final ShortcutHelperStateRepository stateRepository;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable$start$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements CommandQueue.Callbacks {
        public /* synthetic */ ShortcutHelperCoreStartable this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void dismissKeyboardShortcutsMenu() {
            this.this$0.stateRepository.hide();
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void toggleKeyboardShortcutsMenu(int i) {
            ShortcutHelperCoreStartable shortcutHelperCoreStartable = this.this$0;
            ShortcutHelperCoreStartable$toggleShortcutHelper$1 shortcutHelperCoreStartable$toggleShortcutHelper$1 = new ShortcutHelperCoreStartable$toggleShortcutHelper$1(shortcutHelperCoreStartable, Integer.valueOf(i), null);
            ActivityStarter activityStarter = shortcutHelperCoreStartable.activityStarter;
            ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1 shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1 = new ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1();
            shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1.this$0 = shortcutHelperCoreStartable;
            shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1.$action = shortcutHelperCoreStartable$toggleShortcutHelper$1;
            VarHandle.storeStoreFence();
            activityStarter.dismissKeyguardThenExecute(shortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$1, ShortcutHelperCoreStartable$dismissKeyguardThenPerformShortcutHelperAction$2.INSTANCE, true);
        }
    }

    public ShortcutHelperCoreStartable(CommandQueue commandQueue, BroadcastDispatcher broadcastDispatcher, ShortcutHelperStateRepository shortcutHelperStateRepository, ActivityStarter activityStarter, CoroutineScope coroutineScope, CustomInputGesturesRepository customInputGesturesRepository) {
        this.commandQueue = commandQueue;
        this.broadcastDispatcher = broadcastDispatcher;
        this.stateRepository = shortcutHelperStateRepository;
        this.activityStarter = activityStarter;
        this.backgroundScope = coroutineScope;
        this.customInputGesturesRepository = customInputGesturesRepository;
    }

    public final void registerBroadcastReceiver(String str, final Function0 function0) {
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.keyboard.shortcut.ShortcutHelperCoreStartable.registerBroadcastReceiver.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                function0.invoke();
            }
        }, new IntentFilter(str), null, UserHandle.ALL, 3, 36);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda0 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(0);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("com.android.intent.action.SHOW_KEYBOARD_SHORTCUTS", shortcutHelperCoreStartable$$ExternalSyntheticLambda0);
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda02 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(1);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("com.android.intent.action.DISMISS_KEYBOARD_SHORTCUTS", shortcutHelperCoreStartable$$ExternalSyntheticLambda02);
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda03 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(2);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("android.intent.action.CLOSE_SYSTEM_DIALOGS", shortcutHelperCoreStartable$$ExternalSyntheticLambda03);
        ShortcutHelperCoreStartable$$ExternalSyntheticLambda0 shortcutHelperCoreStartable$$ExternalSyntheticLambda04 = new ShortcutHelperCoreStartable$$ExternalSyntheticLambda0(3);
        shortcutHelperCoreStartable$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        registerBroadcastReceiver("android.intent.action.USER_SWITCHED", shortcutHelperCoreStartable$$ExternalSyntheticLambda04);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass5);
    }
}
