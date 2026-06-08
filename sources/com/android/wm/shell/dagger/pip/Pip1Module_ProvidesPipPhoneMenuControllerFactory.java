package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ImeListener;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.phone.PhonePipMenuController;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip1Module_ProvidesPipPhoneMenuControllerFactory implements Provider {
    public static PhonePipMenuController providesPipPhoneMenuController(Context context, PipBoundsState pipBoundsState, PipMediaController pipMediaController, SystemWindows systemWindows, DisplayController displayController, DisplayInsetsController displayInsetsController, PipDisplayLayoutState pipDisplayLayoutState, PipUiEventLogger pipUiEventLogger, ShellExecutor shellExecutor, Handler handler) {
        final PhonePipMenuController phonePipMenuController = new PhonePipMenuController();
        phonePipMenuController.mListeners = new ArrayList();
        PhonePipMenuController.AnonymousClass1 anonymousClass1 = new PhonePipMenuController.AnonymousClass1();
        anonymousClass1.this$0 = phonePipMenuController;
        VarHandle.storeStoreFence();
        phonePipMenuController.mMediaActionListener = anonymousClass1;
        phonePipMenuController.mContext = context;
        phonePipMenuController.mPipBoundsState = pipBoundsState;
        phonePipMenuController.mMediaController = pipMediaController;
        phonePipMenuController.mSystemWindows = systemWindows;
        phonePipMenuController.mMainExecutor = shellExecutor;
        phonePipMenuController.mMainHandler = handler;
        phonePipMenuController.mPipUiEventLogger = pipUiEventLogger;
        int i = pipDisplayLayoutState.mDisplayId;
        displayInsetsController.addInsetsChangedListener(i, new ImeListener(displayController, i) { // from class: com.android.wm.shell.pip.phone.PhonePipMenuController.2
            public AnonymousClass2(DisplayController displayController2, int i2) {
                super(displayController2, i2);
            }

            @Override // com.android.wm.shell.common.ImeListener
            public final void onImeVisibilityChanged(boolean z, int i2) {
                PhonePipMenuController.this.mIsImeVisible = z;
            }
        });
        VarHandle.storeStoreFence();
        return phonePipMenuController;
    }
}
