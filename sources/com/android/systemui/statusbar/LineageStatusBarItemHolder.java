package com.android.systemui.statusbar;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import org.lineageos.internal.statusbar.NetworkTraffic;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LineageStatusBarItemHolder extends RelativeLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Context mContext;
    public final AnonymousClass1 mDarkReceiver;
    public final ArrayList mDarkReceivers;
    public boolean mItemHolderIsVisible;
    public ArrayList mLastAreas;
    public int mLastTint;
    public final AnonymousClass2 mSystemUiVisibilityChangeListener;
    public final ArrayList mVisibilityReceivers;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LineageStatusBarItemHolder$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DarkIconDispatcher.DarkReceiver {
        public /* synthetic */ LineageStatusBarItemHolder this$0;

        @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
        public final void onDarkChanged(ArrayList arrayList, float f, int i) {
            LineageStatusBarItemHolder lineageStatusBarItemHolder = this.this$0;
            lineageStatusBarItemHolder.mLastAreas = arrayList;
            lineageStatusBarItemHolder.mLastTint = i;
            ArrayList arrayList2 = lineageStatusBarItemHolder.mDarkReceivers;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                NetworkTraffic networkTraffic = ((NetworkTraffic.AnonymousClass4) obj).this$0;
                networkTraffic.mIconTint = i;
                networkTraffic.setTextColor(i);
                Drawable drawable = networkTraffic.mDrawable;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(networkTraffic.mIconTint, PorterDuff.Mode.MULTIPLY));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.LineageStatusBarItemHolder$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnSystemUiVisibilityChangeListener {
        public /* synthetic */ LineageStatusBarItemHolder this$0;

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public final void onSystemUiVisibilityChange(int i) {
            LineageStatusBarItemHolder lineageStatusBarItemHolder = this.this$0;
            int i2 = LineageStatusBarItemHolder.$r8$clinit;
            boolean z = true;
            if ((i & 4) != 0 && (i & 1) == 0) {
                z = false;
            }
            lineageStatusBarItemHolder.updateVisibilityReceivers(z);
        }
    }

    public LineageStatusBarItemHolder(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setOnSystemUiVisibilityChangeListener(this.mSystemUiVisibilityChangeListener);
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = true;
        if ((systemUiVisibility & 4) != 0 && (systemUiVisibility & 1) == 0) {
            z = false;
        }
        updateVisibilityReceivers(z);
        ((DarkIconDispatcher) Dependency.sDependency.getDependencyInner(DarkIconDispatcher.class)).addDarkReceiver(this.mDarkReceiver);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setOnSystemUiVisibilityChangeListener(null);
        ((DarkIconDispatcher) Dependency.sDependency.getDependencyInner(DarkIconDispatcher.class)).removeDarkReceiver(this.mDarkReceiver);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        updateVisibilityReceivers(z);
    }

    public final void updateVisibilityReceivers(boolean z) {
        if (z == this.mItemHolderIsVisible) {
            return;
        }
        this.mItemHolderIsVisible = z;
        ArrayList arrayList = this.mVisibilityReceivers;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            boolean z2 = this.mItemHolderIsVisible;
            NetworkTraffic networkTraffic = ((NetworkTraffic.AnonymousClass5) obj).this$0;
            if (networkTraffic.mNetworkTrafficIsVisible != z2) {
                networkTraffic.mNetworkTrafficIsVisible = z2;
                networkTraffic.mTrafficHandler.sendEmptyMessage(1);
            }
        }
    }

    public LineageStatusBarItemHolder(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LineageStatusBarItemHolder(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDarkReceivers = new ArrayList();
        this.mVisibilityReceivers = new ArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDarkReceiver = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemUiVisibilityChangeListener = anonymousClass2;
        this.mContext = context;
        this.mItemHolderIsVisible = false;
    }
}
