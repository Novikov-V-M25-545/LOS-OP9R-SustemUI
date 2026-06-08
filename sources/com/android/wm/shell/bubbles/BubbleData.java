package com.android.wm.shell.bubbles;

import android.app.PendingIntent;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleData {
    public static final Comparator BUBBLES_BY_SORT_KEY_DESCENDING = Comparator.comparing(new BubbleData$$ExternalSyntheticLambda0()).reversed();
    public ShellExecutor mBgExecutor;
    public BubbleController$$ExternalSyntheticLambda3 mBubbleMetadataFlagListener;
    public List mBubbles;
    public BubbleController$$ExternalSyntheticLambda3 mCancelledListener;
    public int mCurrentUserId;
    public BubbleEducationController mEducationController;
    public boolean mExpanded;
    public BubbleController.AnonymousClass8 mListener;
    public BubbleLogger mLogger;
    public ShellExecutor mMainExecutor;
    public int mMaxBubbles;
    public int mMaxOverflowBubbles;
    public boolean mNeedsTrimming;
    public BubbleOverflow mOverflow;
    public List mOverflowBubbles;
    public HashMap mPendingBubbles;
    public BubblePositioner mPositioner;
    public BubbleViewProvider mSelectedBubble;
    public boolean mShowingOverflow;
    public Update mStateChange;
    public ArrayMap mSuppressedBubbles;
    public HashMap mSuppressedGroupKeys;
    public TimeSource mTimeSource;
    public ArraySet mVisibleLocusIds;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface TimeSource {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Update {
        public Bubble addedBubble;
        public Bubble addedOverflowBubble;
        public final List bubbles;
        public boolean expanded;
        public boolean expandedChanged;
        public final Bubble jumpcutBubbleSwitchClosingBubble;
        public BubbleBarLocation mBubbleBarLocation;
        public boolean orderChanged;
        public final List overflowBubbles;
        public final List removedBubbles = new ArrayList();
        public Bubble removedOverflowBubble;
        public BubbleViewProvider selectedBubble;
        public boolean selectionChanged;
        public boolean shouldShowEducation;
        public boolean showOverflowChanged;
        public Bubble suppressedBubble;
        public boolean suppressedSummaryChanged;
        public String suppressedSummaryGroup;
        public Bubble unsuppressedBubble;
        public Bubble updatedBubble;

        public Update(List list, List list2) {
            this.bubbles = Collections.unmodifiableList(list);
            this.overflowBubbles = Collections.unmodifiableList(list2);
        }

        public final void bubbleRemoved(int i, Bubble bubble) {
            this.removedBubbles.add(new Pair(bubble, Integer.valueOf(i)));
        }
    }

    public static Bubble getBubbleWithPredicate(List list, Predicate predicate) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return null;
            }
            Bubble bubble = (Bubble) arrayList.get(i);
            if (predicate.test(bubble)) {
                return bubble;
            }
            i++;
        }
    }

    public static void performActionOnBubblesMatching(List list, Predicate predicate, Consumer consumer) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bubble bubble = (Bubble) it.next();
            if (predicate.test(bubble)) {
                arrayList.add(bubble);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            consumer.accept((Bubble) obj);
        }
    }

    public final void dismissAll(int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -6756262248908573192L, 0, Bubbles.dismissReasonToString(i));
        }
        if (this.mBubbles.isEmpty() && this.mSuppressedBubbles.isEmpty()) {
            return;
        }
        setExpandedInternal(false);
        setSelectedBubbleInternal(null);
        while (!this.mBubbles.isEmpty()) {
            doRemove(i, ((Bubble) ((ArrayList) this.mBubbles).get(0)).mKey);
        }
        while (!this.mSuppressedBubbles.isEmpty()) {
            doRemove(i, ((Bubble) this.mSuppressedBubbles.removeAt(0)).mKey);
        }
        dispatchPendingChanges();
    }

    public final void dismissBubbleWithKey(int i, String str) {
        Bubble bubbleInStackWithKey;
        ((BubbleData$$ExternalSyntheticLambda3) this.mTimeSource).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != 18 || (bubbleInStackWithKey = getBubbleInStackWithKey(str)) == null || bubbleInStackWithKey.getLastActivity() <= jCurrentTimeMillis) {
            doRemove(i, str);
            dispatchPendingChanges();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchPendingChanges() {
        /*
            Method dump skipped, instruction units count: 1508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleData.dispatchPendingChanges():void");
    }

    public final void doOverflow(int i, Bubble bubble) {
        BubblePositioner bubblePositioner = this.mPositioner;
        BubbleLogger bubbleLogger = this.mLogger;
        boolean z = i == 2 || i == 1 || i == 18 || i == 15;
        if (bubble.mPendingIntentCanceled || !z) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8595233058409530055L, 0, String.valueOf(bubble.mKey), Bubbles.dismissReasonToString(i));
        }
        bubblePositioner.getClass();
        bubbleLogger.getClass();
        if (i == 2) {
            bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_ADD_AGED);
        } else if (i == 1) {
            bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_ADD_USER_GESTURE);
        } else if (i == 15) {
            bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_RECOVER);
        }
        if (this.mOverflowBubbles.isEmpty()) {
            this.mStateChange.showOverflowChanged = true;
        }
        this.mOverflowBubbles.remove(bubble);
        this.mOverflowBubbles.add(0, bubble);
        this.mStateChange.addedOverflowBubble = bubble;
        BubbleViewInfoTask bubbleViewInfoTask = bubble.mInflationTask;
        if (bubbleViewInfoTask != null) {
            bubbleViewInfoTask.mCancelled.set(true);
        }
        if (((ArrayList) this.mOverflowBubbles).size() == this.mMaxOverflowBubbles + 1) {
            Bubble bubble2 = (Bubble) CascadingMenuPopup$$ExternalSyntheticOutline0.m((ArrayList) this.mOverflowBubbles, 1);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -6275330112042878428L, 0, String.valueOf(bubble2.mKey));
            }
            this.mStateChange.bubbleRemoved(11, bubble2);
            bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_MAX_REACHED);
            this.mOverflowBubbles.remove(bubble2);
            this.mStateChange.removedOverflowBubble = bubble2;
        }
    }

    public final void doRemove(int i, String str) {
        PendingIntent pendingIntent;
        BubbleViewInfoTask bubbleViewInfoTask;
        BubbleLogger bubbleLogger = this.mLogger;
        BubblePositioner bubblePositioner = this.mPositioner;
        if (this.mPendingBubbles.containsKey(str)) {
            this.mPendingBubbles.remove(str);
        }
        int i2 = 0;
        boolean z = i == 5 || i == 9 || i == 7 || i == 4 || i == 12 || i == 13 || i == 8 || i == 16;
        int i3 = 0;
        while (true) {
            if (i3 >= ((ArrayList) this.mBubbles).size()) {
                i3 = -1;
                break;
            } else if (((Bubble) ((ArrayList) this.mBubbles).get(i3)).mKey.equals(str)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 != -1) {
            Bubble bubble = (Bubble) ((ArrayList) this.mBubbles).get(i3);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 8257210676873280991L, 0, String.valueOf(bubble.mKey), Bubbles.dismissReasonToString(i));
            }
            BubbleViewInfoTask bubbleViewInfoTask2 = bubble.mInflationTask;
            if (bubbleViewInfoTask2 != null) {
                bubbleViewInfoTask2.mCancelled.set(true);
            }
            doOverflow(i, bubble);
            if (((ArrayList) this.mBubbles).size() == 1) {
                setExpandedInternal(false);
                this.mSelectedBubble = null;
            }
            if (i3 < ((ArrayList) this.mBubbles).size() - 1) {
                this.mStateChange.orderChanged = true;
            }
            this.mBubbles.remove(i3);
            this.mStateChange.bubbleRemoved(i, bubble);
            if (!this.mExpanded) {
                this.mStateChange.orderChanged |= repackAll();
            }
            if (Objects.equals(this.mSelectedBubble, bubble)) {
                setNewSelectedIndex(i3);
            }
            if (i == 1 && (pendingIntent = bubble.mDeleteIntent) != null) {
                try {
                    pendingIntent.send();
                } catch (PendingIntent.CanceledException unused) {
                    Log.w("Bubbles", "Failed to send delete intent for bubble with key: " + bubble.mKey);
                }
            }
            bubblePositioner.getClass();
            return;
        }
        if (hasOverflowBubbleWithKey(str) && z) {
            Bubble overflowBubbleWithKey = getOverflowBubbleWithKey(str);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -3967115080189068214L, 0, String.valueOf(str), Bubbles.dismissReasonToString(i));
            }
            if (overflowBubbleWithKey != null && (bubbleViewInfoTask = overflowBubbleWithKey.mInflationTask) != null) {
                bubbleViewInfoTask.mCancelled.set(true);
            }
            bubblePositioner.getClass();
            bubbleLogger.getClass();
            if (i == 5) {
                bubbleLogger.log(overflowBubbleWithKey, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_CANCEL);
            } else if (i == 9) {
                bubbleLogger.log(overflowBubbleWithKey, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_GROUP_CANCEL);
            } else if (i == 7) {
                bubbleLogger.log(overflowBubbleWithKey, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_NO_LONGER_BUBBLE);
            } else if (i == 4) {
                bubbleLogger.log(overflowBubbleWithKey, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_BLOCKED);
            }
            this.mOverflowBubbles.remove(overflowBubbleWithKey);
            this.mStateChange.bubbleRemoved(i, overflowBubbleWithKey);
            Update update = this.mStateChange;
            update.removedOverflowBubble = overflowBubbleWithKey;
            update.showOverflowChanged = this.mOverflowBubbles.isEmpty();
        }
        Stream stream = this.mSuppressedBubbles.values().stream();
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(i2);
        bubbleData$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        if (stream.anyMatch(bubbleData$$ExternalSyntheticLambda1) && z) {
            Bubble suppressedBubbleWithKey = getSuppressedBubbleWithKey(str);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -4425243445459667425L, 0, String.valueOf(str), Bubbles.dismissReasonToString(i));
            }
            if (suppressedBubbleWithKey != null) {
                this.mSuppressedBubbles.remove(suppressedBubbleWithKey.mLocusId);
                BubbleViewInfoTask bubbleViewInfoTask3 = suppressedBubbleWithKey.mInflationTask;
                if (bubbleViewInfoTask3 != null) {
                    bubbleViewInfoTask3.mCancelled.set(true);
                }
                this.mStateChange.bubbleRemoved(i, suppressedBubbleWithKey);
            }
        }
    }

    public final void doSuppress(Bubble bubble) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 6133665050714652608L, 0, String.valueOf(bubble.mKey));
        }
        this.mStateChange.suppressedBubble = bubble;
        bubble.setSuppressBubble(true);
        int iIndexOf = this.mBubbles.indexOf(bubble);
        this.mStateChange.orderChanged = this.mBubbles.size() - 1 != iIndexOf;
        this.mBubbles.remove(iIndexOf);
        if (Objects.equals(this.mSelectedBubble, bubble)) {
            if (this.mBubbles.isEmpty()) {
                this.mSelectedBubble = null;
            } else {
                setNewSelectedIndex(0);
            }
        }
    }

    public final void doUnsuppress(Bubble bubble) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8932995660497406677L, 0, String.valueOf(bubble.mKey));
        }
        bubble.setSuppressBubble(false);
        this.mStateChange.unsuppressedBubble = bubble;
        this.mBubbles.add(bubble);
        if (this.mBubbles.size() > 1) {
            repackAll();
            this.mStateChange.orderChanged = true;
        }
        if (this.mBubbles.get(0) == bubble) {
            setNewSelectedIndex(0);
        }
    }

    public final void expandAndSelectBubbleFromLauncher(BubbleViewProvider bubbleViewProvider) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 1430521184300187429L, 0, String.valueOf(bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null"));
        }
        this.mExpanded = true;
        boolean z = bubbleViewProvider != null && "Overflow".equals(bubbleViewProvider.getKey());
        if (bubbleViewProvider != null && !this.mBubbles.contains(bubbleViewProvider) && !this.mOverflowBubbles.contains(bubbleViewProvider) && !z) {
            Log.e("Bubbles", "Cannot select bubble which doesn't exist! (" + bubbleViewProvider + ") bubbles=" + this.mBubbles);
            return;
        }
        if (bubbleViewProvider != null && !z) {
            Bubble bubble = (Bubble) bubbleViewProvider;
            ((BubbleData$$ExternalSyntheticLambda3) this.mTimeSource).getClass();
            bubble.mLastAccessed = System.currentTimeMillis();
            bubble.setSuppressNotification(true);
            bubble.setShowDot(false);
        }
        this.mSelectedBubble = bubbleViewProvider;
    }

    public final Bubble findAndRemoveBubbleFromOverflow(String str) {
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(str);
        if (bubbleInStackWithKey != null) {
            return bubbleInStackWithKey;
        }
        Bubble overflowBubbleWithKey = getOverflowBubbleWithKey(str);
        if (overflowBubbleWithKey != null) {
            this.mOverflowBubbles.remove(overflowBubbleWithKey);
            this.mOverflowBubbles.remove(overflowBubbleWithKey);
            if (this.mOverflowBubbles.isEmpty()) {
                this.mStateChange.showOverflowChanged = true;
                return overflowBubbleWithKey;
            }
        } else if (this.mPendingBubbles.containsKey(str)) {
            return (Bubble) this.mPendingBubbles.get(str);
        }
        return overflowBubbleWithKey;
    }

    public Bubble getAnyBubbleWithKey(String str) {
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(str);
        if (bubbleInStackWithKey == null) {
            bubbleInStackWithKey = getOverflowBubbleWithKey(str);
        }
        return bubbleInStackWithKey == null ? getSuppressedBubbleWithKey(str) : bubbleInStackWithKey;
    }

    public final Bubble getBubbleInStackWithKey(String str) {
        List list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(3);
        bubbleData$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, bubbleData$$ExternalSyntheticLambda1);
    }

    public final Bubble getBubbleInStackWithTaskId(int i) {
        List list = this.mBubbles;
        BubbleData$$ExternalSyntheticLambda11 bubbleData$$ExternalSyntheticLambda11 = new BubbleData$$ExternalSyntheticLambda11();
        bubbleData$$ExternalSyntheticLambda11.f$0 = i;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, bubbleData$$ExternalSyntheticLambda11);
    }

    public final Bubble getOrCreateBubble(BubbleEntry bubbleEntry, Bubble bubble) {
        BubbleEntry bubbleEntry2;
        String key = bubble != null ? bubble.mKey : bubbleEntry.mSbn.getKey();
        Bubble bubbleInStackWithKey = getBubbleInStackWithKey(key);
        if (bubbleInStackWithKey != null || (bubbleInStackWithKey = findAndRemoveBubbleFromOverflow(key)) != null) {
            bubbleEntry2 = bubbleEntry;
            bubble = bubbleInStackWithKey;
        } else if (bubbleEntry != null) {
            bubbleEntry2 = bubbleEntry;
            bubble = new Bubble(bubbleEntry2, this.mBubbleMetadataFlagListener, this.mCancelledListener, this.mMainExecutor, this.mBgExecutor);
        } else {
            bubbleEntry2 = bubbleEntry;
        }
        if (bubbleEntry2 != null) {
            bubble.setEntry(bubbleEntry2);
        }
        this.mPendingBubbles.put(key, bubble);
        return bubble;
    }

    public final Bubble getOverflowBubbleWithKey(String str) {
        List list = this.mOverflowBubbles;
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(2);
        bubbleData$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        return getBubbleWithPredicate(list, bubbleData$$ExternalSyntheticLambda1);
    }

    public List getOverflowBubbles() {
        return Collections.unmodifiableList(this.mOverflowBubbles);
    }

    public Bubble getPendingBubbleWithKey(String str) {
        for (Bubble bubble : this.mPendingBubbles.values()) {
            if (bubble.mKey.equals(str)) {
                return bubble;
            }
        }
        return null;
    }

    public final String getSelectedBubbleKey() {
        BubbleViewProvider bubbleViewProvider = this.mSelectedBubble;
        if (bubbleViewProvider != null) {
            return bubbleViewProvider.getKey();
        }
        return null;
    }

    public Bubble getSuppressedBubbleWithKey(String str) {
        for (Bubble bubble : this.mSuppressedBubbles.values()) {
            if (bubble.mKey.equals(str)) {
                return bubble;
            }
        }
        return null;
    }

    public final boolean hasAnyBubbleWithKey(String str) {
        if (hasBubbleInStackWithKey(str) || hasOverflowBubbleWithKey(str)) {
            return true;
        }
        Stream stream = this.mSuppressedBubbles.values().stream();
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(0);
        bubbleData$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        return stream.anyMatch(bubbleData$$ExternalSyntheticLambda1);
    }

    public final boolean hasBubbleInStackWithKey(String str) {
        return getBubbleInStackWithKey(str) != null;
    }

    public final boolean hasOverflowBubbleWithKey(String str) {
        return getOverflowBubbleWithKey(str) != null;
    }

    public final boolean isShowingOverflow() {
        return this.mShowingOverflow && this.mExpanded;
    }

    public boolean isSummarySuppressed(String str) {
        return this.mSuppressedGroupKeys.containsKey(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void notificationEntryUpdated(com.android.wm.shell.bubbles.Bubble r11, boolean r12, boolean r13, com.android.wm.shell.shared.bubbles.BubbleBarLocation r14) {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleData.notificationEntryUpdated(com.android.wm.shell.bubbles.Bubble, boolean, boolean, com.android.wm.shell.shared.bubbles.BubbleBarLocation):void");
    }

    public final void removeBubblesWithPackageName(String str) {
        int i = 1;
        BubbleData$$ExternalSyntheticLambda1 bubbleData$$ExternalSyntheticLambda1 = new BubbleData$$ExternalSyntheticLambda1(i);
        bubbleData$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        BubbleData$$ExternalSyntheticLambda9 bubbleData$$ExternalSyntheticLambda9 = new BubbleData$$ExternalSyntheticLambda9(i);
        bubbleData$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        performActionOnBubblesMatching(Collections.unmodifiableList(this.mBubbles), bubbleData$$ExternalSyntheticLambda1, bubbleData$$ExternalSyntheticLambda9);
        performActionOnBubblesMatching(getOverflowBubbles(), bubbleData$$ExternalSyntheticLambda1, bubbleData$$ExternalSyntheticLambda9);
    }

    public final boolean repackAll() {
        if (this.mBubbles.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(this.mBubbles.size());
        Stream streamSorted = this.mBubbles.stream().sorted(BUBBLES_BY_SORT_KEY_DESCENDING);
        BubbleData$$ExternalSyntheticLambda9 bubbleData$$ExternalSyntheticLambda9 = new BubbleData$$ExternalSyntheticLambda9(3);
        bubbleData$$ExternalSyntheticLambda9.f$0 = arrayList;
        VarHandle.storeStoreFence();
        streamSorted.forEachOrdered(bubbleData$$ExternalSyntheticLambda9);
        if (arrayList.equals(this.mBubbles)) {
            return false;
        }
        this.mBubbles.clear();
        this.mBubbles.addAll(arrayList);
        return true;
    }

    public final void setExpanded(boolean z) {
        setExpandedInternal(z);
        dispatchPendingChanges();
    }

    public final void setExpandedInternal(boolean z) {
        if (this.mExpanded == z) {
            return;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 7747077208712034159L, 3, Boolean.valueOf(z));
        }
        if (z) {
            if (this.mBubbles.isEmpty() && !this.mShowingOverflow) {
                Log.e("Bubbles", "Attempt to expand stack when empty!");
                return;
            }
            BubbleViewProvider bubbleViewProvider = this.mSelectedBubble;
            if (bubbleViewProvider == null) {
                Log.e("Bubbles", "Attempt to expand stack without selected bubble!");
                return;
            }
            String key = bubbleViewProvider.getKey();
            this.mOverflow.getClass();
            if (key.equals("Overflow") && !this.mBubbles.isEmpty()) {
                setSelectedBubbleInternal((BubbleViewProvider) ((ArrayList) this.mBubbles).get(0));
            }
            BubbleViewProvider bubbleViewProvider2 = this.mSelectedBubble;
            if (bubbleViewProvider2 instanceof Bubble) {
                Bubble bubble = (Bubble) bubbleViewProvider2;
                ((BubbleData$$ExternalSyntheticLambda3) this.mTimeSource).getClass();
                bubble.mLastAccessed = System.currentTimeMillis();
                bubble.setSuppressNotification(true);
                bubble.setShowDot(false);
            }
            this.mStateChange.orderChanged |= repackAll();
        } else if (!this.mBubbles.isEmpty()) {
            this.mStateChange.orderChanged |= repackAll();
            if (this.mBubbles.indexOf(this.mSelectedBubble) > 0 && this.mBubbles.indexOf(this.mSelectedBubble) != 0) {
                this.mBubbles.remove((Bubble) this.mSelectedBubble);
                this.mBubbles.add(0, (Bubble) this.mSelectedBubble);
                this.mStateChange.orderChanged = true;
            }
        }
        if (this.mNeedsTrimming) {
            this.mNeedsTrimming = false;
            trim();
        }
        this.mExpanded = z;
        Update update = this.mStateChange;
        update.expanded = z;
        update.expandedChanged = true;
    }

    public void setMaxOverflowBubbles(int i) {
        this.mMaxOverflowBubbles = i;
    }

    public final void setNewSelectedIndex(int i) {
        if (this.mBubbles.isEmpty()) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Bubbles list empty when attempting to select index: ", "Bubbles");
        } else {
            setSelectedBubbleInternal((BubbleViewProvider) this.mBubbles.get(Math.min(i, this.mBubbles.size() - 1)));
        }
    }

    public final void setSelectedBubbleAndExpandStack(BubbleViewProvider bubbleViewProvider) {
        setSelectedBubbleInternal(bubbleViewProvider);
        setExpandedInternal(true);
        this.mStateChange.mBubbleBarLocation = null;
        dispatchPendingChanges();
    }

    public final void setSelectedBubbleInternal(BubbleViewProvider bubbleViewProvider) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -8092587024843195529L, 0, String.valueOf(bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null"));
        }
        if (Objects.equals(bubbleViewProvider, this.mSelectedBubble)) {
            return;
        }
        boolean z = bubbleViewProvider != null && "Overflow".equals(bubbleViewProvider.getKey());
        if (bubbleViewProvider != null && !this.mBubbles.contains(bubbleViewProvider) && !this.mOverflowBubbles.contains(bubbleViewProvider) && !z) {
            Log.e("Bubbles", "Cannot select bubble which doesn't exist! (" + bubbleViewProvider + ") bubbles=" + this.mBubbles);
            return;
        }
        if (this.mExpanded && bubbleViewProvider != null && !z) {
            Bubble bubble = (Bubble) bubbleViewProvider;
            ((BubbleData$$ExternalSyntheticLambda3) this.mTimeSource).getClass();
            bubble.mLastAccessed = System.currentTimeMillis();
            bubble.setSuppressNotification(true);
            bubble.setShowDot(false);
        }
        this.mSelectedBubble = bubbleViewProvider;
        if (z) {
            this.mShowingOverflow = true;
        }
        Update update = this.mStateChange;
        update.selectedBubble = bubbleViewProvider;
        update.selectionChanged = true;
    }

    public void setTimeSource(TimeSource timeSource) {
        this.mTimeSource = timeSource;
    }

    public final void trim() {
        if (this.mBubbles.size() > this.mMaxBubbles) {
            int size = this.mBubbles.size() - this.mMaxBubbles;
            ArrayList arrayList = new ArrayList();
            Stream streamSorted = this.mBubbles.stream().sorted(Comparator.comparingLong(new BubbleData$$ExternalSyntheticLambda6()));
            int i = 0;
            BubbleData$$ExternalSyntheticLambda7 bubbleData$$ExternalSyntheticLambda7 = new BubbleData$$ExternalSyntheticLambda7(i);
            bubbleData$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            Stream streamFilter = streamSorted.filter(bubbleData$$ExternalSyntheticLambda7);
            BubbleData$$ExternalSyntheticLambda8 bubbleData$$ExternalSyntheticLambda8 = new BubbleData$$ExternalSyntheticLambda8();
            bubbleData$$ExternalSyntheticLambda8.f$0 = arrayList;
            bubbleData$$ExternalSyntheticLambda8.f$1 = size;
            VarHandle.storeStoreFence();
            streamFilter.forEachOrdered(bubbleData$$ExternalSyntheticLambda8);
            BubbleData$$ExternalSyntheticLambda9 bubbleData$$ExternalSyntheticLambda9 = new BubbleData$$ExternalSyntheticLambda9(i);
            bubbleData$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.forEach(bubbleData$$ExternalSyntheticLambda9);
        }
    }
}
