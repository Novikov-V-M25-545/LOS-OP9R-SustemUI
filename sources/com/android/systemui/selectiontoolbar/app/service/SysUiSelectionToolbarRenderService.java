package com.android.systemui.selectiontoolbar.app.service;

import android.service.selectiontoolbar.RemoteSelectionToolbar;
import android.service.selectiontoolbar.SelectionToolbarRenderService;
import android.util.IndentingPrintWriter;
import android.util.Slog;
import android.view.selectiontoolbar.ShowInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SysUiSelectionToolbarRenderService extends SelectionToolbarRenderService {
    public final Map toolbarCache = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.selectiontoolbar.app.service.SysUiSelectionToolbarRenderService$onHide$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RemoteSelectionToolbar $toolbar;
        public /* synthetic */ int $uid;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.$toolbar.hide(this.$uid);
                    break;
                default:
                    this.$toolbar.dismiss(this.$uid);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.selectiontoolbar.app.service.SysUiSelectionToolbarRenderService$onShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07621 implements Runnable {
        public /* synthetic */ ShowInfo $showInfo;
        public /* synthetic */ RemoteSelectionToolbar $toolbar;

        @Override // java.lang.Runnable
        public final void run() {
            this.$toolbar.show(this.$showInfo);
        }
    }

    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        indentingPrintWriter.print("number selectionToolbar: ");
        indentingPrintWriter.println(this.toolbarCache.size());
        indentingPrintWriter.increaseIndent();
        for (Map.Entry entry : this.toolbarCache.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            RemoteSelectionToolbar remoteSelectionToolbar = (RemoteSelectionToolbar) entry.getValue();
            indentingPrintWriter.print("uid: ");
            indentingPrintWriter.println(iIntValue);
            remoteSelectionToolbar.dump("", indentingPrintWriter);
            indentingPrintWriter.println();
        }
        indentingPrintWriter.decreaseIndent();
    }

    public final void onDismiss(int i) {
        removeAndDismissToolbar(i);
    }

    public final void onHide(int i) {
        RemoteSelectionToolbar remoteSelectionToolbar = (RemoteSelectionToolbar) this.toolbarCache.get(Integer.valueOf(i));
        if (remoteSelectionToolbar != null) {
            Executor toolbarUiExecutor = getToolbarUiExecutor();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$toolbar = remoteSelectionToolbar;
            anonymousClass1.$uid = i;
            VarHandle.storeStoreFence();
            toolbarUiExecutor.execute(anonymousClass1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onShow(int i, ShowInfo showInfo, SelectionToolbarRenderService.RemoteCallbackWrapper remoteCallbackWrapper) {
        if (((RemoteSelectionToolbar) this.toolbarCache.get(Integer.valueOf(i))) != null) {
            Slog.e("SysUiRemoteToolbarRenderService", "Do not allow multiple toolbar for the uid : " + i);
            return;
        }
        SysUiSelectionToolbarRenderService$onShow$toolbar$1 sysUiSelectionToolbarRenderService$onShow$toolbar$1 = new SysUiSelectionToolbarRenderService$onShow$toolbar$1();
        sysUiSelectionToolbarRenderService$onShow$toolbar$1.$tmp0 = this;
        VarHandle.storeStoreFence();
        SysUiSelectionToolbarRenderService$onShow$toolbar$2 sysUiSelectionToolbarRenderService$onShow$toolbar$2 = new SysUiSelectionToolbarRenderService$onShow$toolbar$2();
        sysUiSelectionToolbarRenderService$onShow$toolbar$2.$tmp0 = this;
        VarHandle.storeStoreFence();
        RemoteSelectionToolbar remoteSelectionToolbar = new RemoteSelectionToolbar(i, this, showInfo, remoteCallbackWrapper, sysUiSelectionToolbarRenderService$onShow$toolbar$1, sysUiSelectionToolbarRenderService$onShow$toolbar$2);
        this.toolbarCache.put(Integer.valueOf(i), remoteSelectionToolbar);
        Executor toolbarUiExecutor = getToolbarUiExecutor();
        RunnableC07621 runnableC07621 = new RunnableC07621();
        runnableC07621.$toolbar = remoteSelectionToolbar;
        runnableC07621.$showInfo = showInfo;
        VarHandle.storeStoreFence();
        toolbarUiExecutor.execute(runnableC07621);
    }

    public final void onUidDied(int i) {
        Slog.w("SysUiRemoteToolbarRenderService", "onUidDied for uid: " + i);
        removeAndDismissToolbar(i);
    }

    public final void removeAndDismissToolbar(int i) {
        RemoteSelectionToolbar remoteSelectionToolbar = (RemoteSelectionToolbar) this.toolbarCache.get(Integer.valueOf(i));
        if (remoteSelectionToolbar != null) {
            Executor toolbarUiExecutor = getToolbarUiExecutor();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
            anonymousClass1.$toolbar = remoteSelectionToolbar;
            anonymousClass1.$uid = i;
            VarHandle.storeStoreFence();
            toolbarUiExecutor.execute(anonymousClass1);
            this.toolbarCache.remove(Integer.valueOf(i));
        }
    }
}
