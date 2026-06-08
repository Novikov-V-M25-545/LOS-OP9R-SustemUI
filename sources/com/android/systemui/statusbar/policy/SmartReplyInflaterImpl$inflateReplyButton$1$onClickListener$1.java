package com.android.systemui.statusbar.policy;

import android.view.View;
import android.widget.Button;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.policy.SmartReplyView;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmartReplyInflaterImpl$inflateReplyButton$1$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ CharSequence $choiceToDeliver;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ SmartReplyView $parent;
    public /* synthetic */ int $replyIndex;
    public /* synthetic */ SmartReplyView.SmartReplies $smartReplies;
    public /* synthetic */ Button $this_apply;
    public /* synthetic */ SmartReplyInflaterImpl this$0;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SmartReplyInflaterImpl smartReplyInflaterImpl = this.this$0;
        NotificationEntry notificationEntry = this.$entry;
        SmartReplyView.SmartReplies smartReplies = this.$smartReplies;
        int i = this.$replyIndex;
        SmartReplyView smartReplyView = this.$parent;
        Button button = this.$this_apply;
        CharSequence charSequence = this.$choiceToDeliver;
        KeyguardDismissUtil keyguardDismissUtil = smartReplyInflaterImpl.keyguardDismissUtil;
        boolean z = !notificationEntry.isRowPinned();
        SmartReplyInflaterImpl$$ExternalSyntheticLambda0 smartReplyInflaterImpl$$ExternalSyntheticLambda0 = new SmartReplyInflaterImpl$$ExternalSyntheticLambda0();
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$0 = smartReplyInflaterImpl;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$1 = smartReplies;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$2 = button;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$3 = charSequence;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$4 = i;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$5 = notificationEntry;
        smartReplyInflaterImpl$$ExternalSyntheticLambda0.f$6 = smartReplyView;
        VarHandle.storeStoreFence();
        ThreadPoolExecutor threadPoolExecutor = SmartReplyStateInflaterKt.iconTaskThreadPool;
        SmartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0 smartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0 = new SmartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0();
        smartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0.function = smartReplyInflaterImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        keyguardDismissUtil.executeWhenUnlocked(smartReplyStateInflaterKt$sam$com_android_systemui_plugins_ActivityStarter_OnDismissAction$0, z, false);
    }
}
