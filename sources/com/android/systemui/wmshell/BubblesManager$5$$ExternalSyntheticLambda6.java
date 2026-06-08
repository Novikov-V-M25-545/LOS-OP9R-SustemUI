package com.android.systemui.wmshell;

import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.wmshell.BubblesManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ SysUiState f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ BubblesManager$5$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
                SysUiState sysUiState = this.f$1;
                boolean z = this.f$2;
                SysUiState flag = sysUiState.setFlag(16384L, z);
                BubblesManager bubblesManager = anonymousClass5.this$0;
                bubblesManager.mContext.getDisplayId();
                ((SysUiStateImpl) flag).commitUpdate();
                if (!z) {
                    SysUiState flag2 = sysUiState.setFlag(8388608L, false);
                    bubblesManager.mContext.getDisplayId();
                    ((SysUiStateImpl) flag2).commitUpdate();
                }
                break;
            default:
                BubblesManager.AnonymousClass5 anonymousClass52 = this.f$0;
                SysUiState flag3 = this.f$1.setFlag(8388608L, this.f$2);
                anonymousClass52.this$0.mContext.getDisplayId();
                ((SysUiStateImpl) flag3).commitUpdate();
                break;
        }
    }
}
