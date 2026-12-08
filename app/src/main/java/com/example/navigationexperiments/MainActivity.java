package com.example.navigationexperiments;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import android.view.Menu;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    TextView naslov;

    TabLayout tabLayout;
    ViewPager2 viewPager;

    public static boolean mrezniPrikaz = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        toolbar = findViewById(R.id.toolbar);
        naslov = findViewById(R.id.naslov);

        setSupportActionBar(toolbar);

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        viewPager.setAdapter(new FragmentStateAdapter(this) {

            @Override
            public int getItemCount() {
                return 3;
            }

            @NonNull
            @Override
            public androidx.fragment.app.Fragment createFragment(int position) {

                if (position == 0) {
                    return MovieFragment.newInstance("Akcijski filmi");
                } else if (position == 1) {
                    return MovieFragment.newInstance("Komedije");
                } else {
                    return MovieFragment.newInstance("Znanstvena fantastika");
                }
            }
        });

        new TabLayoutMediator(tabLayout, viewPager,
                new TabLayoutMediator.TabConfigurationStrategy() {
                    @Override
                    public void onConfigureTab(
                            TabLayout.Tab tab, int position) {

                        if (position == 0) {
                            tab.setText("Akcijski");
                        } else if (position == 1) {
                            tab.setText("Komedije");
                        } else {
                            tab.setText("Sci-Fi");
                        }
                    }
                }).attach();

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(
                new NavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                        int id = item.getItemId();

                        if (id == R.id.nav_home) {
                            naslov.setText("Moj filmski katalog");
                        } else if (id == R.id.nav_akcijski) {
                            naslov.setText("Akcijski filmi");
                        } else if (id == R.id.nav_komedije) {
                            naslov.setText("Komedije");
                        } else if (id == R.id.nav_scifi) {
                            naslov.setText("Znanstvena fantastika");
                        } else if (id == R.id.nav_favorites) {
                            naslov.setText("Priljubljeni filmi");
                        } else if (id == R.id.nav_settings) {
                            naslov.setText("Nastavitve");
                        } else if (id == R.id.nav_share) {
                            naslov.setText("Deli aplikacijo");
                        } else if (id == R.id.nav_about) {
                            naslov.setText("O aplikaciji");
                        }

                        drawerLayout.closeDrawers();
                        return true;
                    }
                }
        );
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_list) {
            mrezniPrikaz = false;
        } else if (id == R.id.menu_grid) {
            mrezniPrikaz = true;
        } else {
            return super.onOptionsItemSelected(item);
        }

        for (Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment instanceof MovieFragment) {
                ((MovieFragment) fragment).spremeniPrikaz(mrezniPrikaz);
            }
        }

        return true;
    }
}