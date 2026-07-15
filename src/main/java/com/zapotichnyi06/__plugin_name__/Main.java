package com.zapotichnyi06.__plugin_name__;

import cn.nukkit.plugin.PluginBase;
import com.zapotichnyi06.__plugin_name__.listeners.ExampleListener;

public final class Main extends PluginBase {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new ExampleListener(), this);
        getLogger().info("__PLUGIN_NAME__ enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("__PLUGIN_NAME__ disabled");
    }
}

