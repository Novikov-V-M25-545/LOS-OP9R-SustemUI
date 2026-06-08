package com.android.systemui.temporarydisplay;

import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.util.wakelock.WakeLock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TemporaryViewDisplayController implements CoreStartable {
    public final AccessibilityManager accessibilityManager;
    public final List activeViews;
    public final WindowManager.LayoutParams commonWindowLayoutParams;
    public final ConfigurationController configurationController;
    public final Context context;
    public final TemporaryViewDisplayController$displayScaleListener$1 displayScaleListener;
    public final DumpManager dumpManager;
    public final Set listeners;
    public final TemporaryViewLogger logger;
    public final DelayableExecutor mainExecutor;
    public final PowerManager powerManager;
    public final SystemClock systemClock;
    public final TemporaryViewUiEventLogger tempViewUiEventLogger;
    public final int viewLayoutRes;
    public final WakeLock.Builder wakeLockBuilder;
    public final WindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DisplayInfo {
        public ExecutorImpl.ExecutionToken cancelViewTimeout;
        public TemporaryViewInfo info;
        public long timeExpirationMillis;
        public ViewGroup view;
        public WakeLock wakeLock;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Listener {
        void onInfoPermanentlyRemoved(String str, String str2);
    }

    /* JADX INFO: renamed from: com.android.systemui.temporarydisplay.TemporaryViewDisplayController$removeViewFromWindow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DisplayInfo $displayInfo;
        public /* synthetic */ ViewGroup $view;
        public /* synthetic */ TemporaryViewDisplayController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.logger.logViewRemovedFromWindowManager(this.$displayInfo.info, this.$view, false);
            this.this$0.windowManager.removeView(this.$view);
            DisplayInfo displayInfo = this.$displayInfo;
            WakeLock wakeLock = displayInfo.wakeLock;
            if (wakeLock != null) {
                wakeLock.release(displayInfo.info.getWakeReason());
            }
        }
    }

    public TemporaryViewDisplayController(Context context, TemporaryViewLogger temporaryViewLogger, WindowManager windowManager, DelayableExecutor delayableExecutor, AccessibilityManager accessibilityManager, ConfigurationController configurationController, DumpManager dumpManager, PowerManager powerManager, int i, WakeLock.Builder builder, SystemClock systemClock, TemporaryViewUiEventLogger temporaryViewUiEventLogger) {
        this.context = context;
        this.logger = temporaryViewLogger;
        this.windowManager = windowManager;
        this.mainExecutor = delayableExecutor;
        this.accessibilityManager = accessibilityManager;
        this.configurationController = configurationController;
        this.dumpManager = dumpManager;
        this.powerManager = powerManager;
        this.viewLayoutRes = i;
        this.wakeLockBuilder = builder;
        this.systemClock = systemClock;
        this.tempViewUiEventLogger = temporaryViewUiEventLogger;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.type = 2010;
        layoutParams.flags = 40;
        layoutParams.format = -3;
        layoutParams.setTrustedOverlay();
        this.commonWindowLayoutParams = layoutParams;
        this.activeViews = new ArrayList();
        this.listeners = new LinkedHashSet();
        TemporaryViewDisplayController$displayScaleListener$1 temporaryViewDisplayController$displayScaleListener$1 = new TemporaryViewDisplayController$displayScaleListener$1();
        temporaryViewDisplayController$displayScaleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayScaleListener = temporaryViewDisplayController$displayScaleListener$1;
    }

    public static final void access$reinflateView(TemporaryViewDisplayController temporaryViewDisplayController) {
        synchronized (temporaryViewDisplayController) {
            DisplayInfo displayInfo = (DisplayInfo) CollectionsKt.getOrNull(0, temporaryViewDisplayController.activeViews);
            if (displayInfo == null) {
                return;
            }
            ViewGroup viewGroup = displayInfo.view;
            if (viewGroup == null) {
                throw new IllegalStateException("First item in activeViews list must have a valid view");
            }
            temporaryViewDisplayController.logger.logViewRemovedFromWindowManager(displayInfo.info, viewGroup, true);
            temporaryViewDisplayController.windowManager.removeView(viewGroup);
            temporaryViewDisplayController.inflateAndUpdateView(displayInfo);
        }
    }

    public abstract void animateViewIn$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ViewGroup viewGroup);

    public abstract void animateViewOut$frameworks__base__packages__SystemUI__android_common__SystemUI_core(ViewGroup viewGroup, String str, AnonymousClass1 anonymousClass1);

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
    public final synchronized void displayView(TemporaryViewInfo temporaryViewInfo) {
        int recommendedTimeoutMillis = this.accessibilityManager.getRecommendedTimeoutMillis(temporaryViewInfo.getTimeoutMs(), 7);
        ((SystemClockImpl) this.systemClock).getClass();
        long j = recommendedTimeoutMillis;
        long jCurrentTimeMillis = System.currentTimeMillis() + j;
        int i = 0;
        DisplayInfo displayInfo = (DisplayInfo) CollectionsKt.getOrNull(0, this.activeViews);
        if (displayInfo != null && Intrinsics.areEqual(displayInfo.info.getId(), temporaryViewInfo.getId())) {
            ViewGroup viewGroup = displayInfo.view;
            if (viewGroup == null) {
                throw new IllegalStateException("First item in activeViews list must have a valid view");
            }
            this.logger.logViewUpdate(temporaryViewInfo);
            displayInfo.info = temporaryViewInfo;
            displayInfo.timeExpirationMillis = jCurrentTimeMillis;
            DelayableExecutor delayableExecutor = this.mainExecutor;
            TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 = new TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1();
            temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1.this$0 = this;
            temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1.$displayInfo = displayInfo;
            VarHandle.storeStoreFence();
            ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = delayableExecutor.executeDelayed(temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1, j);
            ExecutorImpl.ExecutionToken executionToken = displayInfo.cancelViewTimeout;
            if (executionToken != null) {
                executionToken.run();
            }
            displayInfo.cancelViewTimeout = executionTokenExecuteDelayed;
            updateView(temporaryViewInfo, viewGroup);
            return;
        }
        DisplayInfo displayInfo2 = new DisplayInfo();
        displayInfo2.view = null;
        displayInfo2.info = temporaryViewInfo;
        displayInfo2.timeExpirationMillis = jCurrentTimeMillis;
        displayInfo2.wakeLock = null;
        displayInfo2.cancelViewTimeout = null;
        if (displayInfo == null) {
            this.configurationController.addCallback(this.displayScaleListener);
            this.activeViews.add(displayInfo2);
            showNewView(displayInfo2, recommendedTimeoutMillis);
        } else {
            if (displayInfo.info.getPriority().compareTo(temporaryViewInfo.getPriority()) <= 0) {
                hideView(displayInfo);
                removeFromActivesIfNeeded(displayInfo2.info.getId());
                this.activeViews.add(0, displayInfo2);
                showNewView(displayInfo2, recommendedTimeoutMillis);
                return;
            }
            this.logger.logViewAdditionDelayed(temporaryViewInfo);
            removeFromActivesIfNeeded(temporaryViewInfo.getId());
            while (i < ((ArrayList) this.activeViews).size() && ((DisplayInfo) ((ArrayList) this.activeViews).get(i)).info.getPriority().compareTo(temporaryViewInfo.getPriority()) > 0) {
                i++;
            }
            this.activeViews.add(i, displayInfo2);
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final synchronized void dump(PrintWriter printWriter, String[] strArr) {
        try {
            ((SystemClockImpl) this.systemClock).getClass();
            printWriter.println("Current time millis: " + System.currentTimeMillis());
            printWriter.println("Active views size: " + ((ArrayList) this.activeViews).size());
            int i = 0;
            for (Object obj : this.activeViews) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                DisplayInfo displayInfo = (DisplayInfo) obj;
                printWriter.println("View[" + i + "]:");
                printWriter.println("  info=" + displayInfo.info);
                printWriter.println("  hasView=" + (displayInfo.view != null));
                printWriter.println("  timeExpiration=" + displayInfo.timeExpirationMillis);
                i = i2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void getTouchableRegion(Rect rect, View view);

    public abstract WindowManager.LayoutParams getWindowLayoutParams$frameworks__base__packages__SystemUI__android_common__SystemUI_core();

    public final void hideView(DisplayInfo displayInfo) {
        TemporaryViewInfo temporaryViewInfo = displayInfo.info;
        TemporaryViewLogger temporaryViewLogger = this.logger;
        LogBuffer logBuffer = temporaryViewLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(temporaryViewLogger.tag, LogLevel.DEBUG, new TemporaryViewLogger$$ExternalSyntheticLambda0(7), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo.getId();
        logMessageImpl.str2 = temporaryViewInfo.getWindowTitle();
        logMessageImpl.str3 = temporaryViewInfo.getPriority().name();
        logBuffer.commit(logMessageObtain);
        removeViewFromWindow(displayInfo, null);
    }

    public final void inflateAndUpdateView(DisplayInfo displayInfo) {
        TemporaryViewInfo temporaryViewInfo = displayInfo.info;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.context).inflate(this.viewLayoutRes, (ViewGroup) null);
        displayInfo.view = viewGroup;
        TemporaryViewDisplayController$inflateAndUpdateView$newViewController$1 temporaryViewDisplayController$inflateAndUpdateView$newViewController$1 = new TemporaryViewDisplayController$inflateAndUpdateView$newViewController$1(2, this, TemporaryViewDisplayController.class, "getTouchableRegion", "getTouchableRegion(Landroid/view/View;Landroid/graphics/Rect;)V", 0);
        TouchableRegionViewController touchableRegionViewController = new TouchableRegionViewController(viewGroup);
        touchableRegionViewController.tempRect = new Rect();
        TouchableRegionViewController$internalInsetsListener$1 touchableRegionViewController$internalInsetsListener$1 = new TouchableRegionViewController$internalInsetsListener$1();
        touchableRegionViewController$internalInsetsListener$1.this$0 = touchableRegionViewController;
        touchableRegionViewController$internalInsetsListener$1.$touchableRegionSetter = temporaryViewDisplayController$inflateAndUpdateView$newViewController$1;
        VarHandle.storeStoreFence();
        touchableRegionViewController.internalInsetsListener = touchableRegionViewController$internalInsetsListener$1;
        VarHandle.storeStoreFence();
        touchableRegionViewController.init();
        updateView(temporaryViewInfo, viewGroup);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(getWindowLayoutParams$frameworks__base__packages__SystemUI__android_common__SystemUI_core());
        layoutParams.setTitle(temporaryViewInfo.getWindowTitle());
        viewGroup.setKeepScreenOn(true);
        TemporaryViewInfo temporaryViewInfo2 = displayInfo.info;
        TemporaryViewLogger temporaryViewLogger = this.logger;
        LogBuffer logBuffer = temporaryViewLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(temporaryViewLogger.tag, LogLevel.DEBUG, new TemporaryViewLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo2.getId();
        logMessageImpl.str2 = temporaryViewInfo2.getWindowTitle();
        logMessageImpl.str3 = viewGroup.getClass().getName();
        logMessageImpl.int1 = System.identityHashCode(viewGroup);
        logBuffer.commit(logMessageObtain);
        this.windowManager.addView(viewGroup, layoutParams);
        animateViewIn$frameworks__base__packages__SystemUI__android_common__SystemUI_core(viewGroup);
    }

    public final synchronized void removeFromActivesIfNeeded(String str) {
        Object next;
        try {
            Iterator it = this.activeViews.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((DisplayInfo) next).info.getId(), str)) {
                        break;
                    }
                }
            }
            DisplayInfo displayInfo = (DisplayInfo) next;
            if (displayInfo != null) {
                ExecutorImpl.ExecutionToken executionToken = displayInfo.cancelViewTimeout;
                if (executionToken != null) {
                    executionToken.run();
                }
                this.activeViews.remove(displayInfo);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void removeTimedOutViews() {
        try {
            List list = this.activeViews;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                long j = ((DisplayInfo) obj).timeExpirationMillis;
                ((SystemClockImpl) this.systemClock).getClass();
                if (j < System.currentTimeMillis() + ((long) 1000)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                DisplayInfo displayInfo = (DisplayInfo) obj2;
                this.activeViews.remove(displayInfo);
                this.logger.logViewExpiration(displayInfo.info);
                Iterator it = this.listeners.iterator();
                while (it.hasNext()) {
                    ((Listener) it.next()).onInfoPermanentlyRemoved(displayInfo.info.getId(), "TIMEOUT_EXPIRED_BEFORE_REDISPLAY");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void removeView(String str, String str2) {
        try {
            TemporaryViewLogger temporaryViewLogger = this.logger;
            LogBuffer logBuffer = temporaryViewLogger.buffer;
            Object obj = null;
            LogMessage logMessageObtain = logBuffer.obtain(temporaryViewLogger.tag, LogLevel.DEBUG, new TemporaryViewLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = str2;
            ((LogMessageImpl) logMessageObtain).str2 = str;
            logBuffer.commit(logMessageObtain);
            Iterator it = this.activeViews.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((DisplayInfo) next).info.getId(), str)) {
                    obj = next;
                    break;
                }
            }
            DisplayInfo displayInfo = (DisplayInfo) obj;
            if (displayInfo == null) {
                this.logger.logViewRemovalIgnored(str, "View not found in list");
                return;
            }
            DisplayInfo displayInfo2 = (DisplayInfo) ((ArrayList) this.activeViews).get(0);
            this.activeViews.remove(displayInfo);
            Iterator it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                ((Listener) it2.next()).onInfoPermanentlyRemoved(str, str2);
            }
            ExecutorImpl.ExecutionToken executionToken = displayInfo.cancelViewTimeout;
            if (executionToken != null) {
                executionToken.run();
            }
            if (displayInfo.view == null) {
                this.logger.logViewRemovalIgnored(str, "No view to remove");
                return;
            }
            if (!Intrinsics.areEqual(displayInfo2.info.getId(), str)) {
                this.logger.logViewRemovalIgnored(str, "View isn't the currently displayed view");
                return;
            }
            removeViewFromWindow(displayInfo, str2);
            removeTimedOutViews();
            DisplayInfo displayInfo3 = (DisplayInfo) CollectionsKt.getOrNull(0, this.activeViews);
            if (displayInfo3 != null) {
                long j = displayInfo3.timeExpirationMillis;
                ((SystemClockImpl) this.systemClock).getClass();
                showNewView(displayInfo3, (int) (j - System.currentTimeMillis()));
            } else {
                this.configurationController.removeCallback(this.displayScaleListener);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void removeViewFromWindow(DisplayInfo displayInfo, String str) {
        ViewGroup viewGroup = displayInfo.view;
        if (viewGroup == null) {
            this.logger.logViewRemovalIgnored(displayInfo.info.getId(), "View is null");
            return;
        }
        displayInfo.view = null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$displayInfo = displayInfo;
        anonymousClass1.$view = viewGroup;
        VarHandle.storeStoreFence();
        animateViewOut$frameworks__base__packages__SystemUI__android_common__SystemUI_core(viewGroup, str, anonymousClass1);
    }

    public final void showNewView(DisplayInfo displayInfo, int i) {
        WakeLock wakeLockBuild;
        TemporaryViewInfo temporaryViewInfo = displayInfo.info;
        TemporaryViewLogger temporaryViewLogger = this.logger;
        LogBuffer logBuffer = temporaryViewLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(temporaryViewLogger.tag, LogLevel.DEBUG, new TemporaryViewLogger$$ExternalSyntheticLambda0(10), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo.getId();
        logMessageImpl.str2 = temporaryViewInfo.getWindowTitle();
        logMessageImpl.str3 = temporaryViewInfo.getPriority().name();
        logBuffer.commit(logMessageObtain);
        this.tempViewUiEventLogger.logger.log(TemporaryViewUiEvent.TEMPORARY_VIEW_ADDED, displayInfo.info.getInstanceId());
        boolean zIsScreenOn = this.powerManager.isScreenOn();
        WakeLock.Builder builder = this.wakeLockBuilder;
        if (zIsScreenOn) {
            builder.mTag = displayInfo.info.getWindowTitle();
            builder.mLevelsAndFlags = 10;
            wakeLockBuild = builder.build();
        } else {
            builder.mTag = displayInfo.info.getWindowTitle();
            builder.mLevelsAndFlags = 268435482;
            wakeLockBuild = builder.build();
        }
        displayInfo.wakeLock = wakeLockBuild;
        wakeLockBuild.acquire(displayInfo.info.getWakeReason());
        TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 = new TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1();
        temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1.this$0 = this;
        temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1.$displayInfo = displayInfo;
        VarHandle.storeStoreFence();
        ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = this.mainExecutor.executeDelayed(temporaryViewDisplayController$updateTimeout$cancelViewTimeout$1, i);
        ExecutorImpl.ExecutionToken executionToken = displayInfo.cancelViewTimeout;
        if (executionToken != null) {
            executionToken.run();
        }
        displayInfo.cancelViewTimeout = executionTokenExecuteDelayed;
        inflateAndUpdateView(displayInfo);
    }

    @Override // com.android.systemui.CoreStartable
    public void start() {
        this.dumpManager.registerNormalDumpable(this);
    }

    public abstract void updateView(TemporaryViewInfo temporaryViewInfo, ViewGroup viewGroup);

    public static /* synthetic */ void getActiveViews$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
