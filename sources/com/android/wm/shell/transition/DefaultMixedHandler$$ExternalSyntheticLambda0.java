package com.android.wm.shell.transition;

import android.os.IBinder;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedHandler$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultMixedHandler f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ DefaultMixedHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DefaultMixedHandler defaultMixedHandler = this.f$0;
                int i = this.f$1;
                IBinder iBinder = (IBinder) obj;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2427705020513597812L, 0, null);
                }
                defaultMixedHandler.mActiveTransitions.add(defaultMixedHandler.createRecentsMixedTransition(iBinder, 4, i));
                break;
            case 1:
                DefaultMixedHandler defaultMixedHandler2 = this.f$0;
                int i2 = this.f$1;
                IBinder iBinder2 = (IBinder) obj;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -7902460613169563333L, 0, null);
                }
                defaultMixedHandler2.mActiveTransitions.add(defaultMixedHandler2.createRecentsMixedTransition(iBinder2, 6, i2));
                break;
            default:
                DefaultMixedHandler defaultMixedHandler3 = this.f$0;
                int i3 = this.f$1;
                IBinder iBinder3 = (IBinder) obj;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 417213042499073320L, 0, null);
                }
                defaultMixedHandler3.mActiveTransitions.add(defaultMixedHandler3.createRecentsMixedTransition(iBinder3, 7, i3));
                break;
        }
    }
}
