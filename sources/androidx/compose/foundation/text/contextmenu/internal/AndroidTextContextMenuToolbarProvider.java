package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuComponent;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSeparator;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuTextClassificationItem;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidTextContextMenuToolbarProvider implements TextContextMenuProvider {
    public ActionMode actionMode;
    public Function1 callbackInjector;
    public Function0 coordinatesProvider;
    public MutatorMutex mutatorMutex;
    public AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 onDataChange;
    public AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 onPositionChange;
    public SnapshotStateObserver snapshotStateObserver;
    public AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 startActionModeRunnable;
    public View view;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TextActionModeCallbackImpl {
        public AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 dataBuilder;
        public AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 positioner;
        public TextContextMenuSessionImpl session;
        public View view;

        public final boolean updateMenuItems(Menu menu) {
            int i;
            TextContextMenuData textContextMenuData = (TextContextMenuData) this.dataBuilder.invoke();
            int i2 = 0;
            if (Intrinsics.areEqual(textContextMenuData, (Object) null)) {
                return false;
            }
            menu.clear();
            List list = textContextMenuData.components;
            int size = list.size();
            int i3 = 0;
            int i4 = 1;
            int i5 = 1;
            while (i3 < size) {
                TextContextMenuComponent textContextMenuComponent = (TextContextMenuComponent) list.get(i3);
                if (textContextMenuComponent instanceof TextContextMenuItem) {
                    i = i4 + 1;
                    TextContextMenuItem textContextMenuItem = (TextContextMenuItem) textContextMenuComponent;
                    MenuItem menuItemAdd = menu.add(i5, i4, i4, textContextMenuItem.label);
                    menuItemAdd.setShowAsAction(2);
                    AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0();
                    androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0.f$0 = textContextMenuItem;
                    androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0.f$1 = this;
                    VarHandle.storeStoreFence();
                    menuItemAdd.setOnMenuItemClickListener(androidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0);
                } else if (textContextMenuComponent instanceof TextContextMenuTextClassificationItem) {
                    i = i4 + 1;
                    Context context = this.view.getContext();
                    TextContextMenuTextClassificationItem textContextMenuTextClassificationItem = (TextContextMenuTextClassificationItem) textContextMenuComponent;
                    TextClassification textClassification = textContextMenuTextClassificationItem.textClassification;
                    int i6 = textContextMenuTextClassificationItem.index;
                    if (i6 < 0) {
                        MenuItem menuItemAdd2 = menu.add(R.id.textAssist, R.id.textAssist, i4, textClassification.getLabel());
                        menuItemAdd2.setShowAsAction(2);
                        menuItemAdd2.setIcon(textClassification.getIcon());
                        TextToolbarHelperApi28$$ExternalSyntheticLambda0 textToolbarHelperApi28$$ExternalSyntheticLambda0 = new TextToolbarHelperApi28$$ExternalSyntheticLambda0();
                        textToolbarHelperApi28$$ExternalSyntheticLambda0.f$0 = context;
                        textToolbarHelperApi28$$ExternalSyntheticLambda0.f$1 = textClassification;
                        VarHandle.storeStoreFence();
                        menuItemAdd2.setOnMenuItemClickListener(textToolbarHelperApi28$$ExternalSyntheticLambda0);
                    } else {
                        int i7 = i6 == 0 ? 1 : i2;
                        RemoteAction remoteAction = textClassification.getActions().get(i6);
                        MenuItem menuItemAdd3 = menu.add(R.id.textAssist, i7 != 0 ? 16908353 : i2, i4, remoteAction.getTitle());
                        menuItemAdd3.setShowAsAction(i7 == 0 ? 0 : 2);
                        if (i7 != 0 || remoteAction.shouldShowIcon()) {
                            menuItemAdd3.setIcon(remoteAction.getIcon().loadDrawable(context));
                        }
                        TextToolbarHelperApi28$$ExternalSyntheticLambda1 textToolbarHelperApi28$$ExternalSyntheticLambda1 = new TextToolbarHelperApi28$$ExternalSyntheticLambda1();
                        textToolbarHelperApi28$$ExternalSyntheticLambda1.f$0 = remoteAction;
                        VarHandle.storeStoreFence();
                        menuItemAdd3.setOnMenuItemClickListener(textToolbarHelperApi28$$ExternalSyntheticLambda1);
                    }
                } else {
                    if (textContextMenuComponent instanceof TextContextMenuSeparator) {
                        i5++;
                    }
                    i3++;
                    i2 = 0;
                }
                i4 = i;
                i3++;
                i2 = 0;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TextContextMenuSessionImpl implements TextContextMenuSession {
        public BufferedChannel channel;

        @Override // androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession
        public final void close() {
            this.channel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider$showTextContextMenu$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ TextContextMenuDataProvider $dataProvider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TextContextMenuDataProvider textContextMenuDataProvider, Continuation continuation) {
            super(1, continuation);
            this.$dataProvider = textContextMenuDataProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AndroidTextContextMenuToolbarProvider.this.new AnonymousClass2(this.$dataProvider, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActionMode actionMode;
            TextActionModeCallbackImpl textActionModeCallbackImpl;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            int i2 = 1;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TextContextMenuSessionImpl textContextMenuSessionImpl = new TextContextMenuSessionImpl();
                    BufferedChannel bufferedChannelChannel$default = ChannelKt.Channel$default(0, 7, null);
                    textContextMenuSessionImpl.channel = bufferedChannelChannel$default;
                    VarHandle.storeStoreFence();
                    AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = AndroidTextContextMenuToolbarProvider.this;
                    TextContextMenuDataProvider textContextMenuDataProvider = this.$dataProvider;
                    androidTextContextMenuToolbarProvider.getClass();
                    AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(0);
                    androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$0 = androidTextContextMenuToolbarProvider;
                    androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$1 = textContextMenuDataProvider;
                    VarHandle.storeStoreFence();
                    AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(i2);
                    androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32.f$0 = androidTextContextMenuToolbarProvider;
                    androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32.f$1 = textContextMenuDataProvider;
                    VarHandle.storeStoreFence();
                    View view = androidTextContextMenuToolbarProvider.view;
                    TextActionModeCallbackImpl textActionModeCallbackImpl2 = new TextActionModeCallbackImpl();
                    textActionModeCallbackImpl2.session = textContextMenuSessionImpl;
                    textActionModeCallbackImpl2.dataBuilder = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3;
                    textActionModeCallbackImpl2.positioner = androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda32;
                    textActionModeCallbackImpl2.view = view;
                    VarHandle.storeStoreFence();
                    Function1 function1 = androidTextContextMenuToolbarProvider.callbackInjector;
                    if (function1 != null && (textActionModeCallbackImpl = (TextActionModeCallbackImpl) function1.invoke(textActionModeCallbackImpl2)) != null) {
                        textActionModeCallbackImpl2 = textActionModeCallbackImpl;
                    }
                    Looper looperMyLooper = Looper.myLooper();
                    Handler handler = AndroidTextContextMenuToolbarProvider.this.view.getHandler();
                    if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider2 = AndroidTextContextMenuToolbarProvider.this;
                        AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 = androidTextContextMenuToolbarProvider2.startActionModeRunnable;
                        if (androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 == null) {
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 = new AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0();
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0.f$0 = androidTextContextMenuToolbarProvider2;
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0.f$1 = textActionModeCallbackImpl2;
                            androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0.f$2 = textContextMenuSessionImpl;
                            VarHandle.storeStoreFence();
                            androidTextContextMenuToolbarProvider2.startActionModeRunnable = androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0;
                        }
                        androidTextContextMenuToolbarProvider2.view.post(androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0);
                    } else {
                        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider3 = AndroidTextContextMenuToolbarProvider.this;
                        View view2 = androidTextContextMenuToolbarProvider3.view;
                        FloatingTextActionModeCallback floatingTextActionModeCallback = new FloatingTextActionModeCallback();
                        floatingTextActionModeCallback.textActionModeCallback = textActionModeCallbackImpl2;
                        VarHandle.storeStoreFence();
                        ActionMode actionModeStartActionMode = view2.startActionMode(floatingTextActionModeCallback, 1);
                        if (actionModeStartActionMode == null) {
                            return unit;
                        }
                        androidTextContextMenuToolbarProvider3.actionMode = actionModeStartActionMode;
                    }
                    this.label = 1;
                    Object objReceive = bufferedChannelChannel$default.receive(this);
                    if (objReceive != coroutineSingletons) {
                        objReceive = unit;
                    }
                    if (objReceive == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (actionMode != null) {
                    actionMode.finish();
                }
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider4 = AndroidTextContextMenuToolbarProvider.this;
                AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda02 = androidTextContextMenuToolbarProvider4.startActionModeRunnable;
                if (androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda02 != null) {
                    androidTextContextMenuToolbarProvider4.view.removeCallbacks(androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda02);
                }
                AndroidTextContextMenuToolbarProvider.this.actionMode = null;
                return unit;
            } finally {
                AndroidTextContextMenuToolbarProvider.this.snapshotStateObserver.clear();
                actionMode = AndroidTextContextMenuToolbarProvider.this.actionMode;
                if (actionMode != null) {
                    actionMode.finish();
                }
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider5 = AndroidTextContextMenuToolbarProvider.this;
                AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda03 = androidTextContextMenuToolbarProvider5.startActionModeRunnable;
                if (androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda03 != null) {
                    androidTextContextMenuToolbarProvider5.view.removeCallbacks(androidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda03);
                }
                AndroidTextContextMenuToolbarProvider.this.actionMode = null;
            }
        }
    }

    public final Object observeReadsAndGet(Object obj, Function1 function1, Function0 function0) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        SnapshotStateObserver snapshotStateObserver = this.snapshotStateObserver;
        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(3);
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$0 = ref$ObjectRef;
        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$1 = function0;
        VarHandle.storeStoreFence();
        snapshotStateObserver.observeReads(obj, function1, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3);
        Object obj2 = ref$ObjectRef.element;
        return obj2 == null ? Unit.INSTANCE : obj2;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider
    public final Object showTextContextMenu(TextContextMenuDataProvider textContextMenuDataProvider, SuspendLambda suspendLambda) {
        Object objMutate = this.mutatorMutex.mutate(MutatePriority.Default, new AnonymousClass2(textContextMenuDataProvider, null), suspendLambda);
        return objMutate == CoroutineSingletons.COROUTINE_SUSPENDED ? objMutate : Unit.INSTANCE;
    }
}
