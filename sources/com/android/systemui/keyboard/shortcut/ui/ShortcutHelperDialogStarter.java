package com.android.systemui.keyboard.shortcut.ui;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutHelperViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperDialogStarter implements SystemUIDisplaySubcomponent$LifecycleListener {
    public ActivityStarter activityStarter;
    public ComponentSystemUIDialog dialog;
    public SystemUIDialogFactory dialogFactory;
    public Context displayContext;
    public CoroutineScope displayScope;
    public CoroutineDispatcher mainDispatcher;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass2 shortcutCustomizationDialogStarterFactory;
    public ShortcutHelperViewModel shortcutHelperViewModel;

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener
    public final void start() {
        Flow flow = this.shortcutHelperViewModel.shouldShow;
        ShortcutHelperDialogStarter$start$$inlined$map$1 shortcutHelperDialogStarter$start$$inlined$map$1 = new ShortcutHelperDialogStarter$start$$inlined$map$1();
        shortcutHelperDialogStarter$start$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        shortcutHelperDialogStarter$start$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(shortcutHelperDialogStarter$start$$inlined$map$1, this.displayScope);
    }

    public static /* synthetic */ void getDialog$annotations() {
    }
}
