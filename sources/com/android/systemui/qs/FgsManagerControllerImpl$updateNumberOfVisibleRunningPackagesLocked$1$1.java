package com.android.systemui.qs;

import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$updateNumberOfVisibleRunningPackagesLocked$1$1 implements Runnable {
    public /* synthetic */ ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 $it;
    public /* synthetic */ int $num;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.onNumberOfPackagesChanged(this.$num);
    }
}
