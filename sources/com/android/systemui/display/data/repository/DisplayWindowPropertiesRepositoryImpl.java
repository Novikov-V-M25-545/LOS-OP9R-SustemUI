package com.android.systemui.display.data.repository;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.WindowManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.R;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.StandardTable;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayWindowPropertiesRepositoryImpl implements CoreStartable {
    public final CoroutineScope backgroundApplicationScope;
    public final DisplayRepositoryImpl displayRepository;
    public final Context globalContext;
    public final LayoutInflater globalLayoutInflater;
    public final WindowManager globalWindowManager;
    public final HashBasedTable properties;

    /* JADX INFO: renamed from: com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01221 implements FlowCollector {
            public /* synthetic */ DisplayWindowPropertiesRepositoryImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                HashBasedTable hashBasedTable = this.this$0.properties;
                Integer num = new Integer(iIntValue);
                hashBasedTable.getClass();
                new StandardTable.Row(hashBasedTable, num).clear();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DisplayWindowPropertiesRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow displayRemovalEvent = DisplayWindowPropertiesRepositoryImpl.this.displayRepository.displayRepositoryFromLib.getDisplayRemovalEvent();
                DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl = DisplayWindowPropertiesRepositoryImpl.this;
                C01221 c01221 = new C01221();
                c01221.this$0 = displayWindowPropertiesRepositoryImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (displayRemovalEvent.collect(c01221, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DisplayWindowPropertiesRepositoryImpl(CoroutineScope coroutineScope, Context context, WindowManager windowManager, LayoutInflater layoutInflater, DisplayRepositoryImpl displayRepositoryImpl) {
        this.backgroundApplicationScope = coroutineScope;
        this.globalContext = context;
        this.globalWindowManager = windowManager;
        this.globalLayoutInflater = layoutInflater;
        this.displayRepository = displayRepositoryImpl;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            ShadeWindowGoesAround.FLAG.isTrue();
        }
        this.properties = HashBasedTable.create();
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.write("perDisplayContexts: " + this.properties);
    }

    public final DisplayWindowProperties get(int i, int i2) {
        Object obj;
        Object obj2;
        int i3;
        DisplayWindowProperties displayWindowProperties;
        Display display = this.displayRepository.displayRepositoryFromLib.getDisplay(i);
        if (display == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        HashBasedTable hashBasedTable = this.properties;
        hashBasedTable.getClass();
        try {
            obj = hashBasedTable.rowMap().get(numValueOf);
        } catch (ClassCastException | NullPointerException unused) {
            obj = null;
        }
        Map map = (Map) obj;
        if (map == null) {
            obj2 = null;
        } else {
            try {
                obj2 = map.get(numValueOf2);
            } catch (ClassCastException | NullPointerException unused2) {
                obj2 = null;
            }
        }
        DisplayWindowProperties displayWindowProperties2 = (DisplayWindowProperties) obj2;
        if (displayWindowProperties2 != null) {
            return displayWindowProperties2;
        }
        int displayId = display.getDisplayId();
        if (displayId == 0) {
            i3 = i2;
            displayWindowProperties = new DisplayWindowProperties(displayId, i3, this.globalContext, this.globalWindowManager, this.globalLayoutInflater);
        } else {
            i3 = i2;
            Context contextCreateWindowContext = this.globalContext.createWindowContext(display, i3, Bundle.EMPTY);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            if (contextCreateWindowContext.getDisplayId() != display.getDisplayId()) {
                Log.e("DisplayWindowPropsRepo", "Returning null because the new context doesn't have the desired display id " + display.getDisplayId() + ". Display was already removed.");
                displayWindowProperties = null;
            } else {
                WindowManager windowManager = WindowManagerUtils.getWindowManager(contextCreateWindowContext);
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextCreateWindowContext);
                layoutInflaterFrom.getClass();
                displayWindowProperties = new DisplayWindowProperties(displayId, i3, contextCreateWindowContext, windowManager, layoutInflaterFrom);
            }
        }
        if (displayWindowProperties == null) {
            return null;
        }
        hashBasedTable.put(Integer.valueOf(i), Integer.valueOf(i3), displayWindowProperties);
        return displayWindowProperties;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundApplicationScope, "DisplayWindowPropertiesRepositoryImpl#start", null, null, new AnonymousClass1(null), 6);
    }
}
