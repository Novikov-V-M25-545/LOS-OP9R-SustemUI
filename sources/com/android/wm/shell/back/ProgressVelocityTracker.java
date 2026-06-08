package com.android.wm.shell.back;

import android.view.VelocityTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProgressVelocityTracker {
    public final VelocityTracker velocityTracker = VelocityTracker.obtain();
    public long downTime = -1;
}
