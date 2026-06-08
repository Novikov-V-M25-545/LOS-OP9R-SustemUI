package com.android.wm.shell.desktopmode;

import android.graphics.Rect;
import android.os.IBinder;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ DesktopTasksController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Rect f$5;
    public /* synthetic */ boolean f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.desksTransitionObserver.addPendingTransition(new DeskTransition.AddTaskToDesk((IBinder) obj, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6));
        return Unit.INSTANCE;
    }
}
