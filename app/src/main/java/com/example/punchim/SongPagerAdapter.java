package com.example.punchim;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class SongPagerAdapter extends FragmentStateAdapter {

    public SongPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new SongLyrics();
            case 1:
                return new SongInfo();
            case 2:
                return new SongShare();
            default:
                return new SongInfo();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}