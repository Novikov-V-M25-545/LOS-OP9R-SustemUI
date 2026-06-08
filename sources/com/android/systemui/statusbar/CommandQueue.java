package com.android.systemui.statusbar;

import android.R;
import android.app.ITransientNotificationCallback;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.biometrics.IBiometricSysuiReceiver;
import android.hardware.biometrics.PromptInfo;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.media.INearbyMediaDevicesProvider;
import android.media.MediaRoute2Info;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Pair;
import android.util.SparseArray;
import android.view.KeyEvent;
import com.android.internal.os.SomeArgs;
import com.android.internal.statusbar.DisableStates;
import com.android.internal.statusbar.IAddTileResultCallback;
import com.android.internal.statusbar.IStatusBar;
import com.android.internal.statusbar.IUndoMediaTransferCallback;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.internal.util.GcUtils;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.CallbackController;
import dagger.Lazy;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CommandQueue extends IStatusBar.Stub implements CallbackController {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final List mCallbacks;
    public final Context mContext;
    public final SparseArray mDisplayDisabled;
    public final DisplayTracker mDisplayTracker;
    public final DisplayTracker.Callback mDisplayTrackerCallback;
    public final DumpHandler mDumpHandler;
    public final H mHandler;
    public int mLastUpdatedImeDisplayId;
    public final Object mLock;
    public final Lazy mPowerInteractor;
    public final CommandRegistry mRegistry;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.CommandQueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayTracker.Callback {
        public /* synthetic */ CommandQueue this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayRemoved(int i) {
            synchronized (this.this$0.mLock) {
                this.this$0.mDisplayDisabled.remove(i);
            }
            Iterator it = ((CopyOnWriteArrayList) this.this$0.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callbacks) it.next()).onDisplayRemoved(i);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.CommandQueue$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends Thread {
        public final /* synthetic */ int $r8$classId = 1;
        public final /* synthetic */ String[] val$args;
        public final /* synthetic */ ParcelFileDescriptor val$pfd;
        public final /* synthetic */ Object val$pw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PrintWriter printWriter, String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
            super("Sysui.passThroughShellCommand");
            this.val$pw = printWriter;
            this.val$args = strArr;
            this.val$pfd = parcelFileDescriptor;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        CommandRegistry commandRegistry = CommandQueue.this.mRegistry;
                        if (commandRegistry != null) {
                            commandRegistry.onShellCommand((PrintWriter) this.val$pw, this.val$args);
                        }
                        try {
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    } finally {
                        ((PrintWriter) this.val$pw).flush();
                        try {
                            this.val$pfd.close();
                            break;
                        } catch (Exception unused2) {
                        }
                    }
                default:
                    try {
                        if (CommandQueue.this.mDumpHandler != null) {
                            CommandQueue.this.mDumpHandler.dump((FileDescriptor) this.val$pw, new PrintWriter(new CommandQueue$3$1()), this.val$args);
                        }
                        try {
                            this.val$pfd.close();
                            return;
                        } catch (Exception unused3) {
                            return;
                        }
                    } finally {
                        try {
                            this.val$pfd.close();
                            break;
                        } catch (Exception unused4) {
                        }
                    }
                    break;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(FileDescriptor fileDescriptor, String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
            super("Sysui.dumpProto");
            this.val$pw = fileDescriptor;
            this.val$args = strArr;
            this.val$pfd = parcelFileDescriptor;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i;
            boolean z;
            int i2 = message.what & (-65536);
            CommandQueue commandQueue = CommandQueue.this;
            switch (i2) {
                case 65536:
                    int i3 = message.arg1;
                    if (i3 == 1) {
                        Pair pair = (Pair) message.obj;
                        Iterator it = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                        while (it.hasNext()) {
                            ((Callbacks) it.next()).setIcon((String) pair.first, (StatusBarIcon) pair.second);
                        }
                        break;
                    } else if (i3 == 2) {
                        Iterator it2 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                        while (it2.hasNext()) {
                            ((Callbacks) it2.next()).removeIcon((String) message.obj);
                        }
                        break;
                    }
                    break;
                case LineageHardwareManager.FEATURE_COLOR_BALANCE /* 131072 */:
                    SomeArgs someArgs = (SomeArgs) message.obj;
                    Iterator it3 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it3.hasNext()) {
                        ((Callbacks) it3.next()).disable(someArgs.argi1, someArgs.argi2, someArgs.argi3, someArgs.argi4 != 0);
                    }
                    break;
                case 196608:
                    Iterator it4 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it4.hasNext()) {
                        ((Callbacks) it4.next()).animateExpandNotificationsPanel();
                    }
                    break;
                case LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT /* 262144 */:
                    Iterator it5 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it5.hasNext()) {
                        ((Callbacks) it5.next()).animateCollapsePanels(message.arg1, message.arg2 != 0);
                    }
                    break;
                case 327680:
                    Iterator it6 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it6.hasNext()) {
                        ((Callbacks) it6.next()).animateExpandSettingsPanel((String) message.obj);
                    }
                    break;
                case 393216:
                    SomeArgs someArgs2 = (SomeArgs) message.obj;
                    Iterator it7 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it7.hasNext()) {
                        ((Callbacks) it7.next()).onSystemBarAttributesChanged(someArgs2.argi1, someArgs2.argi2, (AppearanceRegion[]) someArgs2.arg1, someArgs2.argi3 == 1, someArgs2.argi4, someArgs2.argi5, (String) someArgs2.arg3, (LetterboxDetails[]) someArgs2.arg4);
                    }
                    someArgs2.recycle();
                    break;
                case 458752:
                    Iterator it8 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it8.hasNext()) {
                        ((Callbacks) it8.next()).onDisplayAddSystemDecorations(message.arg1);
                    }
                    break;
                case LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES /* 524288 */:
                    SomeArgs someArgs3 = (SomeArgs) message.obj;
                    int i4 = someArgs3.argi1;
                    int i5 = someArgs3.argi2;
                    int i6 = someArgs3.argi3;
                    boolean z2 = someArgs3.argi4 != 0;
                    int i7 = CommandQueue.$r8$clinit;
                    if (i4 != -1) {
                        if ((!UserManager.isVisibleBackgroundUsersEnabled() || !commandQueue.mContext.getResources().getBoolean(R.bool.config_perDisplayFocusEnabled)) && (i = commandQueue.mLastUpdatedImeDisplayId) != i4 && i != -1) {
                            Iterator it9 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                            while (it9.hasNext()) {
                                ((Callbacks) it9.next()).setImeWindowStatus(commandQueue.mLastUpdatedImeDisplayId, 0, 0, false);
                            }
                        }
                        Iterator it10 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                        while (it10.hasNext()) {
                            ((Callbacks) it10.next()).setImeWindowStatus(i4, i5, i6, z2);
                        }
                        commandQueue.mLastUpdatedImeDisplayId = i4;
                        break;
                    }
                    break;
                case 589824:
                    Iterator it11 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it11.hasNext()) {
                        ((Callbacks) it11.next()).toggleRecentApps();
                    }
                    break;
                case 655360:
                    Iterator it12 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it12.hasNext()) {
                        ((Callbacks) it12.next()).preloadRecentApps();
                    }
                    break;
                case 720896:
                    Iterator it13 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it13.hasNext()) {
                        ((Callbacks) it13.next()).cancelPreloadRecentApps();
                    }
                    break;
                case 786432:
                    Iterator it14 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it14.hasNext()) {
                        ((Callbacks) it14.next()).setWindowState(message.arg1, message.arg2, ((Integer) message.obj).intValue());
                    }
                    break;
                case 851968:
                    Iterator it15 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it15.hasNext()) {
                        ((Callbacks) it15.next()).showRecentApps(message.arg1 != 0);
                    }
                    break;
                case 917504:
                    Iterator it16 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it16.hasNext()) {
                        ((Callbacks) it16.next()).hideRecentApps(message.arg1 != 0, message.arg2 != 0);
                    }
                    break;
                case 1179648:
                    Iterator it17 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it17.hasNext()) {
                        ((Callbacks) it17.next()).showScreenPinningRequest(message.arg1);
                    }
                    break;
                case 1245184:
                    Iterator it18 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it18.hasNext()) {
                        ((Callbacks) it18.next()).appTransitionPending(message.arg1, message.arg2 != 0);
                    }
                    break;
                case 1310720:
                    Iterator it19 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it19.hasNext()) {
                        ((Callbacks) it19.next()).appTransitionCancelled(message.arg1);
                    }
                    break;
                case 1376256:
                    SomeArgs someArgs4 = (SomeArgs) message.obj;
                    Iterator it20 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it20.hasNext()) {
                        ((Callbacks) it20.next()).appTransitionStarting(someArgs4.argi1, ((Long) someArgs4.arg1).longValue(), ((Long) someArgs4.arg2).longValue(), someArgs4.argi2 != 0);
                    }
                    break;
                case 1441792:
                    Iterator it21 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it21.hasNext()) {
                        ((Callbacks) it21.next()).showAssistDisclosure();
                    }
                    break;
                case 1507328:
                    Iterator it22 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it22.hasNext()) {
                        ((Callbacks) it22.next()).startAssist((Bundle) message.obj);
                    }
                    break;
                case 1572864:
                    Iterator it23 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it23.hasNext()) {
                        ((Callbacks) it23.next()).onCameraLaunchGestureDetected(message.arg1);
                    }
                    break;
                case 1638400:
                    Iterator it24 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it24.hasNext()) {
                        ((Callbacks) it24.next()).toggleKeyboardShortcutsMenu(message.arg1);
                    }
                    break;
                case 1703936:
                    Iterator it25 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it25.hasNext()) {
                        ((Callbacks) it25.next()).showPictureInPictureMenu();
                    }
                    break;
                case 1769472:
                    SomeArgs someArgs5 = (SomeArgs) message.obj;
                    Iterator it26 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it26.hasNext()) {
                        ((Callbacks) it26.next()).addQsTileToFrontOrEnd((ComponentName) someArgs5.arg1, ((Boolean) someArgs5.arg2).booleanValue());
                    }
                    someArgs5.recycle();
                    break;
                case 1835008:
                    Iterator it27 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it27.hasNext()) {
                        ((Callbacks) it27.next()).remQsTile((ComponentName) message.obj);
                    }
                    break;
                case 1900544:
                    Iterator it28 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it28.hasNext()) {
                        ((Callbacks) it28.next()).clickTile((ComponentName) message.obj);
                    }
                    break;
                case 1966080:
                    Iterator it29 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it29.hasNext()) {
                        ((Callbacks) it29.next()).getClass();
                    }
                    break;
                case 2031616:
                    Iterator it30 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it30.hasNext()) {
                        ((Callbacks) it30.next()).appTransitionFinished(message.arg1);
                    }
                    break;
                case LineageHardwareManager.FEATURE_ANTI_FLICKER /* 2097152 */:
                    Iterator it31 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it31.hasNext()) {
                        ((Callbacks) it31.next()).dismissKeyboardShortcutsMenu();
                    }
                    break;
                case 2162688:
                    Iterator it32 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it32.hasNext()) {
                        ((Callbacks) it32.next()).handleSystemKey((KeyEvent) message.obj);
                    }
                    break;
                case 2228224:
                    Iterator it33 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it33.hasNext()) {
                        ((Callbacks) it33.next()).handleShowGlobalActionsMenu();
                    }
                    break;
                case 2293760:
                    Iterator it34 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it34.hasNext()) {
                        ((Callbacks) it34.next()).toggleNotificationsPanel();
                    }
                    break;
                case 2359296:
                    Iterator it35 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it35.hasNext()) {
                        ((Callbacks) it35.next()).handleShowShutdownUi(message.arg1 != 0, (String) message.obj, message.arg2 != 0);
                    }
                    break;
                case 2424832:
                    Iterator it36 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it36.hasNext()) {
                        ((Callbacks) it36.next()).setTopAppHidesStatusBar(message.arg1 != 0);
                    }
                    break;
                case 2490368:
                    Iterator it37 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it37.hasNext()) {
                        ((Callbacks) it37.next()).onRotationProposal(message.arg1, message.arg2 != 0);
                    }
                    break;
                case 2555904:
                    commandQueue.mHandler.removeMessages(2752512);
                    commandQueue.mHandler.removeMessages(2686976);
                    commandQueue.mHandler.removeMessages(2621440);
                    SomeArgs someArgs6 = (SomeArgs) message.obj;
                    Iterator it38 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it38.hasNext()) {
                        ((Callbacks) it38.next()).showAuthenticationDialog((PromptInfo) someArgs6.arg1, (IBiometricSysuiReceiver) someArgs6.arg2, (int[]) someArgs6.arg3, ((Boolean) someArgs6.arg4).booleanValue(), ((Boolean) someArgs6.arg5).booleanValue(), someArgs6.argi1, someArgs6.argl1, (String) someArgs6.arg6, someArgs6.argl2);
                    }
                    someArgs6.recycle();
                    break;
                case 2621440:
                    SomeArgs someArgs7 = (SomeArgs) message.obj;
                    Iterator it39 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it39.hasNext()) {
                        ((Callbacks) it39.next()).onBiometricAuthenticated(someArgs7.argi1);
                    }
                    someArgs7.recycle();
                    break;
                case 2686976:
                    SomeArgs someArgs8 = (SomeArgs) message.obj;
                    Iterator it40 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it40.hasNext()) {
                        ((Callbacks) it40.next()).onBiometricHelp(someArgs8.argi1, (String) someArgs8.arg1);
                    }
                    someArgs8.recycle();
                    break;
                case 2752512:
                    SomeArgs someArgs9 = (SomeArgs) message.obj;
                    Iterator it41 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it41.hasNext()) {
                        ((Callbacks) it41.next()).onBiometricError(someArgs9.argi1, someArgs9.argi2, someArgs9.argi3);
                    }
                    someArgs9.recycle();
                    break;
                case 2818048:
                    SomeArgs someArgs10 = (SomeArgs) message.obj;
                    Iterator it42 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it42.hasNext()) {
                        ((Callbacks) it42.next()).hideAuthenticationDialog(someArgs10.argl1);
                    }
                    someArgs10.recycle();
                    break;
                case 2883584:
                    Iterator it43 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it43.hasNext()) {
                        ((Callbacks) it43.next()).showWirelessChargingAnimation(message.arg1);
                    }
                    break;
                case 2949120:
                    Iterator it44 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it44.hasNext()) {
                        ((Callbacks) it44.next()).showPinningEnterExitToast(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case 3014656:
                    Iterator it45 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it45.hasNext()) {
                        ((Callbacks) it45.next()).showPinningEscapeToast();
                    }
                    break;
                case 3080192:
                    Iterator it46 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it46.hasNext()) {
                        ((Callbacks) it46.next()).onRecentsAnimationStateChanged(message.arg1 > 0);
                    }
                    break;
                case 3145728:
                    SomeArgs someArgs11 = (SomeArgs) message.obj;
                    int i8 = someArgs11.argi1;
                    int i9 = someArgs11.argi2;
                    z = someArgs11.argi3 != 0;
                    someArgs11.recycle();
                    Iterator it47 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it47.hasNext()) {
                        ((Callbacks) it47.next()).showTransient(i8, i9, z);
                    }
                    break;
                case 3211264:
                    SomeArgs someArgs12 = (SomeArgs) message.obj;
                    int i10 = someArgs12.argi1;
                    int i11 = someArgs12.argi2;
                    someArgs12.recycle();
                    Iterator it48 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it48.hasNext()) {
                        ((Callbacks) it48.next()).abortTransient(i10, i11);
                    }
                    break;
                case 3276800:
                    Iterator it49 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it49.hasNext()) {
                        ((Callbacks) it49.next()).showInattentiveSleepWarning();
                    }
                    break;
                case 3342336:
                    Iterator it50 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it50.hasNext()) {
                        ((Callbacks) it50.next()).dismissInattentiveSleepWarning(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case 3407872:
                    SomeArgs someArgs13 = (SomeArgs) message.obj;
                    String str = (String) someArgs13.arg1;
                    IBinder iBinder = (IBinder) someArgs13.arg2;
                    CharSequence charSequence = (CharSequence) someArgs13.arg3;
                    IBinder iBinder2 = (IBinder) someArgs13.arg4;
                    ITransientNotificationCallback iTransientNotificationCallback = (ITransientNotificationCallback) someArgs13.arg5;
                    int i12 = someArgs13.argi1;
                    int i13 = someArgs13.argi2;
                    int i14 = someArgs13.argi3;
                    Iterator it51 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it51.hasNext()) {
                        ((Callbacks) it51.next()).showToast(i12, str, iBinder, charSequence, iBinder2, i13, iTransientNotificationCallback, i14);
                    }
                    break;
                case 3473408:
                    SomeArgs someArgs14 = (SomeArgs) message.obj;
                    String str2 = (String) someArgs14.arg1;
                    IBinder iBinder3 = (IBinder) someArgs14.arg2;
                    Iterator it52 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it52.hasNext()) {
                        ((Callbacks) it52.next()).hideToast(str2, iBinder3);
                    }
                    break;
                case 3538944:
                    for (Callbacks callbacks : (CopyOnWriteArrayList) commandQueue.mCallbacks) {
                        ((Boolean) message.obj).getClass();
                        callbacks.getClass();
                    }
                    break;
                case 3604480:
                    Iterator it53 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it53.hasNext()) {
                        ((Callbacks) it53.next()).suppressAmbientDisplay(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case 3670016:
                    Iterator it54 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it54.hasNext()) {
                        ((Callbacks) it54.next()).requestMagnificationConnection(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case 3801088:
                    Iterator it55 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it55.hasNext()) {
                        ((Callbacks) it55.next()).onEmergencyActionLaunchGestureDetected();
                    }
                    break;
                case 3866624:
                    Iterator it56 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it56.hasNext()) {
                        ((Callbacks) it56.next()).setNavigationBarLumaSamplingEnabled(message.arg1, message.arg2 != 0);
                    }
                    break;
                case 3932160:
                    Iterator it57 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it57.hasNext()) {
                        ((Callbacks) it57.next()).setUdfpsRefreshRateCallback((IUdfpsRefreshRateRequestCallback) message.obj);
                    }
                    break;
                case 3997696:
                    SomeArgs someArgs15 = (SomeArgs) message.obj;
                    ComponentName componentName = (ComponentName) someArgs15.arg1;
                    CharSequence charSequence2 = (CharSequence) someArgs15.arg2;
                    CharSequence charSequence3 = (CharSequence) someArgs15.arg3;
                    Icon icon = (Icon) someArgs15.arg4;
                    IAddTileResultCallback iAddTileResultCallback = (IAddTileResultCallback) someArgs15.arg5;
                    int iIntValue = ((Integer) someArgs15.arg6).intValue();
                    Iterator it58 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it58.hasNext()) {
                        ((Callbacks) it58.next()).requestAddTile(iIntValue, componentName, charSequence2, charSequence3, icon, iAddTileResultCallback);
                    }
                    someArgs15.recycle();
                    break;
                case 4063232:
                    String str3 = (String) message.obj;
                    Iterator it59 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it59.hasNext()) {
                        ((Callbacks) it59.next()).cancelRequestAddTile(str3);
                    }
                    break;
                case 4128768:
                    Iterator it60 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it60.hasNext()) {
                        ((Callbacks) it60.next()).setBiometricContextListener((IBiometricContextListener) message.obj);
                    }
                    break;
                case 4194304:
                    SomeArgs someArgs16 = (SomeArgs) message.obj;
                    int iIntValue2 = ((Integer) someArgs16.arg1).intValue();
                    MediaRoute2Info mediaRoute2Info = (MediaRoute2Info) someArgs16.arg2;
                    IUndoMediaTransferCallback iUndoMediaTransferCallback = (IUndoMediaTransferCallback) someArgs16.arg3;
                    Iterator it61 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it61.hasNext()) {
                        ((Callbacks) it61.next()).updateMediaTapToTransferSenderDisplay(iIntValue2, mediaRoute2Info, iUndoMediaTransferCallback);
                    }
                    someArgs16.recycle();
                    break;
                case 4259840:
                    SomeArgs someArgs17 = (SomeArgs) message.obj;
                    int iIntValue3 = ((Integer) someArgs17.arg1).intValue();
                    MediaRoute2Info mediaRoute2Info2 = (MediaRoute2Info) someArgs17.arg2;
                    Icon icon2 = (Icon) someArgs17.arg3;
                    CharSequence charSequence4 = (CharSequence) someArgs17.arg4;
                    Iterator it62 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it62.hasNext()) {
                        ((Callbacks) it62.next()).updateMediaTapToTransferReceiverDisplay(iIntValue3, mediaRoute2Info2, icon2, charSequence4);
                    }
                    someArgs17.recycle();
                    break;
                case 4325376:
                    INearbyMediaDevicesProvider iNearbyMediaDevicesProvider = (INearbyMediaDevicesProvider) message.obj;
                    Iterator it63 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it63.hasNext()) {
                        ((Callbacks) it63.next()).registerNearbyMediaDevicesProvider(iNearbyMediaDevicesProvider);
                    }
                    break;
                case 4390912:
                    INearbyMediaDevicesProvider iNearbyMediaDevicesProvider2 = (INearbyMediaDevicesProvider) message.obj;
                    Iterator it64 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it64.hasNext()) {
                        ((Callbacks) it64.next()).unregisterNearbyMediaDevicesProvider(iNearbyMediaDevicesProvider2);
                    }
                    break;
                case 4456448:
                    ComponentName componentName2 = (ComponentName) message.obj;
                    Iterator it65 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it65.hasNext()) {
                        ((Callbacks) it65.next()).requestTileServiceListeningState(componentName2);
                    }
                    break;
                case 4521984:
                    Iterator it66 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it66.hasNext()) {
                        ((Callbacks) it66.next()).showRearDisplayDialog(((Integer) message.obj).intValue());
                    }
                    break;
                case 4587520:
                    int i15 = ((SomeArgs) message.obj).argi1;
                    Iterator it67 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it67.hasNext()) {
                        ((Callbacks) it67.next()).moveFocusedTaskToFullscreen(i15);
                    }
                    break;
                case 4653056:
                    SomeArgs someArgs18 = (SomeArgs) message.obj;
                    int i16 = someArgs18.argi1;
                    z = someArgs18.argi2 != 0;
                    Iterator it68 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it68.hasNext()) {
                        ((Callbacks) it68.next()).moveFocusedTaskToStageSplit(i16, z);
                    }
                    break;
                case 4718592:
                    SomeArgs someArgs19 = (SomeArgs) message.obj;
                    String str4 = (String) someArgs19.arg1;
                    UserHandle userHandle = (UserHandle) someArgs19.arg2;
                    MediaSession.Token token = (MediaSession.Token) someArgs19.arg3;
                    Iterator it69 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it69.hasNext()) {
                        ((Callbacks) it69.next()).showMediaOutputSwitcher(str4, userHandle, token);
                    }
                    break;
                case 4784128:
                    Iterator it70 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it70.hasNext()) {
                        ((Callbacks) it70.next()).toggleTaskbar();
                    }
                    break;
                case 5046272:
                    Iterator it71 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it71.hasNext()) {
                        ((Callbacks) it71.next()).confirmImmersivePrompt();
                    }
                    break;
                case 5111808:
                    SomeArgs someArgs20 = (SomeArgs) message.obj;
                    int i17 = someArgs20.argi1;
                    z = someArgs20.argi2 != 0;
                    int i18 = someArgs20.argi3;
                    Iterator it72 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it72.hasNext()) {
                        ((Callbacks) it72.next()).immersiveModeChanged(i17, z, i18);
                    }
                    break;
                case 5177344:
                    Iterator it73 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it73.hasNext()) {
                        ((Callbacks) it73.next()).setQsTiles((String[]) message.obj);
                    }
                    break;
                case 5242880:
                    int i19 = ((SomeArgs) message.obj).argi1;
                    Iterator it74 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it74.hasNext()) {
                        ((Callbacks) it74.next()).moveFocusedTaskToDesktop(i19);
                    }
                    break;
                case 5308416:
                    Iterator it75 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it75.hasNext()) {
                        ((Callbacks) it75.next()).setSplitscreenFocus(((Boolean) message.obj).booleanValue());
                    }
                    break;
                case 5373952:
                    Iterator it76 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it76.hasNext()) {
                        ((Callbacks) it76.next()).toggleQuickSettingsPanel();
                    }
                    break;
                case 5439488:
                    Iterator it77 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it77.hasNext()) {
                        ((Callbacks) it77.next()).onWalletLaunchGestureDetected();
                    }
                    break;
                case 5570560:
                    Iterator it78 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                    while (it78.hasNext()) {
                        ((Callbacks) it78.next()).onDisplayRemoveSystemDecorations(message.arg1);
                    }
                    break;
                case 5636096:
                    DisableStates disableStates = (DisableStates) message.obj;
                    boolean z3 = disableStates.animate;
                    for (Map.Entry entry : disableStates.displaysWithStates.entrySet()) {
                        int iIntValue4 = ((Integer) entry.getKey()).intValue();
                        Pair pair2 = (Pair) entry.getValue();
                        Iterator it79 = ((CopyOnWriteArrayList) commandQueue.mCallbacks).iterator();
                        while (it79.hasNext()) {
                            ((Callbacks) it79.next()).disable(iIntValue4, ((Integer) pair2.first).intValue(), ((Integer) pair2.second).intValue(), z3);
                        }
                    }
                    break;
            }
        }
    }

    public CommandQueue(Context context, DisplayTracker displayTracker) {
        this(context, displayTracker, null, null, null);
    }

    public final void abortTransient(int i, int i2) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            this.mHandler.obtainMessage(3211264, someArgsObtain).sendToTarget();
        }
    }

    public final void addQsTile(ComponentName componentName) {
        addQsTileToFrontOrEnd(componentName, false);
    }

    public final void addQsTileToFrontOrEnd(ComponentName componentName, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = componentName;
            someArgsObtain.arg2 = Boolean.valueOf(z);
            this.mHandler.obtainMessage(1769472, someArgsObtain).sendToTarget();
        }
    }

    public final void animateCollapsePanels() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT);
            this.mHandler.obtainMessage(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT, 0, 0).sendToTarget();
        }
    }

    public final void animateExpandNotificationsPanel() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(196608);
            this.mHandler.sendEmptyMessage(196608);
        }
    }

    public final void animateExpandSettingsPanel(String str) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(327680);
            this.mHandler.obtainMessage(327680, str).sendToTarget();
        }
    }

    public final void appTransitionCancelled(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1310720, i, 0).sendToTarget();
        }
    }

    public final void appTransitionFinished(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(2031616, i, 0).sendToTarget();
        }
    }

    public final void appTransitionPending(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1245184, i, 0).sendToTarget();
        }
    }

    public final void appTransitionStarting(int i, long j, long j2) {
        appTransitionStarting(i, j, j2, false);
    }

    public final void cancelPreloadRecentApps() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(720896);
            this.mHandler.obtainMessage(720896, 0, 0, null).sendToTarget();
        }
    }

    public final void cancelRequestAddTile(String str) {
        this.mHandler.obtainMessage(4063232, str).sendToTarget();
    }

    public final void clickQsTile(ComponentName componentName) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1900544, componentName).sendToTarget();
        }
    }

    public final void confirmImmersivePrompt() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(5046272).sendToTarget();
        }
    }

    public final void disable(int i, int i2, int i3, boolean z) {
        synchronized (this.mLock) {
            try {
                this.mDisplayDisabled.put(i, new Pair(Integer.valueOf(i2), Integer.valueOf(i3)));
                this.mHandler.removeMessages(LineageHardwareManager.FEATURE_COLOR_BALANCE);
                SomeArgs someArgsObtain = SomeArgs.obtain();
                someArgsObtain.argi1 = i;
                someArgsObtain.argi2 = i2;
                someArgsObtain.argi3 = i3;
                someArgsObtain.argi4 = z ? 1 : 0;
                Message messageObtainMessage = this.mHandler.obtainMessage(LineageHardwareManager.FEATURE_COLOR_BALANCE, someArgsObtain);
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    this.mHandler.handleMessage(messageObtainMessage);
                    messageObtainMessage.recycle();
                } else {
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void disableForAllDisplays(DisableStates disableStates) {
        synchronized (this.mLock) {
            try {
                for (Map.Entry entry : disableStates.displaysWithStates.entrySet()) {
                    int iIntValue = ((Integer) entry.getKey()).intValue();
                    Pair pair = (Pair) entry.getValue();
                    Integer num = (Integer) pair.first;
                    num.getClass();
                    Integer num2 = (Integer) pair.second;
                    num2.getClass();
                    this.mDisplayDisabled.put(iIntValue, new Pair(num, num2));
                }
                this.mHandler.removeMessages(5636096);
                Message messageObtainMessage = this.mHandler.obtainMessage(5636096, disableStates);
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    this.mHandler.handleMessage(messageObtainMessage);
                    messageObtainMessage.recycle();
                } else {
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void dismissInattentiveSleepWarning(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3342336, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public final void dismissKeyboardShortcutsMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(LineageHardwareManager.FEATURE_ANTI_FLICKER);
            this.mHandler.obtainMessage(LineageHardwareManager.FEATURE_ANTI_FLICKER).sendToTarget();
        }
    }

    public final void dumpProto(String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
        new AnonymousClass2(parcelFileDescriptor.getFileDescriptor(), strArr, parcelFileDescriptor).start();
    }

    public final void handleSystemKey(KeyEvent keyEvent) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(2162688, keyEvent).sendToTarget();
        }
    }

    public final void hideAuthenticationDialog(long j) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argl1 = j;
            this.mHandler.obtainMessage(2818048, someArgsObtain).sendToTarget();
        }
    }

    public final void hideRecentApps(boolean z, boolean z2) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(917504);
            this.mHandler.obtainMessage(917504, z ? 1 : 0, z2 ? 1 : 0, null).sendToTarget();
        }
    }

    public final void hideToast(String str, IBinder iBinder) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = str;
            someArgsObtain.arg2 = iBinder;
            this.mHandler.obtainMessage(3473408, someArgsObtain).sendToTarget();
        }
    }

    public final void immersiveModeChanged(int i, boolean z, int i2) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = z ? 1 : 0;
            someArgsObtain.argi3 = i2;
            this.mHandler.obtainMessage(5111808, someArgsObtain).sendToTarget();
        }
    }

    public final void moveFocusedTaskToDesktop(int i) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.argi1 = i;
        this.mHandler.obtainMessage(5242880, someArgsObtain).sendToTarget();
    }

    public final void moveFocusedTaskToFullscreen(int i) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.argi1 = i;
        this.mHandler.obtainMessage(4587520, someArgsObtain).sendToTarget();
    }

    public final void moveFocusedTaskToStageSplit(int i, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = z ? 1 : 0;
            this.mHandler.obtainMessage(4653056, someArgsObtain).sendToTarget();
        }
    }

    public final void onBiometricAuthenticated(int i) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            this.mHandler.obtainMessage(2621440, someArgsObtain).sendToTarget();
        }
    }

    public final void onBiometricError(int i, int i2, int i3) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = i3;
            this.mHandler.obtainMessage(2752512, someArgsObtain).sendToTarget();
        }
    }

    public final void onBiometricHelp(int i, String str) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.arg1 = str;
            this.mHandler.obtainMessage(2686976, someArgsObtain).sendToTarget();
        }
    }

    public final void onCameraLaunchGestureDetected(int i) {
        synchronized (this.mLock) {
            try {
                Lazy lazy = this.mPowerInteractor;
                if (lazy != null) {
                    PowerInteractor powerInteractor = (PowerInteractor) lazy.get();
                    if (!powerInteractor.isPowerButtonGestureSuppressed()) {
                        PowerRepositoryImpl.updateWakefulness$default(powerInteractor.repository, null, null, null, true, 7);
                    }
                }
                this.mHandler.removeMessages(1572864);
                this.mHandler.obtainMessage(1572864, i, 0).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onDisplayAddSystemDecorations(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(458752, i, 0).sendToTarget();
        }
    }

    public final void onDisplayRemoveSystemDecorations(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(5570560, i, 0).sendToTarget();
        }
    }

    public final void onEmergencyActionLaunchGestureDetected() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(3801088);
            this.mHandler.obtainMessage(3801088).sendToTarget();
        }
    }

    public final void onProposedRotationChanged(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(2490368);
            this.mHandler.obtainMessage(2490368, i, z ? 1 : 0, null).sendToTarget();
        }
    }

    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = z ? 1 : 0;
            someArgsObtain.arg1 = appearanceRegionArr;
            someArgsObtain.argi4 = i3;
            someArgsObtain.argi5 = i4;
            someArgsObtain.arg3 = str;
            someArgsObtain.arg4 = letterboxDetailsArr;
            this.mHandler.obtainMessage(393216, someArgsObtain).sendToTarget();
        }
    }

    public final void onWalletLaunchGestureDetected() {
        synchronized (this.mLock) {
            try {
                Lazy lazy = this.mPowerInteractor;
                if (lazy != null) {
                    PowerRepositoryImpl.updateWakefulness$default(((PowerInteractor) lazy.get()).repository, null, null, null, true, 7);
                }
                this.mHandler.removeMessages(5439488);
                this.mHandler.obtainMessage(5439488).sendToTarget();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean panelsEnabled() {
        this.mDisplayTracker.getClass();
        Pair pair = (Pair) this.mDisplayDisabled.get(0);
        if (pair == null) {
            pair = new Pair(0, 0);
            this.mDisplayDisabled.put(0, pair);
        }
        int iIntValue = ((Integer) pair.first).intValue();
        this.mDisplayTracker.getClass();
        Pair pair2 = (Pair) this.mDisplayDisabled.get(0);
        if (pair2 == null) {
            pair2 = new Pair(0, 0);
            this.mDisplayDisabled.put(0, pair2);
        }
        return (65536 & iIntValue) == 0 && (((Integer) pair2.second).intValue() & 4) == 0;
    }

    public final void passThroughShellCommand(String[] strArr, ParcelFileDescriptor parcelFileDescriptor) {
        new AnonymousClass2(new PrintWriter(new FileOutputStream(parcelFileDescriptor.getFileDescriptor())), strArr, parcelFileDescriptor).start();
    }

    public final void preloadRecentApps() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(655360);
            this.mHandler.obtainMessage(655360, 0, 0, null).sendToTarget();
        }
    }

    public final void recomputeDisableFlags(int i, boolean z) {
        synchronized (this.mLock) {
            Pair pair = (Pair) this.mDisplayDisabled.get(i);
            if (pair == null) {
                pair = new Pair(0, 0);
                this.mDisplayDisabled.put(i, pair);
            }
            int iIntValue = ((Integer) pair.first).intValue();
            Pair pair2 = (Pair) this.mDisplayDisabled.get(i);
            if (pair2 == null) {
                pair2 = new Pair(0, 0);
                this.mDisplayDisabled.put(i, pair2);
            }
            disable(i, iIntValue, ((Integer) pair2.second).intValue(), z);
        }
    }

    public final void registerNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        this.mHandler.obtainMessage(4325376, iNearbyMediaDevicesProvider).sendToTarget();
    }

    public final void remQsTile(ComponentName componentName) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1835008, componentName).sendToTarget();
        }
    }

    public final void removeIcon(String str) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(65536, 2, 0, str).sendToTarget();
        }
    }

    public final void requestAddTile(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, IAddTileResultCallback iAddTileResultCallback) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = componentName;
        someArgsObtain.arg2 = charSequence;
        someArgsObtain.arg3 = charSequence2;
        someArgsObtain.arg4 = icon;
        someArgsObtain.arg5 = iAddTileResultCallback;
        someArgsObtain.arg6 = Integer.valueOf(i);
        this.mHandler.obtainMessage(3997696, someArgsObtain).sendToTarget();
    }

    public final void requestMagnificationConnection(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3670016, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public final void requestTileServiceListeningState(ComponentName componentName) {
        this.mHandler.obtainMessage(4456448, componentName).sendToTarget();
    }

    public final void runGcForTest() {
        GcUtils.runGcAndFinalizersSync();
    }

    public final void setBiometicContextListener(IBiometricContextListener iBiometricContextListener) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(4128768, iBiometricContextListener).sendToTarget();
        }
    }

    public final void setIcon(String str, StatusBarIcon statusBarIcon) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(65536, 1, 0, new Pair(str, statusBarIcon)).sendToTarget();
        }
    }

    public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = i3;
            someArgsObtain.argi4 = z ? 1 : 0;
            this.mHandler.obtainMessage(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES, someArgsObtain).sendToTarget();
        }
    }

    public final void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3866624, i, z ? 1 : 0).sendToTarget();
        }
    }

    public final void setQsTiles(String[] strArr) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(5177344, strArr).sendToTarget();
        }
    }

    public final void setSplitscreenFocus(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(5308416, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public final void setTopAppHidesStatusBar(boolean z) {
        this.mHandler.removeMessages(2424832);
        this.mHandler.obtainMessage(2424832, z ? 1 : 0, 0).sendToTarget();
    }

    public final void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3932160, iUdfpsRefreshRateRequestCallback).sendToTarget();
        }
    }

    public final void setWindowState(int i, int i2, int i3) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(786432, i, i2, Integer.valueOf(i3)).sendToTarget();
        }
    }

    public final void showAssistDisclosure() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(1441792);
            this.mHandler.obtainMessage(1441792).sendToTarget();
        }
    }

    public final void showAuthenticationDialog(PromptInfo promptInfo, IBiometricSysuiReceiver iBiometricSysuiReceiver, int[] iArr, boolean z, boolean z2, int i, long j, String str, long j2) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = promptInfo;
            someArgsObtain.arg2 = iBiometricSysuiReceiver;
            someArgsObtain.arg3 = iArr;
            someArgsObtain.arg4 = Boolean.valueOf(z);
            someArgsObtain.arg5 = Boolean.valueOf(z2);
            someArgsObtain.argi1 = i;
            someArgsObtain.arg6 = str;
            someArgsObtain.argl1 = j;
            someArgsObtain.argl2 = j2;
            this.mHandler.obtainMessage(2555904, someArgsObtain).sendToTarget();
        }
    }

    public final void showGlobalActionsMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(2228224);
            this.mHandler.obtainMessage(2228224).sendToTarget();
        }
    }

    public final void showInattentiveSleepWarning() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3276800).sendToTarget();
        }
    }

    public final void showMediaOutputSwitcher(String str, UserHandle userHandle, MediaSession.Token token) {
        int callingUid = Binder.getCallingUid();
        if (callingUid != 0 && callingUid != 1000) {
            throw new SecurityException("Call only allowed from system server.");
        }
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = str;
            someArgsObtain.arg2 = userHandle;
            someArgsObtain.arg3 = token;
            this.mHandler.obtainMessage(4718592, someArgsObtain).sendToTarget();
        }
    }

    public final void showPictureInPictureMenu() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(1703936);
            this.mHandler.obtainMessage(1703936).sendToTarget();
        }
    }

    public final void showPinningEnterExitToast(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(2949120, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public final void showPinningEscapeToast() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3014656).sendToTarget();
        }
    }

    public final void showRearDisplayDialog(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(4521984, Integer.valueOf(i)).sendToTarget();
        }
    }

    public final void showRecentApps(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(851968);
            this.mHandler.obtainMessage(851968, z ? 1 : 0, 0, null).sendToTarget();
        }
    }

    public final void showScreenPinningRequest(int i) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(1179648, i, 0, null).sendToTarget();
        }
    }

    public final void showShutdownUi(boolean z, String str, boolean z2) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(2359296);
            this.mHandler.obtainMessage(2359296, z ? 1 : 0, z2 ? 1 : 0, str).sendToTarget();
        }
    }

    public final void showToast(int i, String str, IBinder iBinder, CharSequence charSequence, IBinder iBinder2, int i2, ITransientNotificationCallback iTransientNotificationCallback, int i3) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.arg1 = str;
            someArgsObtain.arg2 = iBinder;
            someArgsObtain.arg3 = charSequence;
            someArgsObtain.arg4 = iBinder2;
            someArgsObtain.arg5 = iTransientNotificationCallback;
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = i3;
            this.mHandler.obtainMessage(3407872, someArgsObtain).sendToTarget();
        }
    }

    public final void showTransient(int i, int i2, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = i2;
            someArgsObtain.argi3 = z ? 1 : 0;
            this.mHandler.obtainMessage(3145728, someArgsObtain).sendToTarget();
        }
    }

    public final void showWirelessChargingAnimation(int i) {
        this.mHandler.removeMessages(2883584);
        this.mHandler.obtainMessage(2883584, i, 0).sendToTarget();
    }

    public final void startAssist(Bundle bundle) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(1507328);
            this.mHandler.obtainMessage(1507328, bundle).sendToTarget();
        }
    }

    public final void startTracing() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3538944, Boolean.TRUE).sendToTarget();
        }
    }

    public final void stopTracing() {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3538944, Boolean.FALSE).sendToTarget();
        }
    }

    public final void suppressAmbientDisplay(boolean z) {
        synchronized (this.mLock) {
            this.mHandler.obtainMessage(3604480, Boolean.valueOf(z)).sendToTarget();
        }
    }

    public final void toggleKeyboardShortcutsMenu(int i) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(1638400);
            this.mHandler.obtainMessage(1638400, i, 0).sendToTarget();
        }
    }

    public final void toggleNotificationsPanel() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(2293760);
            this.mHandler.obtainMessage(2293760, 0, 0).sendToTarget();
        }
    }

    public final void toggleQuickSettingsPanel() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(5373952);
            this.mHandler.obtainMessage(5373952, 0, 0).sendToTarget();
        }
    }

    public final void toggleRecentApps() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(589824);
            Message messageObtainMessage = this.mHandler.obtainMessage(589824, 0, 0, null);
            messageObtainMessage.setAsynchronous(true);
            messageObtainMessage.sendToTarget();
        }
    }

    public final void toggleSplitScreen() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(1966080);
            this.mHandler.obtainMessage(1966080, 0, 0, null).sendToTarget();
        }
    }

    public final void toggleTaskbar() {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(4784128);
            this.mHandler.obtainMessage(4784128, 0, 0, null).sendToTarget();
        }
    }

    public final void unregisterNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        this.mHandler.obtainMessage(4390912, iNearbyMediaDevicesProvider).sendToTarget();
    }

    public final void updateMediaTapToTransferReceiverDisplay(int i, MediaRoute2Info mediaRoute2Info, Icon icon, CharSequence charSequence) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = Integer.valueOf(i);
        someArgsObtain.arg2 = mediaRoute2Info;
        someArgsObtain.arg3 = icon;
        someArgsObtain.arg4 = charSequence;
        this.mHandler.obtainMessage(4259840, someArgsObtain).sendToTarget();
    }

    public final void updateMediaTapToTransferSenderDisplay(int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) {
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = Integer.valueOf(i);
        someArgsObtain.arg2 = mediaRoute2Info;
        someArgsObtain.arg3 = iUndoMediaTransferCallback;
        this.mHandler.obtainMessage(4194304, someArgsObtain).sendToTarget();
    }

    public CommandQueue(Context context, DisplayTracker displayTracker, CommandRegistry commandRegistry, DumpHandler dumpHandler, Lazy lazy) {
        this.mLock = new Object();
        this.mCallbacks = new CopyOnWriteArrayList();
        H h = new H(Looper.getMainLooper());
        this.mHandler = h;
        SparseArray sparseArray = new SparseArray();
        this.mDisplayDisabled = sparseArray;
        this.mLastUpdatedImeDisplayId = -1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayTrackerCallback = anonymousClass1;
        this.mContext = context;
        this.mDisplayTracker = displayTracker;
        this.mRegistry = commandRegistry;
        this.mDumpHandler = dumpHandler;
        ((DisplayTrackerImpl) displayTracker).addDisplayChangeCallback(anonymousClass1, new HandlerExecutor(h));
        displayTracker.getClass();
        sparseArray.put(0, new Pair(0, 0));
        this.mPowerInteractor = lazy;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Callbacks callbacks) {
        ((CopyOnWriteArrayList) this.mCallbacks).add(callbacks);
        for (int i = 0; i < this.mDisplayDisabled.size(); i++) {
            int iKeyAt = this.mDisplayDisabled.keyAt(i);
            Pair pair = (Pair) this.mDisplayDisabled.get(iKeyAt);
            if (pair == null) {
                pair = new Pair(0, 0);
                this.mDisplayDisabled.put(iKeyAt, pair);
            }
            int iIntValue = ((Integer) pair.first).intValue();
            Pair pair2 = (Pair) this.mDisplayDisabled.get(iKeyAt);
            if (pair2 == null) {
                pair2 = new Pair(0, 0);
                this.mDisplayDisabled.put(iKeyAt, pair2);
            }
            callbacks.disable(iKeyAt, iIntValue, ((Integer) pair2.second).intValue(), false);
        }
    }

    public final void appTransitionStarting(int i, long j, long j2, boolean z) {
        synchronized (this.mLock) {
            SomeArgs someArgsObtain = SomeArgs.obtain();
            someArgsObtain.argi1 = i;
            someArgsObtain.argi2 = z ? 1 : 0;
            someArgsObtain.arg1 = Long.valueOf(j);
            someArgsObtain.arg2 = Long.valueOf(j2);
            this.mHandler.obtainMessage(1376256, someArgsObtain).sendToTarget();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Callbacks callbacks) {
        ((CopyOnWriteArrayList) this.mCallbacks).remove(callbacks);
    }

    public final void animateCollapsePanels(int i, boolean z) {
        synchronized (this.mLock) {
            this.mHandler.removeMessages(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT);
            this.mHandler.obtainMessage(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT, i, z ? 1 : 0).sendToTarget();
        }
    }

    public final void disable(int i, int i2, int i3) {
        disable(i, i2, i3, true);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callbacks {
        default void animateExpandNotificationsPanel() {
        }

        default void cancelPreloadRecentApps() {
        }

        default void confirmImmersivePrompt() {
        }

        default void dismissKeyboardShortcutsMenu() {
        }

        default void handleShowGlobalActionsMenu() {
        }

        default void onEmergencyActionLaunchGestureDetected() {
        }

        default void onWalletLaunchGestureDetected() {
        }

        default void preloadRecentApps() {
        }

        default void showAssistDisclosure() {
        }

        default void showInattentiveSleepWarning() {
        }

        default void showPictureInPictureMenu() {
        }

        default void showPinningEscapeToast() {
        }

        default void toggleNotificationsPanel() {
        }

        default void toggleQuickSettingsPanel() {
        }

        default void toggleRecentApps() {
        }

        default void toggleTaskbar() {
        }

        default void animateExpandSettingsPanel(String str) {
        }

        default void appTransitionCancelled(int i) {
        }

        default void appTransitionFinished(int i) {
        }

        default void cancelRequestAddTile(String str) {
        }

        default void clickTile(ComponentName componentName) {
        }

        default void dismissInattentiveSleepWarning(boolean z) {
        }

        default void handleSystemKey(KeyEvent keyEvent) {
        }

        default void hideAuthenticationDialog(long j) {
        }

        default void moveFocusedTaskToDesktop(int i) {
        }

        default void moveFocusedTaskToFullscreen(int i) {
        }

        default void onBiometricAuthenticated(int i) {
        }

        default void onCameraLaunchGestureDetected(int i) {
        }

        default void onDisplayAddSystemDecorations(int i) {
        }

        default void onDisplayRemoveSystemDecorations(int i) {
        }

        default void onDisplayRemoved(int i) {
        }

        default void onRecentsAnimationStateChanged(boolean z) {
        }

        default void registerNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        }

        default void remQsTile(ComponentName componentName) {
        }

        default void removeIcon(String str) {
        }

        default void requestMagnificationConnection(boolean z) {
        }

        default void requestTileServiceListeningState(ComponentName componentName) {
        }

        default void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        }

        default void setQsTiles(String[] strArr) {
        }

        default void setSplitscreenFocus(boolean z) {
        }

        default void setTopAppHidesStatusBar(boolean z) {
        }

        default void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        }

        default void showPinningEnterExitToast(boolean z) {
        }

        default void showRearDisplayDialog(int i) {
        }

        default void showRecentApps(boolean z) {
        }

        default void showScreenPinningRequest(int i) {
        }

        default void showWirelessChargingAnimation(int i) {
        }

        default void startAssist(Bundle bundle) {
        }

        default void suppressAmbientDisplay(boolean z) {
        }

        default void toggleKeyboardShortcutsMenu(int i) {
        }

        default void unregisterNearbyMediaDevicesProvider(INearbyMediaDevicesProvider iNearbyMediaDevicesProvider) {
        }

        default void abortTransient(int i, int i2) {
        }

        default void addQsTileToFrontOrEnd(ComponentName componentName, boolean z) {
        }

        default void animateCollapsePanels(int i, boolean z) {
        }

        default void appTransitionPending(int i, boolean z) {
        }

        default void hideRecentApps(boolean z, boolean z2) {
        }

        default void hideToast(String str, IBinder iBinder) {
        }

        default void moveFocusedTaskToStageSplit(int i, boolean z) {
        }

        default void onBiometricHelp(int i, String str) {
        }

        default void onRotationProposal(int i, boolean z) {
        }

        default void setIcon(String str, StatusBarIcon statusBarIcon) {
        }

        default void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
        }

        default void handleShowShutdownUi(boolean z, String str, boolean z2) {
        }

        default void immersiveModeChanged(int i, boolean z, int i2) {
        }

        default void onBiometricError(int i, int i2, int i3) {
        }

        default void setWindowState(int i, int i2, int i3) {
        }

        default void showMediaOutputSwitcher(String str, UserHandle userHandle, MediaSession.Token token) {
        }

        default void showTransient(int i, int i2, boolean z) {
        }

        default void updateMediaTapToTransferSenderDisplay(int i, MediaRoute2Info mediaRoute2Info, IUndoMediaTransferCallback iUndoMediaTransferCallback) {
        }

        default void appTransitionStarting(int i, long j, long j2, boolean z) {
        }

        default void disable(int i, int i2, int i3, boolean z) {
        }

        default void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        }

        default void updateMediaTapToTransferReceiverDisplay(int i, MediaRoute2Info mediaRoute2Info, Icon icon, CharSequence charSequence) {
        }

        default void requestAddTile(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, IAddTileResultCallback iAddTileResultCallback) {
        }

        default void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        }

        default void showToast(int i, String str, IBinder iBinder, CharSequence charSequence, IBinder iBinder2, int i2, ITransientNotificationCallback iTransientNotificationCallback, int i3) {
        }

        default void showAuthenticationDialog(PromptInfo promptInfo, IBiometricSysuiReceiver iBiometricSysuiReceiver, int[] iArr, boolean z, boolean z2, int i, long j, String str, long j2) {
        }
    }
}
