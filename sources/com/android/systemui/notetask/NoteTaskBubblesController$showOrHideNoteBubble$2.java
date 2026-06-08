package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.infra.AndroidFuture;
import com.android.internal.infra.ServiceConnector;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NoteTaskBubblesController$showOrHideNoteBubble$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ NoteTaskBubbleExpandBehavior $bubbleExpandBehavior;
    final /* synthetic */ Icon $icon;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ UserHandle $userHandle;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NoteTaskBubblesController this$0;

    /* JADX INFO: renamed from: com.android.systemui.notetask.NoteTaskBubblesController$showOrHideNoteBubble$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ServiceConnector.VoidJob {
        public /* synthetic */ NoteTaskBubbleExpandBehavior $bubbleExpandBehavior;
        public /* synthetic */ Icon $icon;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ UserHandle $userHandle;

        public final void runNoResult(Object obj) {
            ((INoteTaskBubblesService) obj).showOrHideNoteBubble(this.$intent, this.$userHandle, this.$icon, this.$bubbleExpandBehavior);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.notetask.NoteTaskBubblesController$showOrHideNoteBubble$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements BiConsumer {
        public /* synthetic */ CoroutineScope $$this$withContext;
        public /* synthetic */ Icon $icon;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ UserHandle $userHandle;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            String str;
            Throwable th = (Throwable) obj2;
            if (th != null) {
                CoroutineScope coroutineScope = this.$$this$withContext;
                Intent intent = this.$intent;
                UserHandle userHandle = this.$userHandle;
                Icon icon = this.$icon;
                boolean z = Build.IS_DEBUGGABLE;
                String simpleName = Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                str = simpleName != null ? simpleName : "";
                if (z) {
                    Log.printlns(0, 3, str, "Failed to show notes app bubble for intent " + intent + ", user " + userHandle + ", and icon " + icon + ".", th);
                    return;
                }
                return;
            }
            CoroutineScope coroutineScope2 = this.$$this$withContext;
            Intent intent2 = this.$intent;
            UserHandle userHandle2 = this.$userHandle;
            Icon icon2 = this.$icon;
            boolean z2 = Build.IS_DEBUGGABLE;
            String simpleName2 = Reflection.getOrCreateKotlinClass(coroutineScope2.getClass()).getSimpleName();
            str = simpleName2 != null ? simpleName2 : "";
            if (z2) {
                Log.println(3, str, "Call to show notes app bubble for intent " + intent2 + ", user " + userHandle2 + ", and icon " + icon2 + " successful.");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteTaskBubblesController$showOrHideNoteBubble$2(NoteTaskBubblesController noteTaskBubblesController, Intent intent, UserHandle userHandle, Icon icon, NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior, Continuation continuation) {
        super(2, continuation);
        this.this$0 = noteTaskBubblesController;
        this.$intent = intent;
        this.$userHandle = userHandle;
        this.$icon = icon;
        this.$bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NoteTaskBubblesController$showOrHideNoteBubble$2 noteTaskBubblesController$showOrHideNoteBubble$2 = new NoteTaskBubblesController$showOrHideNoteBubble$2(this.this$0, this.$intent, this.$userHandle, this.$icon, this.$bubbleExpandBehavior, continuation);
        noteTaskBubblesController$showOrHideNoteBubble$2.L$0 = obj;
        return noteTaskBubblesController$showOrHideNoteBubble$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NoteTaskBubblesController$showOrHideNoteBubble$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ServiceConnector.Impl impl = this.this$0.serviceConnector;
        Intent intent = this.$intent;
        UserHandle userHandle = this.$userHandle;
        Icon icon = this.$icon;
        NoteTaskBubbleExpandBehavior noteTaskBubbleExpandBehavior = this.$bubbleExpandBehavior;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$intent = intent;
        anonymousClass1.$userHandle = userHandle;
        anonymousClass1.$icon = icon;
        anonymousClass1.$bubbleExpandBehavior = noteTaskBubbleExpandBehavior;
        VarHandle.storeStoreFence();
        AndroidFuture androidFuturePost = impl.post(anonymousClass1);
        Intent intent2 = this.$intent;
        UserHandle userHandle2 = this.$userHandle;
        Icon icon2 = this.$icon;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$$this$withContext = coroutineScope;
        anonymousClass2.$intent = intent2;
        anonymousClass2.$userHandle = userHandle2;
        anonymousClass2.$icon = icon2;
        VarHandle.storeStoreFence();
        return androidFuturePost.whenComplete(anonymousClass2);
    }
}
