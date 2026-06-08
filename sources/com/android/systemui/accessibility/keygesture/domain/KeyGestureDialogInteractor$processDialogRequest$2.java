package com.android.systemui.accessibility.keygesture.domain;

import android.content.Intent;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyGestureDialogInteractor$processDialogRequest$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Intent $intent;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    int label;
    final /* synthetic */ KeyGestureDialogInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyGestureDialogInteractor$processDialogRequest$2(Intent intent, KeyGestureDialogInteractor keyGestureDialogInteractor, Continuation continuation) {
        super(2, continuation);
        this.$intent = intent;
        this.this$0 = keyGestureDialogInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyGestureDialogInteractor$processDialogRequest$2(this.$intent, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyGestureDialogInteractor$processDialogRequest$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        KeyGestureDialogInteractor$processDialogRequest$2 keyGestureDialogInteractor$processDialogRequest$2;
        int i;
        int i2;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int intExtra = this.$intent.getIntExtra("KEY_GESTURE_TYPE", 0);
            String stringExtra = this.$intent.getStringExtra("TARGET_NAME");
            int intExtra2 = this.$intent.getIntExtra("META_STATE", 0);
            int intExtra3 = this.$intent.getIntExtra("KEY_CODE", 0);
            int intExtra4 = this.$intent.getIntExtra("DISPLAY_ID", -1);
            this.this$0.getClass();
            if (stringExtra == null || stringExtra.length() == 0 || intExtra == 0 || intExtra2 == 0 || intExtra3 == 0 || intExtra4 == -1) {
                return null;
            }
            AccessibilityShortcutsRepositoryImpl accessibilityShortcutsRepositoryImpl = this.this$0.repository;
            this.L$0 = stringExtra;
            this.I$0 = intExtra;
            this.I$1 = intExtra2;
            this.I$2 = intExtra3;
            this.I$3 = intExtra4;
            this.label = 1;
            keyGestureDialogInteractor$processDialogRequest$2 = this;
            Object titleToContentForKeyGestureDialog = accessibilityShortcutsRepositoryImpl.getTitleToContentForKeyGestureDialog(intExtra, intExtra2, intExtra3, stringExtra, keyGestureDialogInteractor$processDialogRequest$2);
            if (titleToContentForKeyGestureDialog == coroutineSingletons) {
                return coroutineSingletons;
            }
            i = intExtra4;
            i2 = intExtra;
            str = stringExtra;
            obj = titleToContentForKeyGestureDialog;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$3;
            i2 = this.I$0;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            keyGestureDialogInteractor$processDialogRequest$2 = this;
        }
        Pair pair = (Pair) obj;
        if (pair == null) {
            return null;
        }
        String str2 = (String) pair.getFirst();
        CharSequence charSequence = (CharSequence) pair.getSecond();
        keyGestureDialogInteractor$processDialogRequest$2.this$0.repository.getClass();
        Map map = ShortcutHelperKeys.keyIcons;
        KeyGestureConfirmInfo keyGestureConfirmInfo = new KeyGestureConfirmInfo();
        keyGestureConfirmInfo.keyGestureType = i2;
        keyGestureConfirmInfo.title = str2;
        keyGestureConfirmInfo.contentText = charSequence;
        keyGestureConfirmInfo.targetName = str;
        keyGestureConfirmInfo.displayId = i;
        VarHandle.storeStoreFence();
        return keyGestureConfirmInfo;
    }
}
