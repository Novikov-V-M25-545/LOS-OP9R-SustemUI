package com.android.systemui.keyboard.shortcut.data.repository;

import android.view.InputDevice;
import com.android.systemui.shared.hardware.InputManagerKt;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.FilteringSequence;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ShortcutHelperStateRepository$findPhysicalKeyboardId$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ShortcutHelperStateRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutHelperStateRepository$findPhysicalKeyboardId$2(ShortcutHelperStateRepository shortcutHelperStateRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shortcutHelperStateRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutHelperStateRepository$findPhysicalKeyboardId$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShortcutHelperStateRepository$findPhysicalKeyboardId$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Iterator it = InputManagerKt.getInputDeviceSequence(this.this$0.inputManager).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                next = null;
                break;
            }
            next = anonymousClass1.next();
            InputDevice inputDevice = (InputDevice) next;
            if (inputDevice.isEnabled() && inputDevice.isFullKeyboard() && !inputDevice.isVirtual()) {
                break;
            }
        }
        InputDevice inputDevice2 = (InputDevice) next;
        return new Integer(inputDevice2 != null ? inputDevice2.getId() : -1);
    }
}
