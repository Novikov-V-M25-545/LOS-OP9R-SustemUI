package com.android.wm.shell.windowdecor.extension;

import android.view.View;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewKt {

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.extension.ViewKt$throttleFirstClicks$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Function1 $onClick;
        public /* synthetic */ View $this_throttleFirstClicks;

        /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.extension.ViewKt$throttleFirstClicks$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC05111 implements Runnable {
            public /* synthetic */ View $this_throttleFirstClicks;

            @Override // java.lang.Runnable
            public final void run() {
                this.$this_throttleFirstClicks.setClickable(true);
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.$onClick.invoke(this.$this_throttleFirstClicks);
            this.$this_throttleFirstClicks.setClickable(false);
            View view2 = this.$this_throttleFirstClicks;
            RunnableC05111 runnableC05111 = new RunnableC05111();
            runnableC05111.$this_throttleFirstClicks = view2;
            VarHandle.storeStoreFence();
            view2.postDelayed(runnableC05111, 500L);
        }
    }

    public static final void throttleFirstClicks(View view, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onClick = function1;
        anonymousClass1.$this_throttleFirstClicks = view;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
    }
}
