package com.android.systemui.util.concurrency;

import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageRouterImpl implements MessageRouter {
    public Map mDataMessageCancelers;
    public Map mDataMessageListenerMap;
    public DelayableExecutor mDelayableExecutor;
    public Map mIdMessageCancelers;
    public Map mSimpleMessageListenerMap;

    public final void cancelMessages(int i) {
        synchronized (this.mIdMessageCancelers) {
            try {
                if (this.mIdMessageCancelers.containsKey(Integer.valueOf(i))) {
                    Iterator it = ((List) this.mIdMessageCancelers.get(Integer.valueOf(i))).iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    this.mIdMessageCancelers.remove(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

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
    public final void sendMessageDelayed(int i, long j) {
        DelayableExecutor delayableExecutor = this.mDelayableExecutor;
        MessageRouterImpl$$ExternalSyntheticLambda1 messageRouterImpl$$ExternalSyntheticLambda1 = new MessageRouterImpl$$ExternalSyntheticLambda1();
        messageRouterImpl$$ExternalSyntheticLambda1.f$0 = this;
        messageRouterImpl$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = delayableExecutor.executeDelayed(messageRouterImpl$$ExternalSyntheticLambda1, j);
        synchronized (this.mIdMessageCancelers) {
            ((HashMap) this.mIdMessageCancelers).putIfAbsent(Integer.valueOf(i), new ArrayList());
            ((List) this.mIdMessageCancelers.get(Integer.valueOf(i))).add(executionTokenExecuteDelayed);
        }
    }
}
