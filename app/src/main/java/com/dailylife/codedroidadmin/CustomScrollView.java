package com.dailylife.codedroidadmin;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

public class CustomScrollView extends ScrollView {
    public CustomScrollView(Context context) {
        super(context);
    }

    public CustomScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);

        // Calculate the height of the content
        int totalHeight = 0;
        for (int i = 0; i < getChildCount(); i++) {
            totalHeight += getChildAt(i).getMeasuredHeight();
        }

        // Set the measured height for the ScrollView
        setMeasuredDimension(getMeasuredWidth(), totalHeight);
    }
}
