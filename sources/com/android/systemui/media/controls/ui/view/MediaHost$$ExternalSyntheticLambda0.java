package com.android.systemui.media.controls.ui.view;

import android.os.Trace;
import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.controls.ui.controller.MediaViewController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaHost$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaHost f$0;
    public /* synthetic */ int f$1;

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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaHost mediaHost = this.f$0;
        int i = this.f$1;
        MediaHostStatesManager mediaHostStatesManager = mediaHost.mediaHostStatesManager;
        MediaHost.MediaHostStateHolder mediaHostStateHolder = mediaHost.state;
        mediaHostStatesManager.getClass();
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "MediaHostStatesManager#updateHostState");
        }
        try {
            if (!mediaHostStateHolder.equals((MediaHostState) mediaHostStatesManager.mediaHostStates.get(Integer.valueOf(i)))) {
                MediaHost.MediaHostStateHolder mediaHostStateHolderCopy = mediaHostStateHolder.copy();
                mediaHostStatesManager.mediaHostStates.put(Integer.valueOf(i), mediaHostStateHolderCopy);
                mediaHostStatesManager.updateCarouselDimensions(i, mediaHostStateHolder);
                Iterator it = mediaHostStatesManager.controllers.iterator();
                while (it.hasNext()) {
                    ((MediaViewController) it.next()).stateCallback.onHostStateChanged(i, mediaHostStateHolderCopy);
                }
                Iterator it2 = mediaHostStatesManager.callbacks.iterator();
                while (it2.hasNext()) {
                    ((MediaHostStatesManager.Callback) it2.next()).onHostStateChanged(i, mediaHostStateHolderCopy);
                }
            }
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }
}
