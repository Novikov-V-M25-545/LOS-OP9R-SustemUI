package com.android.wm.shell.sysui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.UserManager;
import android.util.ArrayMap;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceControlRegistry;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellController {
    public CopyOnWriteArrayList mConfigChangeListeners;
    public Context mContext;
    public ConcurrentHashMap mDisplayImeChangeListeners;
    public DisplayInsetsController mDisplayInsetsController;
    public AnonymousClass2 mDumpCommandHandler;
    public ArrayMap mExternalInterfaceSuppliers;
    public ArrayMap mExternalInterfaces;
    public ShellInterfaceImpl mImpl;
    public AnonymousClass1 mInsetsChangeListener;
    public CopyOnWriteArrayList mKeyguardChangeListeners;
    public Configuration mLastConfiguration;
    public ShellExecutor mMainExecutor;
    public List mProfiles;
    public ShellCommandHandler mShellCommandHandler;
    public ShellInit mShellInit;
    public CopyOnWriteArrayList mUserChangeListeners;
    public Context mUserContext;
    public int mUserId;
    public UserManager mUserManager;

    /* JADX INFO: renamed from: com.android.wm.shell.sysui.ShellController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayInsetsController.OnInsetsChangedListener {
        public InsetsState mInsetsState;
        public /* synthetic */ ShellController this$0;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            ShellController shellController = this.this$0;
            InsetsState insetsState2 = this.mInsetsState;
            if (insetsState2 == insetsState) {
                return;
            }
            int i = InsetsSource.ID_IME;
            InsetsSource insetsSourcePeekSource = insetsState2.peekSource(i);
            boolean z = false;
            boolean z2 = insetsSourcePeekSource != null && insetsSourcePeekSource.isVisible();
            Rect frame = z2 ? insetsSourcePeekSource.getFrame() : null;
            InsetsSource insetsSourcePeekSource2 = insetsState.peekSource(i);
            if (insetsSourcePeekSource2 != null && insetsSourcePeekSource2.isVisible()) {
                z = true;
            }
            Rect frame2 = z ? insetsSourcePeekSource2.getFrame() : null;
            if (z2 != z) {
                shellController.onImeVisibilityChanged(z);
            }
            if (frame2 != null && !frame2.equals(frame)) {
                shellController.onImeBoundsChanged(frame2);
            }
            this.mInsetsState = insetsState;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.sysui.ShellController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ShellCommandHandler.ShellCommandActionHandler {
        public /* synthetic */ ShellController this$0;

        @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
        public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
            ShellController.m2646$$Nest$mhandleDump(this.this$0, printWriter);
            return true;
        }

        @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
        public final void printShellCommandHelp(String str, PrintWriter printWriter) {
            printWriter.println("    Dump all Window Manager Shell internal state");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShellInterfaceImpl implements ShellInterface {
        public /* synthetic */ ShellController this$0;

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void createExternalInterfaces(Bundle bundle) {
            try {
                ShellExecutor shellExecutor = this.this$0.mMainExecutor;
                ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(2);
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = bundle;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to get Shell command in 2s", e);
            }
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void dump(PrintWriter printWriter) {
            try {
                ShellExecutor shellExecutor = this.this$0.mMainExecutor;
                ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(0);
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = printWriter;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to dump the Shell in 2s", e);
            }
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final boolean handleCommand(PrintWriter printWriter, String[] strArr) {
            try {
                boolean[] zArr = new boolean[1];
                ShellExecutor shellExecutor = this.this$0.mMainExecutor;
                ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda1 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda1();
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$0 = this;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$1 = zArr;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$2 = strArr;
                shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1.f$3 = printWriter;
                VarHandle.storeStoreFence();
                shellExecutor.executeBlocking(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda1);
                return zArr[0];
            } catch (InterruptedException e) {
                throw new RuntimeException("Failed to handle Shell command in 2s", e);
            }
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void onConfigurationChanged(Configuration configuration) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(1);
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = configuration;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void onInit() {
            ShellController shellController = this.this$0;
            ShellExecutor shellExecutor = shellController.mMainExecutor;
            ShellController$$ExternalSyntheticLambda2 shellController$$ExternalSyntheticLambda2 = new ShellController$$ExternalSyntheticLambda2(3);
            shellController$$ExternalSyntheticLambda2.f$0 = shellController;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(shellController$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void onKeyguardDismissAnimationFinished() {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            ShellController$$ExternalSyntheticLambda2 shellController$$ExternalSyntheticLambda2 = new ShellController$$ExternalSyntheticLambda2(4);
            shellController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(shellController$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda5 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda5 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda5();
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda5.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda5.f$1 = z;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda5.f$2 = z2;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda5.f$3 = z3;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void onUserChanged(int i, Context context) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda3();
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$1 = i;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3.f$2 = context;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.sysui.ShellInterface
        public final void onUserProfilesChanged(List list) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2 = new ShellController$ShellInterfaceImpl$$ExternalSyntheticLambda2(3);
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$0 = this;
            shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2.f$1 = list;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(shellController$ShellInterfaceImpl$$ExternalSyntheticLambda2);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleDump, reason: not valid java name */
    public static void m2646$$Nest$mhandleDump(ShellController shellController, PrintWriter printWriter) {
        ShellCommandHandler shellCommandHandler = shellController.mShellCommandHandler;
        Iterator it = shellCommandHandler.mDumpables.keySet().iterator();
        while (it.hasNext()) {
            ((BiConsumer) shellCommandHandler.mDumpables.get((String) it.next())).accept(printWriter, "");
            printWriter.println();
        }
        SurfaceControlRegistry.dump(100, false, printWriter);
    }

    public final void addConfigurationChangeListener(ConfigurationChangeListener configurationChangeListener) {
        this.mConfigChangeListeners.remove(configurationChangeListener);
        this.mConfigChangeListeners.add(configurationChangeListener);
    }

    public final void addExternalInterface(String str, Supplier supplier, Object obj) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_INIT_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_INIT, 1169202424525373405L, 0, obj.getClass().getSimpleName(), str);
        }
        if (this.mExternalInterfaceSuppliers.containsKey(str)) {
            throw new IllegalArgumentException("Supplier with same key already exists: ".concat(str));
        }
        this.mExternalInterfaceSuppliers.put(str, supplier);
    }

    public final void addKeyguardChangeListener(KeyguardChangeListener keyguardChangeListener) {
        this.mKeyguardChangeListeners.remove(keyguardChangeListener);
        this.mKeyguardChangeListeners.add(keyguardChangeListener);
    }

    public final void addUserChangeListener(UserChangeListener userChangeListener) {
        this.mUserChangeListeners.remove(userChangeListener);
        this.mUserChangeListeners.add(userChangeListener);
        userChangeListener.onUserChanged(this.mUserId, this.mUserContext);
        userChangeListener.onUserProfilesChanged(this.mProfiles);
    }

    public void createExternalInterfaces(Bundle bundle) {
        for (int i = 0; i < this.mExternalInterfaces.size(); i++) {
            ExternalInterfaceBinder externalInterfaceBinder = (ExternalInterfaceBinder) this.mExternalInterfaces.valueAt(i);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 2855754703378921675L, 0, externalInterfaceBinder.getClass().getSimpleName());
            }
            externalInterfaceBinder.invalidate();
        }
        this.mExternalInterfaces.clear();
        for (int i2 = 0; i2 < this.mExternalInterfaceSuppliers.size(); i2++) {
            String str = (String) this.mExternalInterfaceSuppliers.keyAt(i2);
            ExternalInterfaceBinder externalInterfaceBinder2 = (ExternalInterfaceBinder) ((Supplier) this.mExternalInterfaceSuppliers.valueAt(i2)).get();
            this.mExternalInterfaces.put(str, externalInterfaceBinder2);
            bundle.putBinder(str, externalInterfaceBinder2.asBinder());
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.mLastConfiguration;
        if (configuration2 == null) {
            this.mLastConfiguration = new Configuration(configuration);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -3140463631940501752L, 0, String.valueOf(configuration));
                return;
            }
            return;
        }
        int iDiff = configuration.diff(configuration2);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 5422673531719793357L, 0, String.valueOf(configuration));
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -308891106308048671L, 0, String.valueOf(Configuration.configurationDiffToString(iDiff)));
        }
        boolean z = ((1073741824 & iDiff) == 0 && (iDiff & LineageHardwareManager.FEATURE_AUTO_CONTRAST) == 0) ? false : true;
        boolean z2 = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
        if ((iDiff & 4) == 0) {
            int i = iDiff & LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        this.mLastConfiguration.updateFrom(configuration);
        for (ConfigurationChangeListener configurationChangeListener : this.mConfigChangeListeners) {
            configurationChangeListener.onConfigurationChanged(configuration);
            if (z) {
                configurationChangeListener.onDensityOrFontScaleChanged$1();
            }
            if (z2) {
                configurationChangeListener.onThemeChanged();
            }
        }
    }

    public void onImeBoundsChanged(Rect rect) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 6711228585917822804L, 0, null);
        }
        ConcurrentHashMap concurrentHashMap = this.mDisplayImeChangeListeners;
        ShellController$$ExternalSyntheticLambda1 shellController$$ExternalSyntheticLambda1 = new ShellController$$ExternalSyntheticLambda1();
        shellController$$ExternalSyntheticLambda1.f$0 = this;
        shellController$$ExternalSyntheticLambda1.f$1 = rect;
        VarHandle.storeStoreFence();
        concurrentHashMap.forEach(shellController$$ExternalSyntheticLambda1);
    }

    public void onImeVisibilityChanged(boolean z) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -4536758676284752066L, 3, Boolean.valueOf(z));
        }
        ConcurrentHashMap concurrentHashMap = this.mDisplayImeChangeListeners;
        ShellController$$ExternalSyntheticLambda0 shellController$$ExternalSyntheticLambda0 = new ShellController$$ExternalSyntheticLambda0(0);
        shellController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        concurrentHashMap.forEach(shellController$$ExternalSyntheticLambda0);
    }

    public void onKeyguardDismissAnimationFinished() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 5111757128463758136L, 0, null);
        }
        Iterator it = this.mKeyguardChangeListeners.iterator();
        while (it.hasNext()) {
            ((KeyguardChangeListener) it.next()).onKeyguardDismissAnimationFinished();
        }
    }

    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -1112500327174164343L, 63, Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3));
        }
        Iterator it = this.mKeyguardChangeListeners.iterator();
        while (it.hasNext()) {
            ((KeyguardChangeListener) it.next()).onKeyguardVisibilityChanged(z, z2, z3);
        }
    }

    public void onUserChanged(int i, Context context) {
        if (updateCurrentUser(i, context)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, 8165881968506254140L, 1, Long.valueOf(i));
            }
            Iterator it = this.mUserChangeListeners.iterator();
            while (it.hasNext()) {
                ((UserChangeListener) it.next()).onUserChanged(i, context);
            }
        }
    }

    public void onUserProfilesChanged(List list) {
        if (Objects.equals(this.mProfiles, list)) {
            return;
        }
        this.mProfiles = list;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_SYSUI_EVENTS_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_SYSUI_EVENTS, -4504001331358256160L, 0, null);
        }
        Iterator it = this.mUserChangeListeners.iterator();
        while (it.hasNext()) {
            ((UserChangeListener) it.next()).onUserProfilesChanged(list);
        }
    }

    public final boolean updateCurrentUser(int i, Context context) {
        Context context2;
        if (this.mUserId == i && (context2 = this.mUserContext) != null && context2.getUserId() == context.getUserId()) {
            return false;
        }
        this.mUserId = i;
        this.mUserContext = context;
        return true;
    }
}
