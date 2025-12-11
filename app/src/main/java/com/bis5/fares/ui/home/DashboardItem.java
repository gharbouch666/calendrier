package com.bis5.fares.ui.home;

public class DashboardItem {
    private int iconResId;
    private String label;
    private String value;

    public DashboardItem(int iconResId, String label, String value) {
        this.iconResId = iconResId;
        this.label = label;
        this.value = value;
    }

    public int getIconResId() {
        return iconResId;
    }

    public String getLabel() {
        return label;
    }

    public String getValue() {
        return value;
    }
}
