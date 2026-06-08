package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.TwoDimensionalFocusSearchKt;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FocusFinderCompat {
    public static final FocusFinderCompat$Companion$FocusFinderThreadLocal$1 FocusFinderThreadLocal = new FocusFinderCompat$Companion$FocusFinderThreadLocal$1();
    public Rect bestCandidateRect;
    public Rect cachedFocusedRect;
    public Rect otherRect;
    public ArrayList tmpList;
    public UserSpecifiedFocusComparator userSpecifiedFocusComparator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserSpecifiedFocusComparator implements Comparator {
        public MutableScatterMap headsOfChains;
        public MutableScatterSet isConnectedTo;
        public FocusFinderCompat$$ExternalSyntheticLambda0 mNextFocusGetter;
        public MutableScatterMap nextFoci;
        public MutableObjectIntMap originalOrdinal;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            View view = (View) obj;
            View view2 = (View) obj2;
            if (view == view2) {
                return 0;
            }
            if (view == null) {
                return -1;
            }
            if (view2 == null) {
                return 1;
            }
            View view3 = (View) this.headsOfChains.get(view);
            View view4 = (View) this.headsOfChains.get(view2);
            if (view3 == view4 && view3 != null) {
                if (view == view3) {
                    return -1;
                }
                return (view2 == view3 || this.nextFoci.get(view) == null) ? 1 : -1;
            }
            if (view3 != null) {
                view = view3;
            }
            if (view4 != null) {
                view2 = view4;
            }
            if (view3 == null && view4 == null) {
                return 0;
            }
            return this.originalOrdinal.get(view) < this.originalOrdinal.get(view2) ? -1 : 1;
        }

        public final void setFocusables(ArrayList arrayList, View view) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.originalOrdinal.set(i, (View) arrayList.get(i));
            }
            int size2 = arrayList.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    int i2 = size2 - 1;
                    View view2 = (View) arrayList.get(size2);
                    FocusFinderCompat focusFinderCompat = this.mNextFocusGetter.f$0;
                    int nextFocusForwardId = view2.getNextFocusForwardId();
                    focusFinderCompat.getClass();
                    View viewAccess$findUserSetNextFocus = (nextFocusForwardId == 0 || nextFocusForwardId == -1) ? null : FocusFinderCompat_androidKt.access$findUserSetNextFocus(view2, view, 2);
                    if (viewAccess$findUserSetNextFocus != null && this.originalOrdinal.containsKey(viewAccess$findUserSetNextFocus)) {
                        this.nextFoci.set(view2, viewAccess$findUserSetNextFocus);
                        this.isConnectedTo.add(viewAccess$findUserSetNextFocus);
                    }
                    if (i2 < 0) {
                        break;
                    } else {
                        size2 = i2;
                    }
                }
            }
            int size3 = arrayList.size() - 1;
            if (size3 < 0) {
                return;
            }
            while (true) {
                int i3 = size3 - 1;
                View view3 = (View) arrayList.get(size3);
                if (((View) this.nextFoci.get(view3)) != null && !this.isConnectedTo.contains(view3)) {
                    View view4 = view3;
                    while (view3 != null) {
                        View view5 = (View) this.headsOfChains.get(view3);
                        if (view5 != null) {
                            if (view5 == view4) {
                                break;
                            }
                            view3 = view4;
                            view4 = view5;
                        }
                        this.headsOfChains.set(view3, view4);
                        view3 = (View) this.nextFoci.get(view3);
                    }
                }
                if (i3 < 0) {
                    return;
                } else {
                    size3 = i3;
                }
            }
        }
    }

    public static void setFocusBottomRight(ViewGroup viewGroup, Rect rect) {
        int height = viewGroup.getHeight() + viewGroup.getScrollY();
        int width = viewGroup.getWidth() + viewGroup.getScrollX();
        rect.set(width, height, width, height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View findNextFocus(int i, View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        View viewFindNextFocus = null;
        if (view == null || view == viewGroup) {
            viewGroup2 = viewGroup;
        } else {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup3 = null;
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    break;
                }
                if (parent != viewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) parent;
                    if (viewGroup4.getTouchscreenBlocksFocus() && view.getContext().getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
                        viewGroup3 = viewGroup4;
                    }
                    parent = viewGroup4.getParent();
                } else {
                    if (viewGroup3 == null) {
                        break;
                    }
                    viewGroup2 = viewGroup3;
                }
            }
            viewGroup2 = viewGroup;
        }
        View viewAccess$findUserSetNextFocus = FocusFinderCompat_androidKt.access$findUserSetNextFocus(view, viewGroup2, i);
        int i2 = true;
        View viewAccess$findUserSetNextFocus2 = viewAccess$findUserSetNextFocus;
        while (viewAccess$findUserSetNextFocus != null) {
            if (viewAccess$findUserSetNextFocus.isFocusable() && viewAccess$findUserSetNextFocus.getVisibility() == 0 && (!viewAccess$findUserSetNextFocus.isInTouchMode() || viewAccess$findUserSetNextFocus.isFocusableInTouchMode())) {
                viewFindNextFocus = viewAccess$findUserSetNextFocus;
                break;
            }
            viewAccess$findUserSetNextFocus = FocusFinderCompat_androidKt.access$findUserSetNextFocus(viewAccess$findUserSetNextFocus, viewGroup2, i);
            int i3 = i2 ^ true;
            if (i2 == false) {
                viewAccess$findUserSetNextFocus2 = viewAccess$findUserSetNextFocus2 != null ? FocusFinderCompat_androidKt.access$findUserSetNextFocus(viewAccess$findUserSetNextFocus2, viewGroup2, i) : null;
                if (viewAccess$findUserSetNextFocus2 == viewAccess$findUserSetNextFocus) {
                    break;
                }
            }
            i2 = i3;
        }
        if (viewFindNextFocus != null) {
            return viewFindNextFocus;
        }
        ArrayList<View> arrayList = this.tmpList;
        try {
            arrayList.clear();
            viewGroup2.addFocusables(arrayList, i, viewGroup2.isInTouchMode() ? 1 : 0);
            if (!arrayList.isEmpty()) {
                viewFindNextFocus = findNextFocus(i, null, view, viewGroup2, arrayList);
            }
            arrayList.clear();
            return viewFindNextFocus;
        } catch (Throwable th) {
            arrayList.clear();
            throw th;
        }
    }

    public final View findNextFocusInAbsoluteDirection(int i, Rect rect, View view, ViewGroup viewGroup, ArrayList arrayList) {
        this.bestCandidateRect.set(rect);
        if (i == 17) {
            this.bestCandidateRect.offset(rect.width() + 1, 0);
        } else if (i == 33) {
            this.bestCandidateRect.offset(0, rect.height() + 1);
        } else if (i == 66) {
            this.bestCandidateRect.offset((-rect.width()) - 1, 0);
        } else if (i == 130) {
            this.bestCandidateRect.offset(0, (-rect.height()) - 1);
        }
        int size = arrayList.size();
        View view2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = (View) arrayList.get(i2);
            if (!Intrinsics.areEqual(view3, view) && !Intrinsics.areEqual(view3, viewGroup)) {
                view3.getFocusedRect(this.otherRect);
                viewGroup.offsetDescendantRectToMyCoords(view3, this.otherRect);
                androidx.compose.ui.geometry.Rect composeRect = RectHelper_androidKt.toComposeRect(this.otherRect);
                androidx.compose.ui.geometry.Rect composeRect2 = RectHelper_androidKt.toComposeRect(this.bestCandidateRect);
                androidx.compose.ui.geometry.Rect composeRect3 = RectHelper_androidKt.toComposeRect(rect);
                FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
                if (TwoDimensionalFocusSearchKt.m374isBetterCandidateI7lrPNg(composeRect, composeRect2, composeRect3, focusDirection != null ? focusDirection.value : 1)) {
                    this.bestCandidateRect.set(this.otherRect);
                    view2 = view3;
                }
            }
        }
        return view2;
    }

    public final View findNextFocus(int i, Rect rect, View view, ViewGroup viewGroup, ArrayList arrayList) {
        int iIndexOf;
        int iLastIndexOf;
        int i2;
        Rect rect2 = this.cachedFocusedRect;
        if (view != null) {
            view.getFocusedRect(rect2);
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        } else if (rect != null) {
            rect2.set(rect);
        } else if (i != 1) {
            if (i != 2) {
                if (i == 17 || i == 33) {
                    setFocusBottomRight(viewGroup, rect2);
                } else if (i == 66 || i == 130) {
                    int scrollY = viewGroup.getScrollY();
                    int scrollX = viewGroup.getScrollX();
                    rect2.set(scrollX, scrollY, scrollX, scrollY);
                }
            } else if (viewGroup.getLayoutDirection() == 1) {
                setFocusBottomRight(viewGroup, rect2);
            } else {
                int scrollY2 = viewGroup.getScrollY();
                int scrollX2 = viewGroup.getScrollX();
                rect2.set(scrollX2, scrollY2, scrollX2, scrollY2);
            }
        } else if (viewGroup.getLayoutDirection() == 1) {
            int scrollY3 = viewGroup.getScrollY();
            int scrollX3 = viewGroup.getScrollX();
            rect2.set(scrollX3, scrollY3, scrollX3, scrollY3);
        } else {
            setFocusBottomRight(viewGroup, rect2);
        }
        if (i != 1 && i != 2) {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown direction: "));
            }
            return findNextFocusInAbsoluteDirection(i, rect2, view, viewGroup, arrayList);
        }
        UserSpecifiedFocusComparator userSpecifiedFocusComparator = this.userSpecifiedFocusComparator;
        try {
            userSpecifiedFocusComparator.setFocusables(arrayList, viewGroup);
            Collections.sort(arrayList, userSpecifiedFocusComparator);
            userSpecifiedFocusComparator.headsOfChains.clear();
            userSpecifiedFocusComparator.isConnectedTo.clear();
            userSpecifiedFocusComparator.originalOrdinal.clear();
            userSpecifiedFocusComparator.nextFoci.clear();
            int size = arrayList.size();
            View viewFindNextFocusInAbsoluteDirection = null;
            if (size < 2) {
                return null;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 17 || i == 33 || i == 66 || i == 130) {
                        viewFindNextFocusInAbsoluteDirection = findNextFocusInAbsoluteDirection(i, this.cachedFocusedRect, view, viewGroup, arrayList);
                    }
                } else if (size >= 2) {
                    if (view != null && (iLastIndexOf = arrayList.lastIndexOf(view)) >= 0 && (i2 = iLastIndexOf + 1) < size) {
                        viewFindNextFocusInAbsoluteDirection = (View) arrayList.get(i2);
                    } else {
                        viewFindNextFocusInAbsoluteDirection = (View) arrayList.get(0);
                    }
                }
            } else if (size >= 2) {
                if (view != null && (iIndexOf = arrayList.indexOf(view)) > 0) {
                    viewFindNextFocusInAbsoluteDirection = (View) arrayList.get(iIndexOf - 1);
                } else {
                    viewFindNextFocusInAbsoluteDirection = (View) arrayList.get(size - 1);
                }
            }
            return viewFindNextFocusInAbsoluteDirection == null ? (View) arrayList.get(size - 1) : viewFindNextFocusInAbsoluteDirection;
        } catch (Throwable th) {
            userSpecifiedFocusComparator.headsOfChains.clear();
            userSpecifiedFocusComparator.isConnectedTo.clear();
            userSpecifiedFocusComparator.originalOrdinal.clear();
            userSpecifiedFocusComparator.nextFoci.clear();
            throw th;
        }
    }
}
