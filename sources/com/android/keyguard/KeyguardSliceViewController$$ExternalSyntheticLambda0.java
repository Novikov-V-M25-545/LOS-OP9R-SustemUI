package com.android.keyguard;

import android.net.Uri;
import android.os.Handler;
import androidx.slice.Slice;
import com.android.systemui.keyguard.KeyguardSliceProvider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliceViewController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardSliceViewController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardSliceViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                KeyguardSliceViewController keyguardSliceViewController = this.f$0;
                KeyguardSliceProvider keyguardSliceProvider = (KeyguardSliceProvider) this.f$1;
                Uri uri = keyguardSliceViewController.mKeyguardSliceUri;
                Slice sliceOnBindSlice = keyguardSliceProvider.onBindSlice();
                Handler handler = keyguardSliceViewController.mHandler;
                KeyguardSliceViewController$$ExternalSyntheticLambda0 keyguardSliceViewController$$ExternalSyntheticLambda0 = new KeyguardSliceViewController$$ExternalSyntheticLambda0(1);
                keyguardSliceViewController$$ExternalSyntheticLambda0.f$0 = keyguardSliceViewController;
                keyguardSliceViewController$$ExternalSyntheticLambda0.f$1 = sliceOnBindSlice;
                VarHandle.storeStoreFence();
                handler.post(keyguardSliceViewController$$ExternalSyntheticLambda0);
                break;
            default:
                KeyguardSliceViewController keyguardSliceViewController2 = this.f$0;
                keyguardSliceViewController2.mObserver.onChanged((Slice) this.f$1);
                break;
        }
    }
}
