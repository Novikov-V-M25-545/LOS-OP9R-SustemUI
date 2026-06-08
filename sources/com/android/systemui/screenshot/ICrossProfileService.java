package com.android.systemui.screenshot;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ICrossProfileService extends IInterface {
    void launchIntent(Intent intent, Bundle bundle);
}
